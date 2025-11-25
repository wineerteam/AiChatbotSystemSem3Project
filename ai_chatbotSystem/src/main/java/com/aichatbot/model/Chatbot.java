package com.aichatbot.model;

public abstract class Chatbot {
    protected final AIModel model;

    public Chatbot(AIModel model) {
        this.model = model;
    }

    public String respond(String input) {
        return model.generateResponse(input);
    }
}
