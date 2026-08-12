package com.project.starProject.builder;

import com.project.starProject.util.GeminiPrompt;

public class GeminiRequestBuilder {

    public static String build(String base64Image) {

        return """
        {
          "contents": [
            {
              "parts": [
                {
                  "text": "%s"
                },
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
        """.formatted(
                GeminiPrompt.PROMPT.replace("\"", "\\\""),
                base64Image
        );
    }
}