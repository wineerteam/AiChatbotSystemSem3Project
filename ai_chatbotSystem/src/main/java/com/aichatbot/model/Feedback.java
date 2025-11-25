package com.aichatbot.model;

public class Feedback {
    private int id;
    private int userId;
    private int rating; // 1-5
    private String message;

    public Feedback() {}

    public Feedback(int id, int userId, int rating, String message) {
        this.id = id;
        this.userId = userId;
        this.rating = rating;
        this.message = message;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
