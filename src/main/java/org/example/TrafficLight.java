package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Create three circles with radius 30
        Circle redCircle = new Circle(30, Color.RED);
        Circle yellowCircle = new Circle(30, Color.YELLOW);
        Circle greenCircle = new Circle(30, Color.GREEN);

        // 2. Give each a dark gray stroke of width 2
        redCircle.setStroke(Color.DARKGRAY);
        redCircle.setStrokeWidth(2);

        yellowCircle.setStroke(Color.DARKGRAY);
        yellowCircle.setStrokeWidth(2);

        greenCircle.setStroke(Color.DARKGRAY);
        greenCircle.setStrokeWidth(2);

        // 3. Set red as active (opacity 1.0) and others as dim (opacity 0.3)
        redCircle.setOpacity(1.0);
        yellowCircle.setOpacity(0.3);
        greenCircle.setOpacity(0.3);

        // 4. Add a Text node reading "Stop" in bold, size 18
        Text stopText = new Text("Stop");
        stopText.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        stopText.setFill(Color.WHITE); // Optional: makes it visible on dark background

        // Arrange in a VBox (spacing 5, padding 20, centered)
        VBox vbox = new VBox(5, redCircle, yellowCircle, greenCircle, stopText);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));

        Scene scene = new Scene(vbox, 200, 350);

        // 5. Set the scene background to dark gray
        scene.setFill(Color.DARKGRAY);

        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}