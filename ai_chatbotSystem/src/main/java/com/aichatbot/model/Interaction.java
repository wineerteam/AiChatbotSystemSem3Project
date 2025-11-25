package com.aichatbot.model;

import java.time.LocalDateTime;

public class Interaction {
    private int id;
    private int userId;
    private String query;
    private String response;
    private LocalDateTime timestamp;

    public Interaction() {}

    public Interaction(int id, int userId, String query, String response, LocalDateTime timestamp) {
        this.id = id;
        this.userId = userId;
        this.query = query;
        this.response = response;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
