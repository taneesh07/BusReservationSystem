package com.srm.busconnect;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;
import java.net.URL;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;

        // Load Login View
        // Note: Using file path for now since we haven't set up resource folders in
        // classpath in a typical IDE way
        // In a real jar build, we would use getClass().getResource(...)

        URL url = new File("resources/fxml/LoginView.fxml").toURI().toURL();
        Parent root = FXMLLoader.load(url);

        Scene scene = new Scene(root);

        // Load CSS
        File cssFile = new File("resources/styles/style.css");
        scene.getStylesheets().add(cssFile.toURI().toURL().toExternalForm());

        stage.setTitle("SRM BusConnect - Professional Bus Booking");
        stage.setScene(scene);
        stage.show();
    }

    public static void setRoot(String fxml) {
        try {
            URL url = new File("resources/fxml/" + fxml + ".fxml").toURI().toURL();
            Parent root = FXMLLoader.load(url);
            Scene scene = primaryStage.getScene();
            scene.setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
