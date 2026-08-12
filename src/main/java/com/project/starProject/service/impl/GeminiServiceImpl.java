package com.project.starProject.service.impl;

import java.io.File;
import java.nio.file.Files;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.starProject.client.GeminiClient;
import com.project.starProject.dto.PlantDetectionResponse;
import com.project.starProject.service.GeminiService;
import com.project.starProject.util.GeminiPrompt;

@Service
public class GeminiServiceImpl implements GeminiService {

    @Autowired
    private GeminiClient geminiClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public PlantDetectionResponse analyzePlant(String imagePath) {
        try {
            // 1. Read image and convert to Base64
            File file = new File(imagePath);
            byte[] imageBytes = Files.readAllBytes(file.toPath());
            String base64Image = Base64.getEncoder().encodeToString(imageBytes);

            // 2. Build Gemini REST API Payload
            String jsonPayload = """
                {
                  "contents": [
                    {
                      "parts": [
                        { "text": "%s" },
                        {
                          "inline_data": {
                            "mime_type": "image/jpeg",
                            "data": "%s"
                          }
                        }
                      ]
                    }
                  ]
                }
                """.formatted(GeminiPrompt.PROMPT.replace("\"", "\\\"").replace("\n", " "), base64Image);

            // 3. Call Gemini
            String rawResponse = geminiClient.callGemini(jsonPayload);
            System.out.println("Gemini Raw Response: " + rawResponse);

            // 4. Extract text from Gemini output JSON
            var jsonNode = objectMapper.readTree(rawResponse);
            String textContent = jsonNode
                    .path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();

            // Clean markdown blocks
            textContent = textContent.replace("```json", "").replace("```", "").trim();

            return objectMapper.readValue(textContent, PlantDetectionResponse.class);

        } catch (Exception e) {
            System.err.println("Gemini Vision AI Failed, falling back: " + e.getMessage());
            e.printStackTrace();
            
            // Re-throw so we can see exact error in console if needed
            throw new RuntimeException("Gemini Vision Analysis Error: " + e.getMessage());
        }
    }
}