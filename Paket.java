/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HYPE
 */

public class Paket {
    private int idPaket;
    private String namaPaket;
    private int durasi; // dalam hari
    private double harga;
    private String deskripsi;

    public Paket() {}

    public Paket(int idPaket, String namaPaket, int durasi, double harga, String deskripsi) {
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }

    // GETTER & SETTER
    public int getIdPaket() { return idPaket; }
    public void setIdPaket(int idPaket) { this.idPaket = idPaket; }
    public String getNamaPaket() { return namaPaket; }
    public void setNamaPaket(String namaPaket) { this.namaPaket = namaPaket; }
    public int getDurasi() { return durasi; }
    public void setDurasi(int durasi) { this.durasi = durasi; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    
    @Override
    public String toString() {
        return namaPaket + " (Rp " + harga + ")";
    }
}