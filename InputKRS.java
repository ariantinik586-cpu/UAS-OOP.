/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author HYPE
 */

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InputKRS extends JFrame {
    
    private JTextField txtNIM, txtKodeMK, txtNamaMK, txtSKS;
    private JButton btnSimpan, btnKembali;

    public InputKRS() {
        setTitle("Input KRS");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ========== LABEL ==========
        JLabel lblTitle = new JLabel("INPUT KRS");
        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 16));
        lblTitle.setBounds(180, 20, 150, 30);
        add(lblTitle);

        JLabel lblNIM = new JLabel("NIM:");
        lblNIM.setBounds(50, 80, 80, 25);
        add(lblNIM);
        txtNIM = new JTextField();
        txtNIM.setBounds(150, 80, 200, 25);
        add(txtNIM);

        JLabel lblKodeMK = new JLabel("Kode MK:");
        lblKodeMK.setBounds(50, 120, 80, 25);
        add(lblKodeMK);
        txtKodeMK = new JTextField();
        txtKodeMK.setBounds(150, 120, 200, 25);
        add(txtKodeMK);

        JLabel lblNamaMK = new JLabel("Nama MK:");
        lblNamaMK.setBounds(50, 160, 80, 25);
        add(lblNamaMK);
        txtNamaMK = new JTextField();
        txtNamaMK.setBounds(150, 160, 200, 25);
        add(txtNamaMK);

        JLabel lblSKS = new JLabel("SKS:");
        lblSKS.setBounds(50, 200, 80, 25);
        add(lblSKS);
        txtSKS = new JTextField();
        txtSKS.setBounds(150, 200, 200, 25);
        add(txtSKS);

        // ========== TOMBOL ==========
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(150, 260, 100, 30);
        add(btnSimpan);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(280, 260, 100, 30);
        add(btnKembali);

        // ========== EVENT ==========
        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nim = txtNIM.getText().trim();
                String kode = txtKodeMK.getText().trim();
                String nama = txtNamaMK.getText().trim();
                String sks = txtSKS.getText().trim();

                if (nim.isEmpty() || kode.isEmpty() || nama.isEmpty() || sks.isEmpty()) {
                    JOptionPane.showMessageDialog(InputKRS.this, "Semua field harus diisi!");
                    return;
                }

                JOptionPane.showMessageDialog(InputKRS.this, "✅ KRS berhasil disimpan!");
                resetForm();
            }
        });

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void resetForm() {
        txtNIM.setText("");
        txtKodeMK.setText("");
        txtNamaMK.setText("");
        txtSKS.setText("");
        txtNIM.requestFocus();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new InputKRS().setVisible(true);
        });
    }
}
