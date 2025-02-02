package com.example.latogatokozpont;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.util.Objects;

public class HelloController {

    @FXML
    private BorderPane bp;

    private void loadFXML(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlFile)));
            bp.setCenter(root);
        } catch (IOException e) {
            throw new RuntimeException("Error loading FXML file: " + fxmlFile, e);
        }
    }

    public void showVisitorsAdd() {
        loadFXML("visitors-add.fxml");
    }

    public void showVisitorsModify() {
        loadFXML("visitors-modify.fxml");
    }

    public void showVisitorsRemove() {
        loadFXML("visitors-remove.fxml");
    }

    public void showEventsAdd() {
        loadFXML("events-add.fxml");
    }

    public void showEventsModify() {
        loadFXML("events-modify.fxml");
    }

    public void showEventsRemove() {
        loadFXML("events-remove.fxml");
    }

    public void showVisitorsStatistic() {
        loadFXML("visitors-statistic.fxml");
    }

    public void showOperatingInstructions() {
        loadFXML("operating-instructions.fxml");
    }

    public void showContact() {
        loadFXML("contact.fxml");
    }

    public void exitApplication() {
        Platform.exit();
    }
}