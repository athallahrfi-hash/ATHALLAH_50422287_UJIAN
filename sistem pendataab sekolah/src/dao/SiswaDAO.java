package dao;

import models.Siswa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class SiswaDAO {
    private Connection connection;
    
    public SiswaDAO() {
        connection = DatabaseConnection.getConnection();
    }
    
    public List<Siswa> getAllSiswa() {
        List<Siswa> siswaList = new ArrayList<>();
        String query = "SELECT * FROM siswa ORDER BY nis";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Siswa siswa = new Siswa(
                    rs.getString("nis"),
                    rs.getString("nama"),
                    rs.getString("kelas"),
                    rs.getString("alamat"),
                    rs.getString("jenis_kelamin")
                );
                siswaList.add(siswa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return siswaList;
    }
    
    public boolean addSiswa(Siswa siswa) {
        String query = "INSERT INTO siswa (nis, nama, kelas, alamat, jenis_kelamin) VALUES (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, siswa.getNis());
            pstmt.setString(2, siswa.getNama());
            pstmt.setString(3, siswa.getKelas());
            pstmt.setString(4, siswa.getAlamat());
            pstmt.setString(5, siswa.getJenisKelamin());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) { // Duplicate entry
                JOptionPane.showMessageDialog(null, "NIS sudah digunakan!");
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }
    
    public boolean updateSiswa(String nisOld, Siswa siswa) {
        String query = "UPDATE siswa SET nis=?, nama=?, kelas=?, alamat=?, jenis_kelamin=? WHERE nis=?";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, siswa.getNis());
            pstmt.setString(2, siswa.getNama());
            pstmt.setString(3, siswa.getKelas());
            pstmt.setString(4, siswa.getAlamat());
            pstmt.setString(5, siswa.getJenisKelamin());
            pstmt.setString(6, nisOld);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                JOptionPane.showMessageDialog(null, "NIS sudah digunakan!");
            } else {
                e.printStackTrace();
            }
            return false;
        }
    }
    
    public boolean deleteSiswa(String nis) {
        String query = "DELETE FROM siswa WHERE nis=?";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, nis);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Siswa> searchSiswa(String keyword) {
        List<Siswa> siswaList = new ArrayList<>();
        String query = "SELECT * FROM siswa WHERE nis LIKE ? OR nama LIKE ? ORDER BY nis";
        
        try {
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Siswa siswa = new Siswa(
                    rs.getString("nis"),
                    rs.getString("nama"),
                    rs.getString("kelas"),
                    rs.getString("alamat"),
                    rs.getString("jenis_kelamin")
                );
                siswaList.add(siswa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return siswaList;
    }
    
    public int getTotalSiswa() {
        String query = "SELECT COUNT(*) as total FROM siswa";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public int getSiswaLaki() {
        String query = "SELECT COUNT(*) as total FROM siswa WHERE jenis_kelamin='L'";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public int getSiswaPerempuan() {
        String query = "SELECT COUNT(*) as total FROM siswa WHERE jenis_kelamin='P'";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    public String getKelasTerbanyak() {
        String query = "SELECT kelas, COUNT(*) as jumlah FROM siswa GROUP BY kelas ORDER BY jumlah DESC LIMIT 1";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                return rs.getString("kelas");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "-";
    }
}