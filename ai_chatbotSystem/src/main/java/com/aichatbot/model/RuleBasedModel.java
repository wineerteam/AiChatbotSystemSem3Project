package com.aichatbot.model;

import java.util.HashMap;
import java.util.Map;

public class RuleBasedModel implements AIModel {
    private final Map<String, String> knowledgeBase = new HashMap<>();

    public RuleBasedModel() {
        knowledgeBase.put("hello", "Hi there! How can I help you today?");
        knowledgeBase.put("price", "Our pricing details are available on the website.");
        knowledgeBase.put("thanks", "You\'re welcome! Let me know if you need anything else.");
        // Add more rules as needed
    }

    @Override
    public String generateResponse(String input) {
        String key = input.toLowerCase().trim();
        return knowledgeBase.getOrDefault(key, "I\'m not sure about that. Let me forward it to a human.");
    }
}
