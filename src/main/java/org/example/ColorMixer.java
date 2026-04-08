package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Declare three double variables for R, G, B (between 0.0 and 1.0)
        double r = 0.23; // Example: 23% Red
        double g = 0.50; // Example: 50% Green
        double b = 0.80; // Example: 80% Blue

        // 2. Create a Rectangle (200x200) filled with the custom color
        Color customColor = new Color(r, g, b, 1.0);
        Rectangle colorBox = new Rectangle(200, 200, customColor);

        // 3. Text labels showing the decimal values
        Text rLabel = new Text(String.format("R: %.2f", r));
        Text gLabel = new Text(String.format("G: %.2f", g));
        Text bLabel = new Text(String.format("B: %.2f", b));

        // 4. Hex code label in bold (e.g., #3A7FCC)
        String hex = String.format("#%02X%02X%02X",
                (int)(r * 255), (int)(g * 255), (int)(b * 255));
        Text hexLabel = new Text(hex);
        hexLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

        // 5. Arrange in a VBox (spacing 8, padding 20, centered)
        VBox vbox = new VBox(8, colorBox, rLabel, gLabel, bLabel, hexLabel);
        vbox.setAlignment(Pos.CENTER);
        vbox.setStyle("-fx-padding: 20;");

        Scene scene = new Scene(vbox);
        stage.setTitle("Color Mixer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
