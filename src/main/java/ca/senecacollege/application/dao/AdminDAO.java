package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection; // Corrected import path
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    public static boolean validateAdminCredentials(String username, String password) {
        String sql = "SELECT * FROM Admin WHERE Username = ? AND Password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            System.err.println("Error validating admin credentials: " + e.getMessage());
            return false;
        }
    }
}