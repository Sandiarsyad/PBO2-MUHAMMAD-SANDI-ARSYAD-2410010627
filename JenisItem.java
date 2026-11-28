package perikanan_2410010627;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class JenisItem extends JFrame {

    private JTextField txtJenis;
    private JTable table;
    private DefaultTableModel model;

    public JenisItem() {

        setTitle("Jenis Item");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadData();
    }

    private void initComponents() {

        // ================= PANEL UTAMA =================

        JPanel panelUtama = new JPanel(
                new BorderLayout(15, 15)
        );

        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        // ================= HEADER =================

        JLabel lblJudul = new JLabel(
                "JENIS ITEM"
        );

        lblJudul.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        26
                )
        );

        JLabel lblSubjudul = new JLabel(
                "Kelola jenis item dalam sistem budidaya ikan"
        );

        lblSubjudul.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        JPanel panelHeader = new JPanel();

        panelHeader.setLayout(
                new BoxLayout(
                        panelHeader,
                        BoxLayout.Y_AXIS
                )
        );

        panelHeader.add(lblJudul);

        panelHeader.add(
                Box.createVerticalStrut(5)
        );

        panelHeader.add(lblSubjudul);

        panelUtama.add(
                panelHeader,
                BorderLayout.NORTH
        );

        // ================= FORM =================

        JPanel panelForm = new JPanel(
                new GridLayout(1, 2, 10, 10)
        );

        panelForm.setBorder(
                BorderFactory.createTitledBorder(
                        "Informasi Jenis Item"
                )
        );

        txtJenis = new JTextField();

        panelForm.add(
                new JLabel("Nama Jenis Item")
        );

        panelForm.add(txtJenis);

        // ================= BUTTON =================

        JButton btnSimpan =
                new JButton("SIMPAN");

        JButton btnEdit =
                new JButton("EDIT");

        JButton btnHapus =
                new JButton("HAPUS");

        JButton btnReset =
                new JButton("RESET");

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

        // ================= PANEL ATAS =================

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
                    "Jenis Item",
                    "Tanggal Dibuat"
                },
                0
        );

        table = new JTable(model);

        table.setRowHeight(28);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Daftar Jenis Item"
                )
        );

        // ================= PANEL TENGAH =================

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

    // ================= LOAD DATA =================

    private void loadData() {

        model.setRowCount(0);

        String sql =
                "SELECT id, jenis, created_at " +
                "FROM jenis_items " +
                "ORDER BY id ASC";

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
                            rs.getString("jenis"),
                            rs.getTimestamp("created_at")
                        }
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= SIMPAN =================

    private void simpanData() {

        String jenis =
                txtJenis.getText().trim();

        if (jenis.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama jenis item belum diisi!"
            );

            txtJenis.requestFocus();

            return;
        }

        String sql =
                "INSERT INTO jenis_items (jenis) " +
                "VALUES (?)";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(1, jenis);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Jenis item berhasil disimpan!"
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

        if (row >= 0) {

            txtJenis.setText(
                    model.getValueAt(
                            row,
                            1
                    ).toString()
            );
        }
    }

    // ================= EDIT =================

    private void editData() {

        int row =
                table.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih jenis item yang ingin diedit!"
            );

            return;
        }

        String jenis =
                txtJenis.getText().trim();

        if (jenis.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama jenis item belum diisi!"
            );

            return;
        }

        long id =
                Long.parseLong(
                        model.getValueAt(
                                row,
                                0
                        ).toString()
                );

        String sql =
                "UPDATE jenis_items SET jenis=? " +
                "WHERE id=?";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(1, jenis);
            ps.setLong(2, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Jenis item berhasil diperbarui!"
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
                    "Pilih jenis item yang ingin dihapus!"
            );

            return;
        }

        int konfirmasi =
                JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin menghapus jenis item ini?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

        if (
                konfirmasi
                != JOptionPane.YES_OPTION
        ) {
            return;
        }

        long id =
                Long.parseLong(
                        model.getValueAt(
                                row,
                                0
                        ).toString()
                );

        String sql =
                "DELETE FROM jenis_items WHERE id=?";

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
                    "Jenis item berhasil dihapus!"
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

        txtJenis.setText("");

        table.clearSelection();

        txtJenis.requestFocus();
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new JenisItem().setVisible(true);

        });
    }
}