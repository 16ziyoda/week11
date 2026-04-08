package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class CenteredCircle extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Use a Pane as the root [cite: 22]
        Pane pane = new Pane();

        // 4. Set radius to 50, fill to white, stroke to black, stroke width to 2 [cite: 25]
        Circle circle = new Circle(50);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(2);

        // 2. Bind circle.centerXProperty() to pane.widthProperty().divide(2)
        circle.centerXProperty().bind(pane.widthProperty().divide(2));

        // 3. Bind circle.centerYProperty() to pane.heightProperty().divide(2) [cite: 24]
        circle.centerYProperty().bind(pane.heightProperty().divide(2));

        pane.getChildren().add(circle);

        // 5. Set the scene to 300x300
        Scene scene = new Scene(pane, 300, 300);
        stage.setTitle("Centered Circle");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}