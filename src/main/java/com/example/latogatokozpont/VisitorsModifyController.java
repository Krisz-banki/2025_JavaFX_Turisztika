package com.example.latogatokozpont;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class VisitorsModifyController implements Initializable {
    @FXML
    private Label errorMessage;
    @FXML
    private TextField visitorName, visitorNationality;
    @FXML
    private ComboBox visitor, event, ticketType;

    private Connection conn;
    private ObservableList<Visitor> visitors;
    private ObservableList<Event> events;
    private ObservableList<Ticket> tickets;

    public Ticket getSelectedTicketById(int id) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT jegytipus_id, jegytipus_megnevezes, jegytipus_szorzo FROM jegytipus WHERE jegytipus_id=?");
            stmt.setString(1, String.valueOf(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int jegyId = rs.getInt("jegytipus_id");
                String megnevezes = rs.getString("jegytipus_megnevezes");
                float szorzo = rs.getFloat("jegytipus_szorzo");
                Ticket t = new Ticket(jegyId, megnevezes, szorzo);
                rs.close();
                return t;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public Event getSelectedEventById(int id) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT esemeny_id, esemeny_helyszin, esemeny_datum, esemeny_tema, esemeny_ar FROM esemeny WHERE esemeny_id=?");
            stmt.setString(1, String.valueOf(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int esemenyId = rs.getInt("esemeny_id");
                String helyszin = rs.getString("esemeny_helyszin");
                String datum = rs.getString("esemeny_datum");
                String tema = rs.getString("esemeny_tema");
                int ar = rs.getInt("esemeny_ar");
                Event e = new Event(esemenyId, ar, helyszin, datum, tema);
                rs.close();
                return e;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void loadVisitors() {
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT latogato_id, latogato_nev, latogato_nemzetiseg, latogato_datum, jegytipus_id, esemeny_id FROM latogato");
            while (rs.next()) {
                int id = rs.getInt("latogato_id");
                String nev = rs.getString("latogato_nev");
                String nemzetiseg = rs.getString("latogato_nemzetiseg");
                String datum = rs.getString("latogato_datum");
                int ticket_id = rs.getInt("jegytipus_id");
                int event_id = rs.getInt("esemeny_id");
                Visitor v = new Visitor(id, nev, nemzetiseg, datum);
                visitors.add(v);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        conn = DatabaseConnection.getConnection();
        visitors = FXCollections.observableArrayList();

        loadVisitors();

        visitor.setItems(visitors);
    }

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

    public void ticketsLoad() {
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT jegytipus_id, jegytipus_megnevezes, jegytipus_szorzo FROM jegytipus");
            while (rs.next()) {
                int id = rs.getInt("jegytipus_id");
                String megnevezes = rs.getString("jegytipus_megnevezes");
                float szorzo = rs.getFloat("jegytipus_szorzo");
                Ticket t = new Ticket(id, megnevezes, szorzo);
                tickets.add(t);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public int getVisitorTicketIdById(int id) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT jegytipus_id FROM latogato WHERE latogato_id=?");
            stmt.setString(1, String.valueOf(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int jegytipus_id = rs.getInt("jegytipus_id");
                rs.close();
                return jegytipus_id;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return -1;
    }

    public int getVisitorEventIdById(int id) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT esemeny_id FROM latogato WHERE latogato_id=?");
            stmt.setString(1, String.valueOf(id));
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int esemeny_id = rs.getInt("esemeny_id");
                rs.close();
                return esemeny_id;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return -1;
    }

    public void loadData() {
        Visitor selectedVisitor;
        if(visitor.getValue() == null || visitor.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva látogató!");
        } else {
            selectedVisitor = (Visitor) visitor.getValue();
            if (selectedVisitor == null) {
                errorMessage.setText("Nincsen kiválasztva esemény!");
            } else {
                visitorName.setText(selectedVisitor.getLatogato_nev());
                visitorNationality.setText(selectedVisitor.getLatogato_nemzetiseg());

                events = FXCollections.observableArrayList();
                tickets = FXCollections.observableArrayList();

                eventsLoad();
                ticketsLoad();

                event.setItems(events);
                ticketType.setItems(tickets);

                Ticket selectedTicket = getSelectedTicketById(getVisitorTicketIdById(selectedVisitor.getLatoato_id()));
                Event selectedEvent = getSelectedEventById(getVisitorEventIdById(selectedVisitor.getLatoato_id()));
                if(selectedTicket == null || selectedEvent == null) {
                    errorMessage.setText("Hibás jegytípus vagy esemény!");
                } else {
                    ticketType.setValue(selectedTicket);
                    event.setValue(selectedEvent);
                }
            }
        }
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

    public int getLatogatoIdByName(String name) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT latogato_id FROM latogato WHERE latogato_nev=?");
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int id = rs.getInt("latogato_id");
                rs.close();
                return id;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return -1;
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

    public int getJegytipusIdByName(String name) {
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement("SELECT jegytipus_id FROM jegytipus WHERE jegytipus_megnevezes=?");
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                int id = rs.getInt("jegytipus_id");
                rs.close();
                return id;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return -1;
    }

    public void visitorModifySuccess() {
        Stage popupStage = new Stage();
        popupStage.initModality(Modality.APPLICATION_MODAL);
        popupStage.setTitle("Értesítés");

        Label messageLabel = new Label("Látogató sikeresen módosítva!");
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

    public void emptyingFields() {
        visitor.setValue("");
        visitorName.setText("");
        visitorNationality.setText("");
        event.setValue("");
        ticketType.setValue("");
        errorMessage.setText("");
    }

    public void visitorModify() {
        boolean ok = true;
        String latogato_nev = visitorName.getText();
        String latogato_nemzetiseg = visitorNationality.getText();
        String latogato = "";
        String esemeny = "";
        String jegytipus = "";
        if(visitor.getValue() == null || visitor.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva látogató!");
            ok = false;
        } else {
            latogato = visitor.getValue().toString();
        }
        if(event.getValue() == null || event.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva esemény!");
            ok = false;
        } else {
            esemeny = event.getValue().toString();
        }
        if(ticketType.getValue() == null || ticketType.getValue() == "") {
            errorMessage.setText("Nincsen kiválasztva jegytípus!");
            ok = false;
        } else {
            jegytipus = ticketType.getValue().toString();
        }
        int latogato_id = -1;
        int esemeny_id = -1;
        int jegytipus_id = -1;

        if(!isCorrectString(latogato_nev, 35)) {
            errorMessage.setText("Hibás név!");
            ok = false;
        } else if(!isCorrectString(latogato_nemzetiseg, 35)) {
            errorMessage.setText("Hibás nemzetiség!");
            ok = false;
        } else if(!isCorrectString(esemeny, 35)) {
            errorMessage.setText("Hibás esemény!");
            ok = false;
        } else if(!isCorrectString(jegytipus, 35)) {
            errorMessage.setText("Hibás jegytípus!");
            ok = false;
        }  else if(!isCorrectString(latogato, 35)) {
            errorMessage.setText("Hibás látogató!");
            ok = false;
        } else {
            latogato_id = getLatogatoIdByName(latogato);
            esemeny_id = getEsemenyIdByName(esemeny);
            jegytipus_id = getJegytipusIdByName(jegytipus);

            if(latogato_id == -1) {
                errorMessage.setText("Nincs ilyen látogató az adatbázisban!");
                ok = false;
            } else if (esemeny_id == -1) {
                errorMessage.setText("Nincs ilyen esemény az adatbázisban!");
                ok = false;
            } else if (jegytipus_id == -1) {
                errorMessage.setText("Nincs ilyen jegytípus az adatbázisban!");
                ok = false;
            }
        }

        if(ok) {
            PreparedStatement stmt = null;
            try {
                stmt = conn.prepareStatement("UPDATE latogato SET latogato_nev=?, latogato_nemzetiseg=?, esemeny_id=?, jegytipus_id=? WHERE latogato_id=?");
                stmt.setString(1, latogato_nev);
                stmt.setString(2, latogato_nemzetiseg);
                stmt.setInt(3, esemeny_id);
                stmt.setInt(4, jegytipus_id);
                stmt.setInt(5, latogato_id);
                stmt.executeUpdate();
                for (Visitor v : visitors) {
                    if (v.getLatoato_id() == latogato_id) {
                        v.setLatogato_nev(latogato_nev);
                        v.setLatogato_nemzetiseg(latogato_nemzetiseg);
                    }
                }
                visitorModifySuccess();
                emptyingFields();
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }

}
