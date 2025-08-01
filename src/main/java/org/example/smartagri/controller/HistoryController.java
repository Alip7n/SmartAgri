package org.example.smartagri.controller;
import org.example.smartagri.model.HistoryEntry;
import org.example.smartagri.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HistoryController {
    private final HistoryService history;

    @Autowired
    public HistoryController(HistoryService history) {
        this.history = history;
    }

    @GetMapping("/history")
    public List<HistoryEntry> getHistory() {
        return history.getAll();
    }
}
