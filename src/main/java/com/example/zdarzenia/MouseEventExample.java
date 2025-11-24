package com.example.zdarzenia;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MouseEventExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        Button myButton = new Button("Najedź na mnie");
        Label statusLabel = new Label("Status: Gotowy");
        VBox root = new VBox(10, myButton, statusLabel);
        Scene scene = new Scene(root, 300, 200);

        // Zdarzenie MOUSE_ENTERED
        myButton.setOnMouseEntered(e -> {
            statusLabel.setText("Status: Kursor wszedł na przycisk.");
            System.out.println("Kursor ENTERED");
        });

        // Zdarzenie MOUSE_EXITED
        myButton.setOnMouseExited(e -> {
            statusLabel.setText("Status: Kursor opuścił przycisk.");
            System.out.println("Kursor EXITED");
        });

        // Zdarzenie MOUSE_CLICKED
        myButton.setOnMouseClicked(e -> {
            // e.getButton() pozwala sprawdzić, który przycisk myszy został kliknięty
            statusLabel.setText("Status: Kliknięto przycisk: " + e.getButton());
        });

        primaryStage.setTitle("Obsługa Zdarzeń Myszki");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
