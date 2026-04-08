package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiagonalLine extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Use a Pane as the root and create a Line with startX = 0, startY = 0
        Pane pane = new Pane();
        Line line = new Line(0, 0, 0, 0);

        // 2. Bind line.endXProperty() to pane.widthProperty()
        line.endXProperty().bind(pane.widthProperty());

        // 3. Bind line.endYProperty() to pane.heightProperty()
        line.endYProperty().bind(pane.heightProperty());

        // 4. Set stroke to green and stroke width to 3
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);

        pane.getChildren().add(line);

        // 5. Set the scene to 400x300
        Scene scene = new Scene(pane, 400, 300);
        stage.setTitle("Resize-Aware Diagonal");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
