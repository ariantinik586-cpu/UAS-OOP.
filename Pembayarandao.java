/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author HYPE
 */

import model.Member;
import model.Paket;
import model.Pembayaran;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Pembayarandao {
    
    private Memberdao memberdao = new Memberdao();
    private Paketdao paketdao = new Paketdao();
    
    // CREATE
    public boolean create(Pembayaran pembayaran) {
        String sql = "INSERT INTO pembayaran (id_member, id_paket, tanggal_bayar, jumlah_bayar, metode_bayar, status_bayar) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, pembayaran.getMember().getIdMember());
            ps.setInt(2, pembayaran.getPaket().getIdPaket());
            ps.setDate(3, pembayaran.getTanggalBayar());
            ps.setDouble(4, pembayaran.getJumlahBayar());
            ps.setString(5, pembayaran.getMetodeBayar());
            ps.setString(6, pembayaran.getStatusBayar());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // READ BY MEMBER
    public List<Pembayaran> getByMember(int idMember) {
        List<Pembayaran> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran WHERE id_member = ? ORDER BY tanggal_bayar DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idMember);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Pembayaran p = new Pembayaran();
                p.setIdPembayaran(rs.getInt("id_pembayaran"));
                
                Member member = memberdao.getById(rs.getInt("id_member"));
                p.setMember(member);
                
                Paket paket = paketdao.getById(rs.getInt("id_paket"));
                p.setPaket(paket);
                
                p.setTanggalBayar(rs.getDate("tanggal_bayar"));
                p.setJumlahBayar(rs.getDouble("jumlah_bayar"));
                p.setMetodeBayar(rs.getString("metode_bayar"));
                p.setStatusBayar(rs.getString("status_bayar"));
                
                list.add(p);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // GET TOTAL PEMBAYARAN PER MEMBER
    public double getTotalPembayaranByMember(int idMember) {
        String sql = "SELECT SUM(jumlah_bayar) AS total FROM pembayaran WHERE id_member = ? AND status_bayar = 'Lunas'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, idMember);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // GET ALL PEMBAYARAN
    public List<Pembayaran> getAll() {
        List<Pembayaran> list = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran ORDER BY tanggal_bayar DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Pembayaran p = new Pembayaran();
                p.setIdPembayaran(rs.getInt("id_pembayaran"));
                
                Member member = memberdao.getById(rs.getInt("id_member"));
                p.setMember(member);
                
                Paket paket = paketdao.getById(rs.getInt("id_paket"));
                p.setPaket(paket);
                
                p.setTanggalBayar(rs.getDate("tanggal_bayar"));
                p.setJumlahBayar(rs.getDouble("jumlah_bayar"));
                p.setMetodeBayar(rs.getString("metode_bayar"));
                p.setStatusBayar(rs.getString("status_bayar"));
                
                list.add(p);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
