package org.example.smartagri.controller;

import org.example.smartagri.model.HistoryEntry;
import org.example.smartagri.service.AIService;
import org.example.smartagri.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;

@RestController
public class AnalyzeController {
    private final AIService aiService;
    private final HistoryService history;

    @Autowired
    public AnalyzeController(AIService aiService, HistoryService history) {
        this.aiService = aiService;
        this.history = history;
    }

    @PostMapping("/analyze")
    public ResponseEntity<Map<String,String>> analyze(
            @RequestParam double moisture,
            @RequestParam double temperature,
            @RequestParam double ph,
            @RequestParam double sunlight,
            @RequestParam String crop,
            @RequestParam(required=false) MultipartFile image) throws Exception {

        Path tempFile = null;
        if (image != null && !image.isEmpty()) {
            String name = StringUtils.cleanPath(image.getOriginalFilename());
            tempFile = Files.createTempFile("upload-", name);
            Files.copy(image.getInputStream(), tempFile, StandardCopyOption.REPLACE_EXISTING);
        }

        String recommendation = aiService.analyze(
                moisture, temperature, ph, sunlight, crop, tempFile);

        history.add(new HistoryEntry(
                System.currentTimeMillis(), moisture, temperature, ph, sunlight, crop, recommendation));

        if (tempFile != null) Files.deleteIfExists(tempFile);

        return ResponseEntity.ok(Map.of("recommendation", recommendation));
    }
}
