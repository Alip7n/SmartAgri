package org.example.smartagri.model;

public class HistoryEntry {
    private long timestamp;
    private double moisture;
    private double temperature;
    private double ph;
    private double sunlight;
    private String crop;
    private String recommendation;

    public HistoryEntry(long timestamp, double moisture, double temperature,
                        double ph, double sunlight, String crop, String recommendation) {
        this.timestamp = timestamp;
        this.moisture = moisture;
        this.temperature = temperature;
        this.ph = ph;
        this.sunlight = sunlight;
        this.crop = crop;
        this.recommendation = recommendation;
    }

    // Getters omitted for brevity
}
