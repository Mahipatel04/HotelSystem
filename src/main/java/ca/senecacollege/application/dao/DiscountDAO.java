package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DiscountDAO {

    public void insertDiscount(int guestID, double discountPercentage, String reason) throws SQLException {
        String sql = "INSERT INTO Discount (GuestID, DiscountPercentage, Reason) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, guestID);
            pstmt.setDouble(2, discountPercentage);
            pstmt.setString(3, reason);
            pstmt.executeUpdate();
            System.out.println("Discount inserted successfully for GuestID: " + guestID);
        }
    }
}