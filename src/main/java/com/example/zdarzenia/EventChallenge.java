package com.example.zdarzenia;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class EventChallenge extends Application {

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setPrefSize(300, 200);
        root.setStyle("-fx-background-color: lightblue;"); // Początkowy kolor

        // Uzupełnij kod tutaj: Zarejestruj handler dla zdarzenia myszy
        // i sprawdź, czy było to podwójne kliknięcie.

        // --- START UZUPEŁNIANIA ---
        root.setOnMouseClicked(e -> {
            if (e.getClickCount() >= 2/* WARUNEK SPRAWDZAJĄCY PODWÓJNE KLIKNIĘCIE */) {
                root.setStyle("-fx-background-color: red;");
            }
        });
        // --- KONIEC UZUPEŁNIANIA ---

        primaryStage.setTitle("Zadanie: Podwójne Kliknięcie");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }
}
