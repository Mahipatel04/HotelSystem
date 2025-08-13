package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection;
import ca.senecacollege.application.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoomDAO {

    public ObservableList<Room> getAllRooms() throws SQLException {
        ObservableList<Room> rooms = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Room";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String roomNumber = rs.getString("RoomNumber");
                String roomType = rs.getString("RoomType");
                double pricePerNight = rs.getDouble("PricePerNight");
                int capacity = rs.getInt("Capacity");
                boolean isAvailable = rs.getInt("IsAvailable") == 1;

                rooms.add(new Room(roomNumber, roomType, pricePerNight, capacity, isAvailable));
            }
        }
        return rooms;
    }

    // NEW METHOD to retrieve rooms based on capacity and availability
    public ObservableList<Room> getAvailableRooms(int capacity) throws SQLException {
        ObservableList<Room> availableRooms = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Room WHERE Capacity >= ? AND IsAvailable = 1";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, capacity);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String roomNumber = rs.getString("RoomNumber");
                String roomType = rs.getString("RoomType");
                double pricePerNight = rs.getDouble("PricePerNight");
                int roomCapacity = rs.getInt("Capacity");
                boolean isAvailable = rs.getInt("IsAvailable") == 1;

                availableRooms.add(new Room(roomNumber, roomType, pricePerNight, roomCapacity, isAvailable));
            }
        }
        return availableRooms;
    }

    public Room getAvailableRoom(String roomNumber) throws SQLException {
        String sql = "SELECT * FROM Room WHERE RoomNumber = ? AND IsAvailable = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, roomNumber);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String roomType = rs.getString("RoomType");
                double pricePerNight = rs.getDouble("PricePerNight");
                int capacity = rs.getInt("Capacity");
                boolean isAvailable = rs.getInt("IsAvailable") == 1;
                return new Room(roomNumber, roomType, pricePerNight, capacity, isAvailable);
            }
        }
        return null;
    }

    public void updateRoomStatus(String roomNumber, boolean isAvailable) throws SQLException {
        String sql = "UPDATE Room SET IsAvailable = ? WHERE RoomNumber = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, isAvailable ? 1 : 0);
            pstmt.setString(2, roomNumber);
            pstmt.executeUpdate();
            System.out.println("Room " + roomNumber + " status updated to " + isAvailable);
        }
    }
}