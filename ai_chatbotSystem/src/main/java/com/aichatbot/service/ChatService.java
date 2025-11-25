package com.aichatbot.service;

import com.aichatbot.dao.InteractionDAO;
import com.aichatbot.model.Interaction;
import com.aichatbot.model.User;
import com.aichatbot.model.Chatbot;
import com.aichatbot.model.AIModel;
import com.aichatbot.model.RuleBasedModel;
import com.aichatbot.model.SimulatedMLModel;

import java.time.LocalDateTime;
import java.util.concurrent.*;

public class ChatService {
    private final InteractionDAO interactionDAO = new InteractionDAO();
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    private final Chatbot chatbot;

    public ChatService() {
        // Choose model – can be switched via config later
        AIModel model = new SimulatedMLModel(); // or new RuleBasedModel()
        this.chatbot = new Chatbot(model) {};
    }

    public Future<String> generateResponseAsync(User user, String query) {
        return executor.submit(() -> {
            // Simulate processing delay
            Thread.sleep(300);
            String response = chatbot.respond(query);
            Interaction interaction = new Interaction();
            interaction.setUserId(user.getId());
            interaction.setQuery(query);
            interaction.setResponse(response);
            interaction.setTimestamp(LocalDateTime.now());
            interactionDAO.save(interaction);
            return response;
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}
