/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author HYPE
 */

import controller.StudentController;
import model.Student;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class InputnilaiMahasiswa extends JFrame {

    private StudentController controller = new StudentController();
    
    private JTextField txtNIM, txtNama, txtMataKuliah, txtKodeSKS, txtNilai;
    private JComboBox<String> cmbSemester, cmbDosen, cmbNilaiHuruf;
    private JButton btnAdd, btnUpdate, btnDelete, btnReset;
    private JTable table;
    private DefaultTableModel tableModel;

    public InputnilaiMahasiswa() {
        initComponents();
        setTitle("Input Nilai Mahasiswa");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        loadDosen();
        loadTableData();
    }

    private void initComponents() {
        setLayout(null);
        setSize(850, 600);

        // ========== PANEL KIRI ==========
        JLabel lblIdentitasMhs = new JLabel("IDENTITAS MAHASISWA");
        lblIdentitasMhs.setFont(new java.awt.Font("Tahoma", 1, 12));
        lblIdentitasMhs.setBounds(30, 20, 200, 25);
        add(lblIdentitasMhs);

        JLabel lblNIM = new JLabel("NIM:");
        lblNIM.setBounds(30, 60, 80, 25);
        add(lblNIM);
        txtNIM = new JTextField();
        txtNIM.setBounds(120, 60, 150, 25);
        add(txtNIM);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(30, 100, 80, 25);
        add(lblNama);
        txtNama = new JTextField();
        txtNama.setBounds(120, 100, 150, 25);
        add(txtNama);

        // ========== PANEL KANAN ==========
        JLabel lblIdentitasMK = new JLabel("IDENTITAS MATAKULIAH");
        lblIdentitasMK.setFont(new java.awt.Font("Tahoma", 1, 12));
        lblIdentitasMK.setBounds(350, 20, 200, 25);
        add(lblIdentitasMK);

        JLabel lblMatakuliah = new JLabel("Matakuliah:");
        lblMatakuliah.setBounds(350, 60, 100, 25);
        add(lblMatakuliah);
        txtMataKuliah = new JTextField();
        txtMataKuliah.setBounds(460, 60, 150, 25);
        add(txtMataKuliah);

        JLabel lblKodeSKS = new JLabel("Kode & SKS:");
        lblKodeSKS.setBounds(350, 100, 100, 25);
        add(lblKodeSKS);
        txtKodeSKS = new JTextField();
        txtKodeSKS.setBounds(460, 100, 150, 25);
        add(txtKodeSKS);

        JLabel lblNilai = new JLabel("Nilai:");
        lblNilai.setBounds(350, 140, 100, 25);
        add(lblNilai);
        txtNilai = new JTextField();
        txtNilai.setBounds(460, 140, 150, 25);
        add(txtNilai);

        JLabel lblSemester = new JLabel("Semester:");
        lblSemester.setBounds(350, 180, 100, 25);
        add(lblSemester);
        cmbSemester = new JComboBox<>(new String[]{"1", "2", "3", "4", "5", "6", "7", "8"});
        cmbSemester.setBounds(460, 180, 150, 25);
        add(cmbSemester);

        JLabel lblDosen = new JLabel("Dosen:");
        lblDosen.setBounds(350, 220, 100, 25);
        add(lblDosen);
        cmbDosen = new JComboBox<>();
        cmbDosen.setBounds(460, 220, 150, 25);
        add(cmbDosen);

        JLabel lblNilaiHuruf = new JLabel("Nilai Huruf:");
        lblNilaiHuruf.setBounds(350, 260, 100, 25);
        add(lblNilaiHuruf);
        cmbNilaiHuruf = new JComboBox<>(new String[]{"A", "B", "C", "D", "E"});
        cmbNilaiHuruf.setBounds(460, 260, 150, 25);
        add(cmbNilaiHuruf);

        // ========== TOMBOL ==========
        btnAdd = new JButton("Add");
        btnAdd.setBounds(460, 310, 80, 30);
        add(btnAdd);
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(550, 310, 90, 30);
        add(btnUpdate);
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(650, 310, 80, 30);
        add(btnDelete);
        btnReset = new JButton("Reset");
        btnReset.setBounds(740, 310, 80, 30);
        add(btnReset);

        // ========== TABEL ==========
        tableModel = new DefaultTableModel(
            new Object[][]{},
            new String[]{"NIM", "Nama", "MataKuliah", "SKS", "Nilai", "Semester", "Dosen", "Nilai Huruf"}
        );
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 360, 780, 180);
        add(scrollPane);

        // ========== EVENT ==========
        btnAdd.addActionListener(e -> simpanData());
        btnUpdate.addActionListener(e -> updateData());
        btnDelete.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtNIM.setText(tableModel.getValueAt(row, 0).toString());
                    txtNama.setText(tableModel.getValueAt(row, 1).toString());
                    txtMataKuliah.setText(tableModel.getValueAt(row, 2).toString());
                    txtKodeSKS.setText(tableModel.getValueAt(row, 3).toString());
                    txtNilai.setText(tableModel.getValueAt(row, 4).toString());
                    cmbSemester.setSelectedItem(tableModel.getValueAt(row, 5).toString());
                    cmbDosen.setSelectedItem(tableModel.getValueAt(row, 6).toString());
                    cmbNilaiHuruf.setSelectedItem(tableModel.getValueAt(row, 7).toString());
                }
            }
        });
    }

    private void loadDosen() {
        cmbDosen.removeAllItems();
        cmbDosen.addItem("Dr. Ketut Agus Seputra");
        cmbDosen.addItem("Dr. Ni Made Yuliastini");
        cmbDosen.addItem("Prof. I Wayan Sukadana");
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        List<Student> students = controller.getAll();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getNim(), s.getNama(), s.getMatakuliah(),
                s.getKodeSKS(), s.getNilai(), s.getSemester(),
                s.getDosen(), s.getNilaiHuruf()
            });
        }
    }

    private void simpanData() {
        try {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();
            String matakuliah = txtMataKuliah.getText().trim();
            String kodeSKS = txtKodeSKS.getText().trim();
            String nilaiStr = txtNilai.getText().trim();
            String semester = cmbSemester.getSelectedItem().toString();
            String dosen = cmbDosen.getSelectedItem().toString();
            String nilaiHuruf = cmbNilaiHuruf.getSelectedItem().toString();

            if (nim.isEmpty() || nama.isEmpty() || matakuliah.isEmpty() || kodeSKS.isEmpty() || nilaiStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
                return;
            }

            double nilai = Double.parseDouble(nilaiStr);
            Student s = new Student(nim, nama, matakuliah, kodeSKS, nilai, semester, dosen, nilaiHuruf);

            if (controller.create(s)) {
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
                resetForm();
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan data!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka!");
        }
    }

    private void updateData() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!");
            return;
        }

        String nimLama = tableModel.getValueAt(row, 0).toString();
        try {
            String nim = txtNIM.getText().trim();
            String nama = txtNama.getText().trim();
            String matakuliah = txtMataKuliah.getText().trim();
            String kodeSKS = txtKodeSKS.getText().trim();
            String nilaiStr = txtNilai.getText().trim();
            String semester = cmbSemester.getSelectedItem().toString();
            String dosen = cmbDosen.getSelectedItem().toString();
            String nilaiHuruf = cmbNilaiHuruf.getSelectedItem().toString();

            if (nim.isEmpty() || nama.isEmpty() || matakuliah.isEmpty() || kodeSKS.isEmpty() || nilaiStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
                return;
            }

            double nilai = Double.parseDouble(nilaiStr);
            Student s = new Student(nim, nama, matakuliah, kodeSKS, nilai, semester, dosen, nilaiHuruf);

            if (controller.update(s, nimLama)) {
                JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
                resetForm();
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka!");
        }
    }

    private void hapusData() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }

        String nim = tableModel.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data dengan NIM " + nim + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.delete(nim)) {
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                resetForm();
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!");
            }
        }
    }

    private void resetForm() {
        txtNIM.setText("");
        txtNama.setText("");
        txtMataKuliah.setText("");
        txtKodeSKS.setText("");
        txtNilai.setText("");
        cmbSemester.setSelectedIndex(0);
        cmbDosen.setSelectedIndex(0);
        cmbNilaiHuruf.setSelectedIndex(0);
        table.clearSelection();
        txtNIM.requestFocus();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new InputnilaiMahasiswa().setVisible(true);
        });
    }
}
