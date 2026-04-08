package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {
    @Override
    public void start(Stage stage) {
        // 1. Text node: Name
        Text nameText = new Text("Your Full Name");
        nameText.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));

        // 2. Text node: ID in Red [cite: 7]
        Text idText = new Text("Student ID: 12345");
        idText.setFill(Color.RED);

        // 3. Layout: VBox inside StackPane [cite: 8]
        VBox vbox = new VBox(10, nameText, idText);
        vbox.setAlignment(Pos.CENTER);
        StackPane root = new StackPane(vbox);

        // 4. Window configuration [cite: 9]
        Scene scene = new Scene(root, 300, 150);
        stage.setTitle("Student Card");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
