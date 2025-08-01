package org.example.smartagri.service;

import org.example.smartagri.model.HistoryEntry;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class HistoryService {
    private final List<HistoryEntry> history = new CopyOnWriteArrayList<>();

    public void add(HistoryEntry entry) {
        history.add(entry);
    }

    public List<HistoryEntry> getAll() {
        return Collections.unmodifiableList(history);
    }
}