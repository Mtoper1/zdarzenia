package com.example.zdarzenia;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class EventCircle extends Application {

    @Override
    public void start(Stage primaryStage) {

        // okrąg
        Circle circle = new Circle(200, 150, 40); // centerX, centerY, radius
        circle.setFill(Color.LIGHTGRAY);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(1);

        Pane root = new Pane(circle);
        root.setPrefSize(400, 300);

        Scene scene = new Scene(root);

        //  zdarzenie z klawiszem
        scene.setOnKeyPressed(e -> {
            KeyCode code = e.getCode();

            // kierunki
            switch (code) {
                case UP:
                    circle.setCenterY(circle.getCenterY() - 10);
                    break;
                case DOWN:
                    circle.setCenterY(circle.getCenterY() + 10);
                    break;
                case LEFT:
                    circle.setCenterX(circle.getCenterX() - 10);
                    break;
                case RIGHT:
                    circle.setCenterX(circle.getCenterX() + 10);
                    break;
            }

            // Powiększenie ENTER lub +
            if (code == KeyCode.ENTER || code == KeyCode.PLUS) {
                circle.setRadius(circle.getRadius() + 5);
            }

            // Pomniejszenie - lub BACK_SPACE
            if (code == KeyCode.MINUS || code == KeyCode.BACK_SPACE) {
                double current = circle.getRadius();
                if (current > 5) {
                    circle.setRadius(current - 5);
                }
            }
        });

        //  Zdarzenie myszy MOUSE_MOVED
        circle.setOnMouseMoved(e -> {
            circle.setStroke(Color.BLUE);
            circle.setStrokeWidth(3);
        });

        // Zdarzenie myszy MOUSE_EXITED
        circle.setOnMouseExited(e -> {
            circle.setStroke(Color.BLACK);
            circle.setStrokeWidth(1);
        });

        primaryStage.setTitle("Sterownik Kształtu – JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();

        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
