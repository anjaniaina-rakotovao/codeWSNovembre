package com.students.note.dto;

import java.time.LocalDateTime;

public class Meta {
    private LocalDateTime timestamp;
    private String version = "1.0";

    public Meta() {
    }

    public Meta(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Meta(LocalDateTime timestamp, String version) {
        this.timestamp = timestamp;
        this.version = version;
    }

    // Getters et Setters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}