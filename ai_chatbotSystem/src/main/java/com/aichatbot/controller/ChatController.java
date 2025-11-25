package com.aichatbot.controller;

import com.aichatbot.model.User;
import com.aichatbot.service.ChatService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.concurrent.Future;

public class ChatController {
    @FXML private VBox chatBox;
    @FXML private TextField txtInput;
    @FXML private Button btnSend;
    @FXML private Label lblUserName;

    private final ChatService chatService = new ChatService();
    private User currentUser;

    public void init(User user) {
        this.currentUser = user;
        lblUserName.setText("Hello, " + user.getName());
    }

    @FXML
    private void handleSend() {
        String query = txtInput.getText().trim();
        if (query.isEmpty()) return;
        addMessage("You", query, true);
        txtInput.clear();
        // placeholder "typing..."
        Label typing = addMessage("Bot", "⏳ typing...", false);
        Future<String> future = chatService.generateResponseAsync(currentUser, query);
        future.whenComplete((resp, err) -> {
            Platform.runLater(() -> {
                chatBox.getChildren().remove(typing);
                if (err == null) {
                    addMessage("Bot", resp, false);
                } else {
                    addMessage("Bot", "Error: " + err.getMessage(), false);
                }
            });
        });
    }

    private Label addMessage(String sender, String text, boolean isUser) {
        Label lbl = new Label(text);
        lbl.getStyleClass().add(isUser ? "user-bubble" : "bot-bubble");
        lbl.setWrapText(true);
        chatBox.getChildren().add(lbl);
        return lbl;
    }
}
