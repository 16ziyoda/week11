package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {

    @Override
    public void start(Stage stage) {
        // Create a BorderPane as the root (scene 400x250)
        BorderPane root = new BorderPane();

        // 1. Top: HBox with fictional student name and navy background
        HBox topHBox = new HBox();
        topHBox.setPadding(new Insets(12));
        Label nameLabel = new Label("John Doe"); // Fictional name
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        topHBox.setStyle("-fx-background-color: #232C3E;"); // Navy background
        topHBox.getChildren().add(nameLabel);
        root.setTop(topHBox);

        // 2. Center: GridPane showing Department, Year, and GPA
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Department:"), 0, 0);
        grid.add(new Label("Computer Science"), 1, 0);

        grid.add(new Label("Year:"), 0, 1);
        grid.add(new Label("2024"), 1, 1);

        grid.add(new Label("GPA:"), 0, 2);
        grid.add(new Label("3.9"), 1, 2);

        root.setCenter(grid);

        // 3. Bottom: Label with university name and light gray background
        Label footerLabel = new Label("New Uzbekistan University");
        footerLabel.setPadding(new Insets(8));
        footerLabel.setMaxWidth(Double.MAX_VALUE);
        footerLabel.setAlignment(Pos.CENTER);
        footerLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        root.setBottom(footerLabel);

        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Profile Card");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
