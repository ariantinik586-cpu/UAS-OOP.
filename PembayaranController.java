/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author HYPE
 */

import dao.Pembayarandao;
import model.Pembayaran;
import java.util.List;

public class PembayaranController {
    private Pembayarandao pembayarandao = new Pembayarandao();
    
    public boolean create(Pembayaran pembayaran) {
        return pembayarandao.create(pembayaran);
    }
    
    public List<Pembayaran> getByMember(int idMember) {
        return pembayarandao.getByMember(idMember);
    }
    
    public double getTotalPembayaranByMember(int idMember) {
        return pembayarandao.getTotalPembayaranByMember(idMember);
    }
    
    public List<Pembayaran> getAll() {
        return pembayarandao.getAll();
    }
}
