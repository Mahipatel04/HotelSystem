package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection;
import ca.senecacollege.application.model.Reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    // Existing method to get reservations
    public List<Reservation> getGuestReservations(int guestId) throws SQLException {
        String sql = "SELECT * FROM Reservation WHERE GuestID = ?";
        List<Reservation> reservations = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, guestId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Reservation reservation = new Reservation(
                            rs.getInt("ReservationID"),
                            rs.getInt("GuestID"),
                            rs.getString("RoomNumber"),
                            rs.getString("CheckInDate"),
                            rs.getString("CheckOutDate")
                    );
                    reservations.add(reservation);
                }
            }
        }
        return reservations;
    }

    // NEW METHOD: Adds a reservation
    public void addReservation(int guestId, String roomNumber, String checkInDate, String checkOutDate) throws SQLException {
        String sql = "INSERT INTO Reservation (GuestID, RoomNumber, CheckInDate, CheckOutDate) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, guestId);
            pstmt.setString(2, roomNumber);
            pstmt.setString(3, checkInDate);
            pstmt.setString(4, checkOutDate);
            pstmt.executeUpdate();
        }
    }
}