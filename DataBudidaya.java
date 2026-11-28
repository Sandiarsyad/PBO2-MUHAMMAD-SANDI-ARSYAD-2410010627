package perikanan_2410010627;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class DataBudidaya extends JFrame {

    private JComboBox<String> cbPetani;
    private JComboBox<String> cbStatus;
    private JTable table;
    private DefaultTableModel model;

    private java.util.List<Long> idPetaniList = new java.util.ArrayList<>();

    public DataBudidaya() {
        setTitle("Data Budidaya Ikan");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadPetani();
        loadData();
    }

    private void initComponents() {

        JPanel panelUtama = new JPanel(new BorderLayout(15, 15));
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // ================= HEADER =================

        JLabel lblJudul = new JLabel("DATA BUDIDAYA IKAN");
        lblJudul.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );

        JLabel lblSubjudul = new JLabel(
                "Kelola data budidaya ikan pada sistem"
        );
        lblSubjudul.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        JPanel panelHeader = new JPanel();
        panelHeader.setLayout(
                new BoxLayout(panelHeader, BoxLayout.Y_AXIS)
        );

        panelHeader.add(lblJudul);
        panelHeader.add(Box.createVerticalStrut(5));
        panelHeader.add(lblSubjudul);

        panelUtama.add(
                panelHeader,
                BorderLayout.NORTH
        );

        // ================= FORM =================

        JPanel panelForm = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        panelForm.setBorder(
                BorderFactory.createTitledBorder(
                        "Informasi Budidaya"
                )
        );

        cbPetani = new JComboBox<>();
        cbStatus = new JComboBox<>(
                new String[]{
                    "Aktif",
                    "Selesai"
                }
        );

        panelForm.add(
                new JLabel("Petani / Pembudidaya")
        );
        panelForm.add(cbPetani);

        panelForm.add(
                new JLabel("Status Budidaya")
        );
        panelForm.add(cbStatus);

        // ================= BUTTON =================

        JButton btnSimpan = new JButton("SIMPAN");
        JButton btnEdit = new JButton("EDIT");
        JButton btnHapus = new JButton("HAPUS");
        JButton btnReset = new JButton("RESET");

        JPanel panelTombol = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT,
                        10,
                        5
                )
        );

        panelTombol.add(btnSimpan);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        JPanel panelAtas = new JPanel(
                new BorderLayout(10, 10)
        );

        panelAtas.add(
                panelForm,
                BorderLayout.CENTER
        );

        panelAtas.add(
                panelTombol,
                BorderLayout.SOUTH
        );

        // ================= TABLE =================

        model = new DefaultTableModel(
                new String[]{
                    "ID",
                    "Petani",
                    "Status",
                    "Tanggal Dibuat"
                }, 0
        );

        table = new JTable(model);
        table.setRowHeight(28);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Daftar Budidaya"
                )
        );

        JPanel panelTengah = new JPanel(
                new BorderLayout(10, 10)
        );

        panelTengah.add(
                panelAtas,
                BorderLayout.NORTH
        );

        panelTengah.add(
                scrollPane,
                BorderLayout.CENTER
        );

        panelUtama.add(
                panelTengah,
                BorderLayout.CENTER
        );

        add(panelUtama);

        // ================= ACTION =================

        btnSimpan.addActionListener(
                e -> simpanData()
        );

        btnEdit.addActionListener(
                e -> editData()
        );

        btnHapus.addActionListener(
                e -> hapusData()
        );

        btnReset.addActionListener(
                e -> resetForm()
        );

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        pilihData();
                    }

                });
    }

    // ================= LOAD PETANI =================

    private void loadPetani() {

        cbPetani.removeAllItems();
        idPetaniList.clear();

        String sql =
                "SELECT id, kode, nama " +
                "FROM petanis ORDER BY nama ASC";

        try (
                Connection conn =
                        Koneksi.getConnection();

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql)
        ) {

            while (rs.next()) {

                idPetaniList.add(
                        rs.getLong("id")
                );

                cbPetani.addItem(
                        rs.getString("kode")
                        + " - "
                        + rs.getString("nama")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data petani:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= LOAD DATA =================

    private void loadData() {

        model.setRowCount(0);

        String sql =
                "SELECT b.id, " +
                "p.nama AS nama_petani, " +
                "b.status, " +
                "b.created_at " +
                "FROM budidayas b " +
                "LEFT JOIN petanis p " +
                "ON b.petani_id = p.id " +
                "ORDER BY b.id ASC";

        try (
                Connection conn =
                        Koneksi.getConnection();

                Statement st =
                        conn.createStatement();

                ResultSet rs =
                        st.executeQuery(sql)
        ) {

            while (rs.next()) {

                model.addRow(
                        new Object[]{
                            rs.getLong("id"),
                            rs.getString("nama_petani"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at")
                        }
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data budidaya:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= SIMPAN =================

    private void simpanData() {

        int index =
                cbPetani.getSelectedIndex();

        if (index < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih petani terlebih dahulu!"
            );

            return;
        }

        long petaniId =
                idPetaniList.get(index);

        String status =
                cbStatus.getSelectedItem()
                        .toString();

        String sql =
                "INSERT INTO budidayas " +
                "(petani_id, status) " +
                "VALUES (?, ?)";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setLong(1, petaniId);
            ps.setString(2, status);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data budidaya berhasil disimpan!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= PILIH DATA =================

    private void pilihData() {

        int row =
                table.getSelectedRow();

        if (row < 0) {
            return;
        }

        String namaPetani =
                model.getValueAt(row, 1)
                        .toString();

        String status =
                model.getValueAt(row, 2)
                        .toString();

        for (int i = 0;
             i < cbPetani.getItemCount();
             i++) {

            String item =
                    cbPetani.getItemAt(i);

            if (item.endsWith(
                    " - " + namaPetani
            )) {

                cbPetani.setSelectedIndex(i);
                break;
            }
        }

        cbStatus.setSelectedItem(status);
    }

    // ================= EDIT =================

    private void editData() {

        int row =
                table.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin diedit!"
            );

            return;
        }

        int index =
                cbPetani.getSelectedIndex();

        if (index < 0) {
            return;
        }

        long id =
                Long.parseLong(
                        model.getValueAt(row, 0)
                                .toString()
                );

        long petaniId =
                idPetaniList.get(index);

        String status =
                cbStatus.getSelectedItem()
                        .toString();

        String sql =
                "UPDATE budidayas SET " +
                "petani_id=?, status=? " +
                "WHERE id=?";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setLong(1, petaniId);
            ps.setString(2, status);
            ps.setLong(3, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data budidaya berhasil diperbarui!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengedit data:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= HAPUS =================

    private void hapusData() {

        int row =
                table.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data yang ingin dihapus!"
            );

            return;
        }

        int konfirmasi =
                JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin menghapus data ini?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        long id =
                Long.parseLong(
                        model.getValueAt(row, 0)
                                .toString()
                );

        String sql =
                "DELETE FROM budidayas WHERE id=?";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data budidaya berhasil dihapus!"
            );

            resetForm();
            loadData();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menghapus data:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= RESET =================

    private void resetForm() {

        if (cbPetani.getItemCount() > 0) {
            cbPetani.setSelectedIndex(0);
        }

        cbStatus.setSelectedIndex(0);

        table.clearSelection();
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new DataBudidaya().setVisible(true);
        });
    }
}