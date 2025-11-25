package com.aichatbot.gui;

import com.aichatbot.model.User;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        loadLoginScene();
        primaryStage.setTitle("AI Chatbot System");
        primaryStage.show();
    }

    private void loadLoginScene() throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        Scene scene = new Scene(root, 900, 600);
        scene.getStylesheets().add(getClass().getResource("/fxml/common.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    public static void loadUserChat(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/fxml/user_chat.fxml"));
            Parent root = loader.load();
            com.aichatbot.controller.ChatController controller = loader.getController();
            controller.init(user);
            Scene scene = new Scene(root, 1000, 700);
            scene.getStylesheets().add(MainApp.class.getResource("/fxml/common.css").toExternalForm());
            primaryStage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loadAdminDashboard(User admin) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/fxml/admin_dashboard.fxml"));
            Parent root = loader.load();
            // admin controller can receive admin if needed
            Scene scene = new Scene(root, 1200, 800);
            scene.getStylesheets().add(MainApp.class.getResource("/fxml/common.css").toExternalForm());
            primaryStage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
