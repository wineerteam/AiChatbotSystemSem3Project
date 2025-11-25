package com.aichatbot.model;

import java.util.Random;

public class SimulatedMLModel implements AIModel {
    private final Random rnd = new Random();

    @Override
    public String generateResponse(String input) {
        String[] replies = {
            "Interesting! Let me think about that.",
            "Sure, I can help you with that.",
            "Could you please elaborate?",
            "Thanks for sharing!",
            "I'm processing your request..."
        };
        return replies[rnd.nextInt(replies.length)];
    }
}
