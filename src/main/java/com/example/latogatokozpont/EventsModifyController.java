package com.example.latogatokozpont;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.ResourceBundle;

public class EventsModifyController implements Initializable {
    @FXML
    private Label errorMessage;
    @FXML
    private ComboBox event;
    @FXML
    private TextField eventLocation, eventPrice;
    @FXML
    private DatePicker eventDate;

    private Connection conn;
    private ObservableList<Event> events;

    public void eventsLoad() {
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT esemeny_id, esemeny_helyszin, esemeny_datum, esemeny_tema, esemeny_ar FROM esemeny");
            while (rs.next()) {
                int id = rs.getInt("esemeny_id");
                String helyszin = rs.getString("esemeny_helyszin");
                String datum = rs.getString("esemeny_datum");
                String tema = rs.getString("esemeny_tema");
                int ar = rs.getInt("esemeny_ar");
                Event e = new Event(id, ar, datum, helyszin, tema);
                events.add(e);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        conn = DatabaseConnection.getConnection();
        events = FXCollections.observableArrayList();

        eventsLoad();

        event.setItems(events);
    }

    public void loadData() {
        Event selectedEvent;
        if(event.getValue() == null || event.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva esemény!");
        } else {
            selectedEvent = (Event) event.getValue();
            if (selectedEvent == null) {
                errorMessage.setText("Nincsen kiválasztva esemény!");
            } else {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                LocalDate date = LocalDate.parse(selectedEvent.getEsemeny_datum(), formatter);
                eventDate.setValue(date);
                eventLocation.setText(selectedEvent.getEsemeny_helyszin());
                eventPrice.setText(String.valueOf(selectedEvent.getEsemeny_ar()));
            }
        }
    }

    public void eventSelected() {
        loadData();
    }

    public boolean isName(String data) {
        if(!Character.isUpperCase(data.charAt(0))) {
            return false;
        }
        for(int i = 1; i < data.length(); i++) {
            if(!Character.isLowerCase(data.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean isCorrectString(String data, int size) {
        data = data.trim();
        if(data.length() > size || data.isEmpty()) {
            return false;
        }
        String[] parts = data.split(" ");
        for(int i = 0; i < parts.length; i++) {
            if(!isName(parts[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean isCorrectDate(String data, int size) {
        String[] numbers = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
        data = data.trim();
        if(data.length() > size || data.isEmpty()) {
            return false;
        }
        if (data.charAt(4) != '-' || data.charAt(7) != '-') {
            return false;
        }
        String[] parts = data.split("-");
        for(int i = 0; i < parts.length; i++) {
            if(i != parts[i].length()) {
                String currentChar = String.valueOf(data.charAt(i));
                if (!Arrays.asList(numbers).contains(currentChar)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isCorrectInt(String data, int size) {
        int num = 0;
        data = data.trim();
        if(data.isEmpty()) {
            return false;
        }
        try{
            num = Integer.parseInt(data);
        } catch (NumberFormatException NFE) {
            return false;
        }
        if(num > size) {
            return false;
        }
        return true;
    }

    public int getEsemenyIdByName(String name) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT esemeny_id FROM esemeny WHERE esemeny_tema=?");
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int id = rs.getInt("esemeny_id");
                rs.close();
                return id;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return -1;
    }

    public void emptyingFields() {
        eventLocation.setText("");
        eventDate.setValue(null);
        event.setValue("");
        eventPrice.setText("");
        errorMessage.setText("");
    }

    public void eventModifySuccess() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Értesítés");

        Label messageLabel = new Label("Esemény sikeresen módosítva!");
        Button closeButton = new Button("OK");
        closeButton.setOnAction(e -> popupStage.close());

        VBox layout = new VBox(20);
        layout.getChildren().addAll(messageLabel, closeButton);
        layout.setStyle("-fx-alignment: center; -fx-padding: 20px;");

        Scene scene = new Scene(layout, 300, 150);
        popupStage.setScene(scene);
        popupStage.centerOnScreen();
        popupStage.showAndWait();
    }

    public void eventModify() {
        boolean ok = true;
        String esemeny_helyszin = eventLocation.getText();
        String esemeny_datum = String.valueOf(eventDate.getValue());
        String esemeny_tema = "";
        if(event.getValue() == null || event.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva esemény!");
            ok = false;
        } else {
            esemeny_tema = event.getValue().toString();
        }
        String esemeny_ar = eventPrice.getText();
        int esemeny_id = -1;


        if(!isCorrectString(esemeny_helyszin, 35)) {
            errorMessage.setText("Hibás helyszín!");
            ok = false;
        } else if(!isCorrectDate(esemeny_datum, 10)) {
            errorMessage.setText("Hibás dátum!");
            ok = false;
        } else if(!isCorrectString(String.valueOf(esemeny_tema), 35)) {
            errorMessage.setText("Hibás téma!");
            ok = false;
        } else if(!isCorrectInt(esemeny_ar, 99999)) {
            errorMessage.setText("Hibás ár!");
            ok = false;
        } else {
            esemeny_id = getEsemenyIdByName(esemeny_tema);

            if(esemeny_id == -1) {
                errorMessage.setText("Nincs ilyen esemény az adatbázisban!");
                ok = false;
            }
        }

        if(ok) {
            PreparedStatement stmt = null;
            try {
                stmt = conn.prepareStatement("UPDATE esemeny SET esemeny_helyszin=?, esemeny_datum=?, esemeny_tema=?, esemeny_ar=? WHERE esemeny_id=?");
                stmt.setString(1, esemeny_helyszin);
                stmt.setString(2, esemeny_datum);
                stmt.setString(3, esemeny_tema);
                stmt.setString(4, esemeny_ar);
                stmt.setInt(5, esemeny_id);
                stmt.executeUpdate();
                for (Event e : events) {
                    if (e.getEsemeny_id() == esemeny_id) {
                        e.setEsemeny_helyszin(esemeny_helyszin);
                        e.setEsemeny_datum(esemeny_datum);
                        e.setEsemeny_tema(esemeny_tema);
                        e.setEsemeny_ar(Integer.parseInt(esemeny_ar));
                    }
                }
                eventModifySuccess();
                emptyingFields();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }
}
