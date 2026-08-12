package com.project.starProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.starProject.client.GeminiClient;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class GeminiChatController {

    @Autowired
    private GeminiClient geminiClient;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping
    public ResponseEntity<Map<String, String>> chatWithAI(@RequestBody Map<String, String> request) {
        String userPrompt = request.getOrDefault("prompt", "");
        String diagnosisContext = request.getOrDefault("diagnosisContext", "");

        String fullPrompt = """
            You are AgroKrushi AI, a friendly and expert agricultural assistant.
            Answer the user's query clearly, politely, and conversationally.
            Context of recently diagnosed leaf: [%s].
            User Query: %s
            """.formatted(diagnosisContext, userPrompt);

        String jsonPayload = """
            {
              "contents": [
                {
                  "parts": [
                    { "text": "%s" }
                  ]
                }
              ]
            }
            """.formatted(fullPrompt.replace("\"", "\\\"").replace("\n", " "));

        try {
            String rawResponse = geminiClient.callGemini(jsonPayload);

            var jsonNode = objectMapper.readTree(rawResponse);
            String aiReply = jsonNode
                    .path("candidates").get(0)
                    .path("content").path("parts").get(0)
                    .path("text").asText();

            return ResponseEntity.ok(Map.of("reply", aiReply.trim()));
        } catch (Exception e) {
            System.err.println("Chat Controller Error: " + e.getMessage());
            return ResponseEntity.ok(Map.of("reply", "I am having trouble reaching Gemini AI right now. Please try again."));
        }
    }
}