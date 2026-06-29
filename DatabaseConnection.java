/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3307/db_nilai"; // ← SESUAIKAN!
            String username = "root";
            String password = "";
            
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Koneksi ke database berhasil!");
            return conn;
        } catch (SQLException e) {
            System.err.println("❌ Gagal koneksi: " + e.getMessage());
            return null;
        }
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("🔒 Koneksi ditutup");
            } catch (SQLException e) {
                System.err.println("Gagal menutup koneksi: " + e.getMessage());
            }
        }
    }
}