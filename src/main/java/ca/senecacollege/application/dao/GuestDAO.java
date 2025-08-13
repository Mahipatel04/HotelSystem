package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection;
import ca.senecacollege.application.model.Guest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GuestDAO {

    public List<Guest> getAllGuests() throws SQLException {
        String sql = "SELECT GuestID, FirstName, LastName, Email, PhoneNumber, RoomNumber, Status FROM Guest";
        List<Guest> guests = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Guest guest = new Guest(
                        rs.getInt("GuestID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Email"),
                        rs.getString("PhoneNumber"),
                        rs.getString("RoomNumber"),
                        rs.getString("Status")
                );
                guests.add(guest);
            }
        }
        return guests;
    }

    public int addGuest(String firstName, String lastName, String email, String phoneNumber, String roomNumber) throws SQLException {
        String sql = "INSERT INTO Guest (FirstName, LastName, Email, PhoneNumber, RoomNumber, Status) VALUES (?, ?, ?, ?, ?, ?)";
        String getIDSql = "SELECT last_insert_rowid() AS lastId";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             Statement stmt = conn.createStatement()) {

            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setString(3, email);
            pstmt.setString(4, phoneNumber);
            pstmt.setString(5, roomNumber);
            pstmt.setString(6, "Checked-in");
            pstmt.executeUpdate();

            ResultSet rs = stmt.executeQuery(getIDSql);
            if (rs.next()) {
                return rs.getInt("lastId");
            }
        }
        return -1;
    }

    // NEW METHOD: Finds a guest by their phone number
    public Guest findGuestByPhoneNumber(String phoneNumber) throws SQLException {
        String sql = "SELECT GuestID, FirstName, LastName, Email, PhoneNumber, RoomNumber, Status FROM Guest WHERE PhoneNumber = ?";
        Guest guest = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, phoneNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    guest = new Guest(
                            rs.getInt("GuestID"),
                            rs.getString("FirstName"),
                            rs.getString("LastName"),
                            rs.getString("Email"),
                            rs.getString("PhoneNumber"),
                            rs.getString("RoomNumber"),
                            rs.getString("Status")
                    );
                }
            }
        }
        return guest;
    }

    // NEW METHOD: Updates a guest's status
    public void updateGuestStatus(String phoneNumber, String newStatus) throws SQLException {
        String sql = "UPDATE Guest SET Status = ? WHERE PhoneNumber = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newStatus);
            pstmt.setString(2, phoneNumber);
            pstmt.executeUpdate();
        }
    }
    // Add this new method to save feedback
    public void saveGuestFeedback(String phoneNumber, String feedbackText) throws SQLException {
        String sql = "UPDATE Guest SET Feedback = ? WHERE PhoneNumber = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, feedbackText);
            pstmt.setString(2, phoneNumber);
            pstmt.executeUpdate();
        }
    }
}