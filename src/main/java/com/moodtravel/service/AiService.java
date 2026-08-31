package com.moodtravel.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class AiService {

    @Value("${ai.openai.api.key}")
    private String apiKey;

    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateTripItinerary(String destination, int days, String budget, String mood) {
        String prompt = String.format(
            "Act as a professional travel planner. Generate a highly detailed, exciting %d-day itinerary for %s on a %s budget. " +
            "The traveler's mood is '%s'. " +
            "Format the response using clean HTML. Use exactly this structure: " +
            "<h3>Day 1: [Title]</h3>" +
            "<ul><li><b>🌅 Morning:</b> [activity]</li>" +
            "<li><b>☀️ Afternoon:</b> [activity]</li>" +
            "<li><b>🌙 Evening:</b> [activity]</li>" +
            "<li><b>🏨 Stay:</b> [hotel type]</li></ul>" +
            "Do this for each day. Then end with a section '<h3>✈️ Travel Tips</h3><ul><li>...</li></ul>'. " +
            "Do not include any wrapping markdown like ```html, just return the raw HTML.",
            days, destination, budget, mood
        );

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            Map<String, Object> requestBody = Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(
                    Map.of("role", "system", "content", "You are an expert travel agent."),
                    Map.of("role", "user", "content", prompt)
                ),
                "max_tokens", 1500,
                "temperature", 0.7
            );

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(OPENAI_API_URL, request, Map.class);

            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    return (String) message.get("content");
                }
            }
        } catch (Exception e) {
            System.err.println("Error calling OpenAI API: " + e.getMessage());
        }

        return null; // Return null to indicate fallback should be used
    }
}
