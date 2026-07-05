/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HYPE
 */

import java.sql.Date;

public class Pembayaran {
    private int idPembayaran;
    private Member member;
    private Paket paket;
    private Date tanggalBayar;
    private double jumlahBayar;
    private String metodeBayar; // "Tunai", "Transfer", "QRIS"
    private String statusBayar; // "Lunas", "Pending"

    public Pembayaran() {}

    public Pembayaran(int idPembayaran, Member member, Paket paket, Date tanggalBayar, 
                      double jumlahBayar, String metodeBayar, String statusBayar) {
        this.idPembayaran = idPembayaran;
        this.member = member;
        this.paket = paket;
        this.tanggalBayar = tanggalBayar;
        this.jumlahBayar = jumlahBayar;
        this.metodeBayar = metodeBayar;
        this.statusBayar = statusBayar;
    }

    // GETTER & SETTER
    public int getIdPembayaran() { return idPembayaran; }
    public void setIdPembayaran(int idPembayaran) { this.idPembayaran = idPembayaran; }
    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public Paket getPaket() { return paket; }
    public void setPaket(Paket paket) { this.paket = paket; }
    public Date getTanggalBayar() { return tanggalBayar; }
    public void setTanggalBayar(Date tanggalBayar) { this.tanggalBayar = tanggalBayar; }
    public double getJumlahBayar() { return jumlahBayar; }
    public void setJumlahBayar(double jumlahBayar) { this.jumlahBayar = jumlahBayar; }
    public String getMetodeBayar() { return metodeBayar; }
    public void setMetodeBayar(String metodeBayar) { this.metodeBayar = metodeBayar; }
    public String getStatusBayar() { return statusBayar; }
    public void setStatusBayar(String statusBayar) { this.statusBayar = statusBayar; }
}