/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author HYPE
 */

import controller.MemberController;
import controller.PaketController;
import model.Member;
import model.Paket;
import javax.swing.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
public class MemberForm extends javax.swing.JFrame {
    private JTextField txtNama, txtNik, txtNoHp, txtEmail, txtAlamat;
    private JComboBox<Paket> cmbPaket;
    private JButton btnSimpan, btnBatal;
    private MemberController memberController;
    private PaketController paketController;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MemberForm.class.getName());

    /**
     * Creates new form MemberForm
     */
    public MemberForm() {
         memberController = new MemberController();
        paketController = new PaketController();
        
        setTitle("GymFit - Daftar Member");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        // LABEL & FIELD
        JLabel lblTitle = new JLabel("📋 FORM PENDAFTARAN MEMBER");
        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16));
        lblTitle.setBounds(100, 10, 300, 30);
        add(lblTitle);
        
        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(30, 50, 100, 25);
        add(lblNama);
        txtNama = new JTextField();
        txtNama.setBounds(150, 50, 300, 25);
        add(txtNama);
        
        JLabel lblNik = new JLabel("NIK:");
        lblNik.setBounds(30, 90, 100, 25);
        add(lblNik);
        txtNik = new JTextField();
        txtNik.setBounds(150, 90, 300, 25);
        add(txtNik);
        
        JLabel lblNoHp = new JLabel("No HP:");
        lblNoHp.setBounds(30, 130, 100, 25);
        add(lblNoHp);
        txtNoHp = new JTextField();
        txtNoHp.setBounds(150, 130, 300, 25);
        add(txtNoHp);
        
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 170, 100, 25);
        add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(150, 170, 300, 25);
        add(txtEmail);
        
        JLabel lblAlamat = new JLabel("Alamat:");
        lblAlamat.setBounds(30, 210, 100, 25);
        add(lblAlamat);
        txtAlamat = new JTextField();
        txtAlamat.setBounds(150, 210, 300, 25);
        add(txtAlamat);
        
        JLabel lblPaket = new JLabel("Pilih Paket:");
        lblPaket.setBounds(30, 250, 100, 25);
        add(lblPaket);
        
        List<Paket> paketList = paketController.getAll();
        cmbPaket = new JComboBox<>(paketList.toArray(new Paket[0]));
        cmbPaket.setBounds(150, 250, 300, 25);
        add(cmbPaket);
        
        // TOMBOL
        btnSimpan = new JButton("💾 Simpan");
        btnSimpan.setBounds(120, 310, 120, 30);
        add(btnSimpan);
        
        btnBatal = new JButton("❌ Batal");
        btnBatal.setBounds(260, 310, 120, 30);
        add(btnBatal);
        
        // ACTION
        btnSimpan.addActionListener(e -> simpanMember());
        btnBatal.addActionListener(e -> dispose());
    }
    
    private void simpanMember() {
    try {
        String nama = txtNama.getText().trim(); // ← pake huruf kecil biar konsisten
        String nik = txtNik.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String email = txtEmail.getText().trim();
        String alamat = txtAlamat.getText().trim();
        Paket paket = (Paket) cmbPaket.getSelectedItem();
        
        if (nama.isEmpty() || nik.isEmpty() || noHp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, NIK, dan No HP wajib diisi!");
            return; // ← RETURN HARUS DI SINI!
        }
        
        // ✅ KODE INI PINDAH KE LUAR IF!
        LocalDate now = LocalDate.now();
        Date tanggalDaftar = Date.valueOf(now);
        Date tanggalAktif = Date.valueOf(now);
        Date tanggalExpired = Date.valueOf(now.plusDays(paket.getDurasi()));
        
        Member member = new Member();
        member.setNama(nama);
        member.setNik(nik);
        member.setNoHp(noHp);
        member.setEmail(email);
        member.setAlamat(alamat);
        member.setTanggalDaftar(tanggalDaftar);
        member.setTanggalAktif(tanggalAktif);
        member.setTanggalExpired(tanggalExpired);
        member.setStatus("Aktif");
        member.setPaket(paket);
        
        boolean success = memberController.create(member);
        
        if (success) {
            JOptionPane.showMessageDialog(this, "✅ Member berhasil didaftarkan!\nPaket: " + paket.getNamaPaket() + "\nAktif sampai: " + tanggalExpired);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Gagal mendaftarkan member!");
        }
        
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "❌ Error: " + e.getMessage());
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        new MemberForm().setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
