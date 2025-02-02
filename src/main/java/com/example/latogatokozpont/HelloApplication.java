package com.example.latogatokozpont;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application implements Latogatokozpont {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(FXML_PATH));
        Scene scene = createScene(fxmlLoader);

        setupStage(stage, scene);
    }

    private Scene createScene(FXMLLoader fxmlLoader) throws IOException {
        return new Scene(fxmlLoader.load(), WIDTH, HEIGHT);
    }

    private void setupStage(Stage stage, Scene scene) {
        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}