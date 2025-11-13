package com.bookhive.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")  // Allow all origins (good for local testing)
public class ChatController {

    // ✅ Load API key from environment or application.properties
    @Value("${openai.api.key:YOUR_OPENAI_API_KEY}")
    private String openAiApiKey;

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> req) {
        String prompt = req.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return Map.of("reply", "⚠️ Please enter a message to chat.");
        }

        String reply = askAI(prompt);
        return Map.of("reply", reply);
    }

    private String askAI(String prompt) {
        try {
            // ✅ OpenAI API endpoint
            String apiUrl = "https://api.openai.com/v1/chat/completions";

            // ✅ Request body for OpenAI
            Map<String, Object> body = new HashMap<>();
            body.put("model", "gpt-3.5-turbo");
            body.put("messages", List.of(
                    Map.of("role", "system", "content",
                           "You are BookHive's smart librarian. Recommend, explain, and summarize books clearly."),
                    Map.of("role", "user", "content", prompt)
            ));

            // ✅ Headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(openAiApiKey);

            // ✅ Send POST request
            RestTemplate restTemplate = new RestTemplate();
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, entity, Map.class);

            if (response.getStatusCode() != HttpStatus.OK || response.getBody() == null) {
                return "⚠️ AI server did not respond correctly (status: " + response.getStatusCode() + ").";
            }

            // ✅ Extract reply text safely
            Map<?, ?> res = response.getBody();
            List<Map<String, Object>> choices = (List<Map<String, Object>>) res.get("choices");

            if (choices == null || choices.isEmpty()) {
                return "⚠️ No response from AI.";
            }

            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            String reply = (String) message.get("content");

            return reply != null ? reply.trim() : "⚠️ AI gave an empty reply.";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Sorry, something went wrong: " + e.getMessage();
        }
    }
}
