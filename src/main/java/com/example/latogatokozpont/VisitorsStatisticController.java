package com.example.latogatokozpont;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class VisitorsStatisticController implements Initializable {
    @FXML
    private Label visitorsInLastMonth, mostVisitorsNationality, mostPopularEvent;
    @FXML
    private BarChart<String, Number> visitorChart;
    @FXML
    private CategoryAxis xAxis;
    @FXML
    private NumberAxis yAxis;

    private Connection conn;

    public String getVisitorsInLastMonth() {
        int cnt = 0;
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT latogato_id, latogato_datum, latogato_nemzetiseg FROM latogato WHERE latogato_datum >= DATE_SUB(CURRENT_DATE, INTERVAL 1 MONTH)");
            while (rs.next()) {
                cnt++;
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return String.valueOf(cnt);
    }

    public String getVisitorsNationality() {
        Statement stmt = null;
        String mostFrequentNationality = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT latogato_nemzetiseg, COUNT(*) AS count FROM latogato GROUP BY latogato_nemzetiseg ORDER BY count DESC LIMIT 1");

            if (rs.next()) {
                mostFrequentNationality = rs.getString("latogato_nemzetiseg");
            }

            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return mostFrequentNationality;
    }

    public String getMostPopularEvent() {
        String mostPopularEvent = null;
        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT e.esemeny_tema, COUNT(l.latogato_id) AS visitor_count " +
                            "FROM latogato l " +
                            "JOIN esemeny e ON l.esemeny_id = e.esemeny_id " +
                            "GROUP BY e.esemeny_id " +
                            "ORDER BY visitor_count DESC " +
                            "LIMIT 1"
            );

            if (rs.next()) {
                mostPopularEvent = rs.getString("esemeny_tema");
            }

            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return mostPopularEvent;
    }




    public void loadDatas() {
        String lastMounthVisitors = getVisitorsInLastMonth();
        String visitorsNationality = getVisitorsNationality();
        String popularEvent = getMostPopularEvent();

        visitorsInLastMonth.setText(lastMounthVisitors);
        mostVisitorsNationality.setText(visitorsNationality);
        mostPopularEvent.setText(popularEvent);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Látogatók száma");

        Statement stmt = null;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DATE_FORMAT(latogato_datum, '%Y-%m') AS month, COUNT(latogato_id) AS count FROM latogato GROUP BY month ORDER BY month DESC");

            while (rs.next()) {
                String month = rs.getString("month");
                int count = rs.getInt("count");
                series.getData().add(new XYChart.Data<>(month, count));
            }

            rs.close();
        } catch (SQLException e) {
            System.out.println(e);
        }

        visitorChart.getData().clear();
        visitorChart.getData().add(series);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        conn = DatabaseConnection.getConnection();

        loadDatas();
    }

    public void refresh() {
        loadDatas();
    }
}
