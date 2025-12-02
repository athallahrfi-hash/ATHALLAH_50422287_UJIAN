package dao;

import models.Admin;
import java.sql.*;

public class AdminDAO {
    private Connection connection;
    
    public AdminDAO() {
        connection = DatabaseConnection.getConnection();
    }
    
    public Admin login(String username, String password) {
        String query = "SELECT * FROM admin WHERE username=? AND password=?";
        Admin admin = null;
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                admin = new Admin(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return admin;
    }
    
    public boolean updateAdmin(Admin admin) {
        String query = "UPDATE admin SET nama=?, username=?, password=? WHERE id=?";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, admin.getNama());
            pstmt.setString(2, admin.getUsername());
            pstmt.setString(3, admin.getPassword());
            pstmt.setInt(4, admin.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
