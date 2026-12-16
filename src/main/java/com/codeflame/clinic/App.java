
package com.codeflame.clinic;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        Label heading = new Label("Clinic Queue Management System");
        Label message = new Label("JavaFX is working successfully!");

        VBox root = new VBox(20);
        root.getChildren().addAll(heading, message);
        root.setStyle("-fx-padding: 40; -fx-alignment: center;");

        Scene scene = new Scene(root, 700, 450);

        stage.setTitle("Clinic Queue Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
