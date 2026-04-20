package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RegistrationWindow {
    public void show(Stage stage) {

        Label titleLabel = new Label("Register");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label usernameLabel = new Label("Username:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Choose a username");

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Choose a password");

        Label confirmLabel = new Label("Confirm Password:");
        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Repeat your password");

        Label messageLabel = new Label();

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(200);

        registerButton.setOnAction(event -> {

            String username = usernameField.getText().trim();
            String email    = emailField.getText().trim();
            String password = passwordField.getText().trim();
            String confirm  = confirmField.getText().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("All fields are required.");
                return;
            }

            if (!password.equals(confirm)) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Passwords do not match.");
                return;
            }

            if (FileManager.usernameExists(username)) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Username already taken. Choose another.");
                return;
            }

            FileManager.saveUser(username, password, email);

            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Registration successful! Returning to login...");
            javafx.animation.PauseTransition pause =
                    new javafx.animation.PauseTransition(javafx.util.Duration.seconds(1.5));

            pause.setOnFinished(e -> {
                LoginWindow loginWindow = new LoginWindow();
                loginWindow.show(stage);
            });

            pause.play();
        });

        Button backButton = new Button("Back to Login");
        backButton.setPrefWidth(200);
        backButton.setOnAction(event -> {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.show(stage);
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                titleLabel,
                usernameLabel, usernameField,
                emailLabel,    emailField,
                passwordLabel, passwordField,
                confirmLabel,  confirmField,
                messageLabel,
                registerButton,
                backButton
        );

        Scene scene = new Scene(layout, 350, 480);
        stage.setTitle("Register");
        stage.setScene(scene);
        stage.show();
    }
}