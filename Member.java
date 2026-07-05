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

public class Member {
    private int idMember;
    private String nama;
    private String nik;
    private String noHp;
    private String email;
    private String alamat;
    private Date tanggalDaftar;
    private Date tanggalAktif;
    private Date tanggalExpired;
    private String status; // "Aktif" atau "Tidak Aktif"
    private Paket paket;

    public Member() {}

    public Member(int idMember, String nama, String nik, String noHp, String email, 
                  String alamat, Date tanggalDaftar, Date tanggalAktif, 
                  Date tanggalExpired, String status, Paket paket) {
        this.idMember = idMember;
        this.nama = nama;
        this.nik = nik;
        this.noHp = noHp;
        this.email = email;
        this.alamat = alamat;
        this.tanggalDaftar = tanggalDaftar;
        this.tanggalAktif = tanggalAktif;
        this.tanggalExpired = tanggalExpired;
        this.status = status;
        this.paket = paket;
    }

    // GETTER & SETTER
    public int getIdMember() { return idMember; }
    public void setIdMember(int idMember) { this.idMember = idMember; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }
    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public Date getTanggalDaftar() { return tanggalDaftar; }
    public void setTanggalDaftar(Date tanggalDaftar) { this.tanggalDaftar = tanggalDaftar; }
    public Date getTanggalAktif() { return tanggalAktif; }
    public void setTanggalAktif(Date tanggalAktif) { this.tanggalAktif = tanggalAktif; }
    public Date getTanggalExpired() { return tanggalExpired; }
    public void setTanggalExpired(Date tanggalExpired) { this.tanggalExpired = tanggalExpired; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Paket getPaket() { return paket; }
    public void setPaket(Paket paket) { this.paket = paket; }
}