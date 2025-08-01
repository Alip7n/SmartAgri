package org.example.smartagri.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Value("${ollama.url}")
    private String ollamaUrl;

    public String getOllamaUrl() {
        return ollamaUrl;
    }
}