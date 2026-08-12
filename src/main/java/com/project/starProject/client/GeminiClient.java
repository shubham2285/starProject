package com.project.starProject.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GeminiClient {

    @Autowired
    private RestClient restClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    // Fixed Endpoint with gemini-2.5-flash for v1beta API
    private static final String URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    public String callGemini(String requestBody) {
        return restClient.post()
                .uri(URL)
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(String.class);
    }
}