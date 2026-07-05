/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author HYPE
 */

import model.Paket;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Paketdao {
    
    // CREATE
    public boolean create(Paket paket) {
        String sql = "INSERT INTO paket (nama_paket, durasi, harga, deskripsi) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, paket.getNamaPaket());
            ps.setInt(2, paket.getDurasi());
            ps.setDouble(3, paket.getHarga());
            ps.setString(4, paket.getDeskripsi());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // READ ALL
    public List<Paket> getAll() {
        List<Paket> list = new ArrayList<>();
        String sql = "SELECT * FROM paket ORDER BY id_paket";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Paket p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));
                p.setNamaPaket(rs.getString("nama_paket"));
                p.setDurasi(rs.getInt("durasi"));
                p.setHarga(rs.getDouble("harga"));
                p.setDeskripsi(rs.getString("deskripsi"));
                list.add(p);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // READ BY ID
    public Paket getById(int id) {
        String sql = "SELECT * FROM paket WHERE id_paket = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Paket p = new Paket();
                p.setIdPaket(rs.getInt("id_paket"));
                p.setNamaPaket(rs.getString("nama_paket"));
                p.setDurasi(rs.getInt("durasi"));
                p.setHarga(rs.getDouble("harga"));
                p.setDeskripsi(rs.getString("deskripsi"));
                return p;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // UPDATE
    public boolean update(Paket paket) {
        String sql = "UPDATE paket SET nama_paket = ?, durasi = ?, harga = ?, deskripsi = ? WHERE id_paket = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, paket.getNamaPaket());
            ps.setInt(2, paket.getDurasi());
            ps.setDouble(3, paket.getHarga());
            ps.setString(4, paket.getDeskripsi());
            ps.setInt(5, paket.getIdPaket());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // DELETE
    public boolean delete(int id) {
        String sql = "DELETE FROM paket WHERE id_paket = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
