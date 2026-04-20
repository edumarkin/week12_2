package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginWindow {

    public void show(Stage stage) {

        Label titleLabel = new Label("Login");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");

        Label messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: red;");

        Button loginButton = new Button("Log In");
        loginButton.setPrefWidth(200);
        loginButton.setOnAction(event -> {

            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please fill in all fields.");
                return;
            }

            boolean loginSuccess = FileManager.checkLogin(username, password);

            if (loginSuccess) {
                WelcomeWindow welcomeWindow = new WelcomeWindow();
                welcomeWindow.show(stage, username);
            } else {
                messageLabel.setText("Incorrect username or password.");
            }

        });

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(200);
        registerButton.setOnAction(event -> {
            RegistrationWindow regWindow = new RegistrationWindow();
            regWindow.show(stage);
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(
                titleLabel,
                usernameLabel, usernameField,
                passwordLabel, passwordField,
                messageLabel,
                loginButton,
                registerButton
        );

        Scene scene = new Scene(layout, 350, 350);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}