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
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Memberdao {
    
    private Paketdao paketdao = new Paketdao();
    
    // CREATE
    public boolean create(Member member) {
        String sql = "INSERT INTO member (nama, nik, no_hp, email, alamat, tanggal_daftar, tanggal_aktif, tanggal_expired, status, id_paket) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, member.getNama());
            ps.setString(2, member.getNik());
            ps.setString(3, member.getNoHp());
            ps.setString(4, member.getEmail());
            ps.setString(5, member.getAlamat());
            ps.setDate(6, member.getTanggalDaftar());
            ps.setDate(7, member.getTanggalAktif());
            ps.setDate(8, member.getTanggalExpired());
            ps.setString(9, member.getStatus());
            ps.setInt(10, member.getPaket().getIdPaket());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // READ ALL
    public List<Member> getAll() {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM member ORDER BY id_member";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Member m = new Member();
                m.setIdMember(rs.getInt("id_member"));
                m.setNama(rs.getString("nama"));
                m.setNik(rs.getString("nik"));
                m.setNoHp(rs.getString("no_hp"));
                m.setEmail(rs.getString("email"));
                m.setAlamat(rs.getString("alamat"));
                m.setTanggalDaftar(rs.getDate("tanggal_daftar"));
                m.setTanggalAktif(rs.getDate("tanggal_aktif"));
                m.setTanggalExpired(rs.getDate("tanggal_expired"));
                m.setStatus(rs.getString("status"));
                
                Paket paket = paketdao.getById(rs.getInt("id_paket"));
                m.setPaket(paket);
                
                list.add(m);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // READ BY ID
    public Member getById(int id) {
        String sql = "SELECT * FROM member WHERE id_member = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Member m = new Member();
                m.setIdMember(rs.getInt("id_member"));
                m.setNama(rs.getString("nama"));
                m.setNik(rs.getString("nik"));
                m.setNoHp(rs.getString("no_hp"));
                m.setEmail(rs.getString("email"));
                m.setAlamat(rs.getString("alamat"));
                m.setTanggalDaftar(rs.getDate("tanggal_daftar"));
                m.setTanggalAktif(rs.getDate("tanggal_aktif"));
                m.setTanggalExpired(rs.getDate("tanggal_expired"));
                m.setStatus(rs.getString("status"));
                
                Paket paket = paketdao.getById(rs.getInt("id_paket"));
                m.setPaket(paket);
                
                return m;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // UPDATE
    public boolean update(Member member) {
        String sql = "UPDATE member SET nama = ?, nik = ?, no_hp = ?, email = ?, alamat = ?, tanggal_aktif = ?, tanggal_expired = ?, status = ?, id_paket = ? WHERE id_member = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, member.getNama());
            ps.setString(2, member.getNik());
            ps.setString(3, member.getNoHp());
            ps.setString(4, member.getEmail());
            ps.setString(5, member.getAlamat());
            ps.setDate(6, member.getTanggalAktif());
            ps.setDate(7, member.getTanggalExpired());
            ps.setString(8, member.getStatus());
            ps.setInt(9, member.getPaket().getIdPaket());
            ps.setInt(10, member.getIdMember());
            
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // DELETE
    public boolean delete(int id) {
        String sql = "DELETE FROM member WHERE id_member = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // UPDATE STATUS OTOMATIS (Cek expired)
    public void updateStatusOtomatis() {
        String sql = "UPDATE member SET status = 'Tidak Aktif' WHERE tanggal_expired < CURDATE() AND status = 'Aktif'";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.executeUpdate();
            System.out.println("✅ Status member telah diperbarui otomatis");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
