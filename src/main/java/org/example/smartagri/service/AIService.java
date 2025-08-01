package org.example.smartagri.service;

import org.example.smartagri.config.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Service
public class AIService {
    private final AppConfig config;
    private final RestTemplate rest;

    @Autowired
    public AIService(AppConfig config) {
        this.config = config;
        this.rest = new RestTemplate();
    }

    public String analyze(double moisture, double temperature, double ph,
                          double sunlight, String crop, Path imagePath) {
        String prompt = String.format(
                "Soil Moisture: %.1f%%, Temp: %.1fC, pH: %.1f, Sunlight: %.1fh, Crop: %s. " +
                        "Recommend fertilizer or irrigation...", moisture, temperature, ph, sunlight, crop);

        if (imagePath != null) {
            try {
                byte[] bytes = Files.readAllBytes(imagePath);
                String imgBase64 = Base64.getEncoder().encodeToString(bytes);
                prompt += " Image data included.";
            } catch (Exception e) {
            }
        }

        Map<String, Object> body = Map.of(
                "model", "gemma3:12b-it-q4_K_M",
                "messages", List.of(
                        Map.of("role","system",
                                "content","You are an expert agricultural assistant..."),
                        Map.of("role","user","content",prompt)
                ),
                "max_tokens", 500
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String,Object>> entity = new HttpEntity<>(body, headers);
        Map<?,?> response = rest.postForObject(
                config.getOllamaUrl() + "/v1/chat/completions", entity, Map.class);

        try {
            var choices = (List<?>) response.get("choices");
            var first = (Map<?,?>) ((Map<?,?>) choices.get(0)).get("message");
            return ((String) first.get("content")).trim();
        } catch (Exception ex) {
            return "No response.";
        }
    }
}
