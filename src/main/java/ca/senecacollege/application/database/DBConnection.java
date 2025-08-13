package ca.senecacollege.application.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Change this line to save the database in the 'data' folder
    private static final String DB_URL = "jdbc:sqlite:data/hotel_system.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}