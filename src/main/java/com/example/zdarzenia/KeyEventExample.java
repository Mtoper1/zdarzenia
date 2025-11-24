package com.example.zdarzenia;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyEventExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Naciśnij jakiś klawisz (Esc lub A)");
        VBox root = new VBox(10, statusLabel);
        Scene scene = new Scene(root, 300, 200);

        // Zdarzenie KEY_PRESSED
        scene.setOnKeyPressed(e -> {
            // Sprawdzenie konkretnego klawisza (np. ESCAPE)
            if (e.getCode() == KeyCode.ESCAPE) {
                statusLabel.setText("Naciśnięto klawisz ESCAPE! Aplikacja zakończy się.");
                primaryStage.close();
            } else {
                statusLabel.setText("Naciśnięto klawisz: " + e.getText()
                        + " (KeyCode: " + e.getCode() + ")");
            }
        });

        // Zdarzenie KEY_RELEASED (wywołane po zwolnieniu klawisza 'A')
        scene.setOnKeyReleased(e -> {
            if (e.getCode() == KeyCode.A) {
                System.out.println("Klawisz A został zwolniony.");
            }
        });

        primaryStage.setTitle("Obsługa Zdarzeń Klawiatury");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
