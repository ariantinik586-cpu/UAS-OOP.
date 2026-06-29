/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HYPE
 */

package model;

public class Student {
    private String nim;
    private String nama;
    private String matakuliah;
    private String kodeSKS;
    private double nilai;
    private String semester;
    private String dosen;
    private String nilaiHuruf;

    // Constructor kosong (buat JDBC)
    public Student() {}

    // Constructor lengkap
    public Student(String nim, String nama, String matakuliah, String kodeSKS, 
                   double nilai, String semester, String dosen, String nilaiHuruf) {
        this.nim = nim;
        this.nama = nama;
        this.matakuliah = matakuliah;
        this.kodeSKS = kodeSKS;
        this.nilai = nilai;
        this.semester = semester;
        this.dosen = dosen;
        this.nilaiHuruf = nilaiHuruf;
    }

    // GETTER & SETTER
    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getMatakuliah() { return matakuliah; }
    public void setMatakuliah(String matakuliah) { this.matakuliah = matakuliah; }
    
    public String getKodeSKS() { return kodeSKS; }
    public void setKodeSKS(String kodeSKS) { this.kodeSKS = kodeSKS; }
    
    public double getNilai() { return nilai; }
    public void setNilai(double nilai) { this.nilai = nilai; }
    
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    
    public String getDosen() { return dosen; }
    public void setDosen(String dosen) { this.dosen = dosen; }
    
    public String getNilaiHuruf() { return nilaiHuruf; }
    public void setNilaiHuruf(String nilaiHuruf) { this.nilaiHuruf = nilaiHuruf; }
}