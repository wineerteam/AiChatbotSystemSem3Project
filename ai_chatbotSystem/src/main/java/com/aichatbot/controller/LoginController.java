package com.aichatbot.controller;

import com.aichatbot.model.User;
import com.aichatbot.service.UserService;
import com.aichatbot.gui.MainApp;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;

public class LoginController {
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;
    @FXML private Label lblMessage;
    @FXML private StackPane rootPane;

    private final UserService userService = new UserService();

    @FXML
    private void initialize() {
        // Gradient background already set via CSS; add subtle fade‑in animation if desired
        rootPane.setOpacity(0);
        rootPane.setScaleX(0.95);
        rootPane.setScaleY(0.95);
        rootPane.setTranslateY(20);
        // Simple animation (could use Timeline) – omitted for brevity
        rootPane.setOpacity(1);
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String pwd = txtPassword.getText();
        try {
            User user = userService.login(email, pwd);
            if (user != null) {
                lblMessage.setText("Login successful!");
                if (user.getRole() == User.Role.ADMIN) {
                    MainApp.loadAdminDashboard(user);
                } else {
                    MainApp.loadUserChat(user);
                }
            } else {
                lblMessage.setText("Invalid credentials.");
            }
        } catch (Exception e) {
            lblMessage.setText("Error: " + e.getMessage());
        }
    }
}
