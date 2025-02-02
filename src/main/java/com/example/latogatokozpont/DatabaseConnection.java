package com.example.latogatokozpont;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection conn = null;
    private final static String URL = "jdbc:mysql://localhost:3306/turisztika";
    private final static String USER = "root";
    private final static String PASSWORD = "";

    public static Connection getConnection() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException sqle) {
                System.out.println(sqle);
            }
        }
        return conn;
    }
}
