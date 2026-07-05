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
import controller.PembayaranController;
import model.Member;
import model.Paket;
import model.Pembayaran;
import javax.swing.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
public class PembayaranForm extends javax.swing.JFrame {
    private JComboBox<Member> cmbMember;
    private JComboBox<Paket> cmbPaket;
    private JTextField txtJumlahBayar;
    private JComboBox<String> cmbMetode;
    private JButton btnSimpan, btnBatal;
    private MemberController memberController;
    private PaketController paketController;
    private PembayaranController pembayaranController;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PembayaranForm.class.getName());

    /**
     * Creates new form PembayaranForm
     */
    public PembayaranForm() {
        memberController = new MemberController();
        paketController = new PaketController();
        pembayaranController = new PembayaranController();
        
        setTitle("GymFit - Input Pembayaran");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        JLabel lblTitle = new JLabel("💰 INPUT PEMBAYARAN");
        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16));
        lblTitle.setBounds(100, 10, 250, 30);
        add(lblTitle);
        
        // COMBO MEMBER
        JLabel lblMember = new JLabel("Member:");
        lblMember.setBounds(30, 50, 100, 25);
        add(lblMember);
        
        List<Member> memberList = memberController.getAll();
        cmbMember = new JComboBox<>(memberList.toArray(new Member[0]));
        cmbMember.setBounds(150, 50, 250, 25);
        add(cmbMember);
        
        // COMBO PAKET
        JLabel lblPaket = new JLabel("Paket:");
        lblPaket.setBounds(30, 90, 100, 25);
        add(lblPaket);
        
        List<Paket> paketList = paketController.getAll();
        cmbPaket = new JComboBox<>(paketList.toArray(new Paket[0]));
        cmbPaket.setBounds(150, 90, 250, 25);
        add(cmbPaket);
        
        // JUMLAH BAYAR (Otomatis dari harga paket)
        JLabel lblJumlah = new JLabel("Jumlah Bayar:");
        lblJumlah.setBounds(30, 130, 100, 25);
        add(lblJumlah);
        txtJumlahBayar = new JTextField();
        txtJumlahBayar.setBounds(150, 130, 250, 25);
        txtJumlahBayar.setEditable(false);
        add(txtJumlahBayar);
        
        // METODE BAYAR
        JLabel lblMetode = new JLabel("Metode Bayar:");
        lblMetode.setBounds(30, 170, 100, 25);
        add(lblMetode);
        cmbMetode = new JComboBox<>(new String[]{"Tunai", "Transfer", "QRIS"});
        cmbMetode.setBounds(150, 170, 250, 25);
        add(cmbMetode);
        
        // TOMBOL
        btnSimpan = new JButton("💾 Simpan");
        btnSimpan.setBounds(90, 230, 120, 30);
        add(btnSimpan);
        
        btnBatal = new JButton("❌ Batal");
        btnBatal.setBounds(230, 230, 120, 30);
        add(btnBatal);
        
        // ACTION: auto fill jumlah bayar saat pilih paket
        cmbPaket.addActionListener(e -> {
            Paket p = (Paket) cmbPaket.getSelectedItem();
            if (p != null) {
                txtJumlahBayar.setText(String.valueOf(p.getHarga()));
            }
        });
        
        // AUTO FILL AWAL
        if (cmbPaket.getSelectedItem() != null) {
            Paket p = (Paket) cmbPaket.getSelectedItem();
            txtJumlahBayar.setText(String.valueOf(p.getHarga()));
        }
        
        btnSimpan.addActionListener(e -> simpanPembayaran());
        btnBatal.addActionListener(e -> dispose());
    }
    
    private void simpanPembayaran() {
        try {
            Member member = (Member) cmbMember.getSelectedItem();
            Paket paket = (Paket) cmbPaket.getSelectedItem();
            double jumlahBayar = Double.parseDouble(txtJumlahBayar.getText().trim());
            String metodeBayar = (String) cmbMetode.getSelectedItem();
            
            Pembayaran pembayaran = new Pembayaran();
            pembayaran.setMember(member);
            pembayaran.setPaket(paket);
            pembayaran.setTanggalBayar(Date.valueOf(LocalDate.now()));
            pembayaran.setJumlahBayar(jumlahBayar);
            pembayaran.setMetodeBayar(metodeBayar);
            pembayaran.setStatusBayar("Lunas");
            
            boolean success = pembayaranController.create(pembayaran);
            
            if (success) {
                JOptionPane.showMessageDialog(this, "✅ Pembayaran berhasil!\nMember: " + member.getNama() + "\nPaket: " + paket.getNamaPaket());
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Gagal menyimpan pembayaran!");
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
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PembayaranForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
