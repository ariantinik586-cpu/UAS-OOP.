/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE
 */
package dao;

import model.Student;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Studentdao {
    
    public boolean create(Student student) {
        String sql = "INSERT INTO mahasiswa (nim, nama, matakuliah, kode_sks, nilai, semester, dosen, nilai_huruf) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        // AMBIL KONEKSI BARU SETIAP QUERY!
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, student.getNim());
            ps.setString(2, student.getNama());
            ps.setString(3, student.getMatakuliah());
            ps.setString(4, student.getKodeSKS());
            ps.setDouble(5, student.getNilai());
            ps.setString(6, student.getSemester());
            ps.setString(7, student.getDosen());
            ps.setString(8, student.getNilaiHuruf());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error create: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY nim";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Student s = new Student(
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("matakuliah"),
                    rs.getString("kode_sks"),
                    rs.getDouble("nilai"),
                    rs.getString("semester"),
                    rs.getString("dosen"),
                    rs.getString("nilai_huruf")
                );
                list.add(s);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }
    
    public boolean update(Student student, String nimLama) {
        String sql = "UPDATE mahasiswa SET nim=?, nama=?, matakuliah=?, kode_sks=?, nilai=?, semester=?, dosen=?, nilai_huruf=? WHERE nim=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, student.getNim());
            ps.setString(2, student.getNama());
            ps.setString(3, student.getMatakuliah());
            ps.setString(4, student.getKodeSKS());
            ps.setDouble(5, student.getNilai());
            ps.setString(6, student.getSemester());
            ps.setString(7, student.getDosen());
            ps.setString(8, student.getNilaiHuruf());
            ps.setString(9, nimLama);
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error update: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean delete(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, nim);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Error delete: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}