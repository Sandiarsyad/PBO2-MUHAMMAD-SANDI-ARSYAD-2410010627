package perikanan_2410010627;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class DataPetani extends JFrame {

    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtAlamat;
    private JTextField txtTelepon;
    private JTable table;
    private DefaultTableModel model;

    public DataPetani() {
        setTitle("Data Petani");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {

        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== JUDUL =====
        JLabel lblJudul = new JLabel("DATA PETANI");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel lblSubjudul = new JLabel(
                "Kelola data petani pada sistem budidaya"
        );
        lblSubjudul.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel panelHeader = new JPanel();
        panelHeader.setLayout(new BoxLayout(panelHeader, BoxLayout.Y_AXIS));
        panelHeader.add(lblJudul);
        panelHeader.add(Box.createVerticalStrut(5));
        panelHeader.add(lblSubjudul);

        panelUtama.add(panelHeader, BorderLayout.NORTH);

        // ===== FORM =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));
        panelForm.setBorder(
                BorderFactory.createTitledBorder("Informasi Petani")
        );

        txtKode = new JTextField();
        txtNama = new JTextField();
        txtAlamat = new JTextField();
        txtTelepon = new JTextField();

        panelForm.add(new JLabel("Kode Petani"));
        panelForm.add(txtKode);

        panelForm.add(new JLabel("Nama Petani"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Alamat"));
        panelForm.add(txtAlamat);

        panelForm.add(new JLabel("No. Telepon"));
        panelForm.add(txtTelepon);

        // ===== TOMBOL =====
        JButton btnSimpan = new JButton("SIMPAN");
        JButton btnEdit = new JButton("EDIT");
        JButton btnHapus = new JButton("HAPUS");
        JButton btnReset = new JButton("RESET");

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        panelTombol.add(btnSimpan);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // ===== TABEL =====
        model = new DefaultTableModel(
                new String[]{
                    "ID", "Kode", "Nama", "Alamat", "No. Telepon"
                }, 0
        );

        table = new JTable(model);
        table.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Daftar Petani")
        );

        JPanel panelTengah = new JPanel(new BorderLayout(10, 10));
        panelTengah.add(panelAtas, BorderLayout.NORTH);
        panelTengah.add(scrollPane, BorderLayout.CENTER);

        panelUtama.add(panelTengah, BorderLayout.CENTER);

        add(panelUtama);

        // ===== EVENT =====
        btnSimpan.addActionListener(e -> simpanData());
        btnEdit.addActionListener(e -> editData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                pilihData();
            }
        });
    }

    // ==============================
    // TAMPIL DATA
    // ==============================
    private void loadData() {

        model.setRowCount(0);

        String sql = "SELECT id, kode, nama, alamat, no_tlp "
                   + "FROM petanis ORDER BY id ASC";

        try (Connection conn = Koneksi.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getLong("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_tlp")
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==============================
    // SIMPAN
    // ==============================
    private void simpanData() {

        String sql = "INSERT INTO petanis "
                   + "(kode, nama, alamat, no_tlp) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtKode.getText());
            ps.setString(2, txtNama.getText());
            ps.setString(3, txtAlamat.getText());
            ps.setString(4, txtTelepon.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data petani berhasil disimpan!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==============================
    // PILIH DATA
    // ==============================
    private void pilihData() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            txtKode.setText(
                    model.getValueAt(row, 1).toString()
            );

            txtNama.setText(
                    model.getValueAt(row, 2).toString()
            );

            txtAlamat.setText(
                    model.getValueAt(row, 3).toString()
            );

            txtTelepon.setText(
                    model.getValueAt(row, 4).toString()
            );
        }
    }

    // ==============================
    // EDIT
    // ==============================
    private void editData() {

        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin diedit!"
            );
            return;
        }

        long id = Long.parseLong(
                model.getValueAt(row, 0).toString()
        );

        String sql = "UPDATE petanis SET "
                   + "kode=?, nama=?, alamat=?, no_tlp=? "
                   + "WHERE id=?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, txtKode.getText());
            ps.setString(2, txtNama.getText());
            ps.setString(3, txtAlamat.getText());
            ps.setString(4, txtTelepon.getText());
            ps.setLong(5, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data petani berhasil diperbarui!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengedit data:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==============================
    // HAPUS
    // ==============================
    private void hapusData() {

        int row = table.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin dihapus!"
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        long id = Long.parseLong(
                model.getValueAt(row, 0).toString()
        );

        String sql = "DELETE FROM petanis WHERE id=?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data petani berhasil dihapus!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghapus data:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==============================
    // RESET
    // ==============================
    private void resetForm() {

        txtKode.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");

        table.clearSelection();
    }

    // ==============================
    // MAIN
    // ==============================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new DataPetani().setVisible(true);
        });
    }
}