package com.example.demo.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders; // Pake ini dulu
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AIService {

    // from secrets.properties or the GEMINI_API_KEY env var (see application.properties)
    @Value("${gemini.api.key}")
    private String apiKey;

    public String askGemini(String prompt) {
        // Balik ke v1beta karena gemini-1.5-flash cuma ada di situ
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3-flash-preview:generateContent?key=" + apiKey;

        RestTemplate restTemplate = new RestTemplate();
        
        Map<String, Object> body = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(Map.of("text", prompt)))
            )
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            // Pake v1beta di sini
            Map<String, Object> response = restTemplate.postForObject(url, entity, Map.class);

            if (response != null && response.containsKey("candidates")) {
                List candidates = (List) response.get("candidates");
                Map first = (Map) candidates.get(0);
                Map content = (Map) first.get("content");
                List parts = (List) content.get("parts");
                Map textPart = (Map) parts.get(0);
                return textPart.get("text").toString();
            }
        } catch (Exception e) {
            // Biar kelihatan jelas di log kalau gagal lagi
            System.err.println("ERROR PAS NEMBAK GEMINI: " + e.getMessage());
        }
        return null;
    }
}