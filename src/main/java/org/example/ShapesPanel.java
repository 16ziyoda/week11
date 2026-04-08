package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ShapesPanel extends Application {

    @Override
    public void start(Stage stage) {
        // 1. A red-filled Rectangle (80x60) with rounded corners [cite: 14, 15]
        Rectangle rect = new Rectangle(80, 60, Color.RED);
        rect.setArcWidth(20);
        rect.setArcHeight(20);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        // 2. A blue-filled Circle (radius 40) [cite: 14, 16]
        Circle circle = new Circle(40, Color.BLUE);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(2);

        // 3. A green-filled Ellipse (radiusX 50, radiusY 30) [cite: 14, 17]
        Ellipse ellipse = new Ellipse(50, 30);
        ellipse.setFill(Color.GREEN);
        ellipse.setStroke(Color.BLACK);
        ellipse.setStrokeWidth(2);

        // Arrange in HBox with spacing 20 and padding 20 [cite: 14]
        HBox hbox = new HBox(20, rect, circle, ellipse);
        hbox.setPadding(new Insets(20));

        // Window title "Shapes" and size 400x200 [cite: 14, 18]
        Scene scene = new Scene(hbox, 400, 200);
        stage.setTitle("Shapes");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
