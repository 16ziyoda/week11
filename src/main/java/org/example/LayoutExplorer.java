package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutExplorer extends Application {

    @Override
    public void start(Stage stage) {
        // Create a BorderPane as the root
        BorderPane root = new BorderPane();

        // 1. Top: A gold-background HBox containing buttons
        HBox topHBox = new HBox(10, new Button("File"), new Button("Save"), new Button("Cancel"));
        topHBox.setPadding(new Insets(10)); //
        topHBox.setStyle("-fx-background-color: gold;"); //
        root.setTop(topHBox);

        // 2. Left: A VBox with a Label and course labels [cite: 32]
        VBox leftVBox = new VBox(8,
                new Label("Courses"),
                new Label("CS101"),
                new Label("CS201"),
                new Label("CS221"),
                new Label("CS301")
        );
        leftVBox.setPadding(new Insets(10)); // [cite: 32]
        root.setLeft(leftVBox);

        // 3. Center: A GridPane with Label/TextField pairs for names
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER); //
        grid.setHgap(5); //
        grid.setVgap(5); //
        grid.setPadding(new Insets(10)); //

        // Row 0: First Name
        grid.add(new Label("First Name:"), 0, 0);
        grid.add(new TextField(), 1, 0);

        // Row 1: Last Name
        grid.add(new Label("Last Name:"), 0, 1);
        grid.add(new TextField(), 1, 1);

        root.setCenter(grid);

        // Set the scene size to 450x300
        Scene scene = new Scene(root, 450, 300);
        stage.setTitle("Layout Explorer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
