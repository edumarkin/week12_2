package org.example;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WelcomeWindow {
    public void show(Stage stage, String username) {
        Label appLabel = new Label("My Application");
        appLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        appLabel.setStyle("-fx-text-fill: grey;");
        Label welcomeLabel = new Label("Welcome, " + username + "!");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        Button logoutButton = new Button("Log Out");
        logoutButton.setPrefWidth(150);
        logoutButton.setOnAction(event -> {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.show(stage);
        });

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(50));
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                appLabel,
                welcomeLabel,
                logoutButton
        );

        Scene scene = new Scene(layout, 350, 250);
        stage.setTitle("Welcome");
        stage.setScene(scene);
        stage.show();
    }
}