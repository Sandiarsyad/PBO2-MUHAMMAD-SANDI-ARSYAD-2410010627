package perikanan_2410010627;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ItemBudidaya extends JFrame {

    private JComboBox<String> cbBudidaya;
    private JComboBox<String> cbJenisItem;
    private JTextField txtTanggal;
    private JTextField txtTitle;
    private JTextField txtJumlah;
    private JTextField txtHarga;
    private JTextField txtKeterangan;

    private JTable table;
    private DefaultTableModel model;

    private List<Long> idBudidayaList = new ArrayList<>();
    private List<Long> idJenisItemList = new ArrayList<>();

    public ItemBudidaya() {

        setTitle("Item Budidaya");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        loadBudidaya();
        loadJenisItem();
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
                "ITEM BUDIDAYA"
        );

        lblJudul.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        26
                )
        );

        JLabel lblSubjudul = new JLabel(
                "Kelola penggunaan item dalam kegiatan budidaya ikan"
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
                new GridLayout(7, 2, 10, 10)
        );

        panelForm.setBorder(
                BorderFactory.createTitledBorder(
                        "Informasi Item Budidaya"
                )
        );

        cbBudidaya = new JComboBox<>();

        cbJenisItem = new JComboBox<>();

        txtTanggal = new JTextField(
                new SimpleDateFormat("yyyy-MM-dd")
                        .format(new Date())
        );

        txtTitle = new JTextField();

        txtJumlah = new JTextField();

        txtHarga = new JTextField();

        txtKeterangan = new JTextField();

        panelForm.add(
                new JLabel("Budidaya")
        );
        panelForm.add(cbBudidaya);

        panelForm.add(
                new JLabel("Jenis Item")
        );
        panelForm.add(cbJenisItem);

        panelForm.add(
                new JLabel("Tanggal")
        );
        panelForm.add(txtTanggal);

        panelForm.add(
                new JLabel("Nama Item")
        );
        panelForm.add(txtTitle);

        panelForm.add(
                new JLabel("Jumlah")
        );
        panelForm.add(txtJumlah);

        panelForm.add(
                new JLabel("Harga")
        );
        panelForm.add(txtHarga);

        panelForm.add(
                new JLabel("Keterangan")
        );
        panelForm.add(txtKeterangan);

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
                    "Budidaya",
                    "Jenis Item",
                    "Tanggal",
                    "Nama Item",
                    "Jumlah",
                    "Harga",
                    "Keterangan"
                },
                0
        );

        table = new JTable(model);

        table.setRowHeight(28);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        "Daftar Item Budidaya"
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

    // =====================================================
    // LOAD BUDIDAYA
    // =====================================================

    private void loadBudidaya() {

        cbBudidaya.removeAllItems();
        idBudidayaList.clear();

        String sql =
                "SELECT b.id, p.kode, p.nama " +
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

                idBudidayaList.add(
                        rs.getLong("id")
                );

                cbBudidaya.addItem(
                        "Budidaya " +
                        rs.getLong("id") +
                        " - " +
                        rs.getString("kode") +
                        " - " +
                        rs.getString("nama")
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

    // =====================================================
    // LOAD JENIS ITEM
    // =====================================================

    private void loadJenisItem() {

        cbJenisItem.removeAllItems();
        idJenisItemList.clear();

        String sql =
                "SELECT id, jenis " +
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

                idJenisItemList.add(
                        rs.getLong("id")
                );

                cbJenisItem.addItem(
                        rs.getString("jenis")
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil jenis item:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // LOAD DATA
    // =====================================================

    private void loadData() {

        model.setRowCount(0);

        String sql =
                "SELECT ib.id, " +
                "p.nama AS nama_petani, " +
                "ji.jenis, " +
                "ib.tanggal, " +
                "ib.title, " +
                "ib.jumlah, " +
                "ib.harga, " +
                "ib.keterangan " +
                "FROM item_budidayas ib " +
                "LEFT JOIN budidayas b " +
                "ON ib.budidaya_id = b.id " +
                "LEFT JOIN petanis p " +
                "ON b.petani_id = p.id " +
                "LEFT JOIN jenis_items ji " +
                "ON ib.jenis_item_id = ji.id " +
                "ORDER BY ib.id ASC";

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
                            rs.getString("jenis"),
                            rs.getDate("tanggal"),
                            rs.getString("title"),
                            rs.getString("jumlah"),
                            rs.getString("harga"),
                            rs.getString("keterangan")
                        }
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data item:\n"
                    + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // SIMPAN DATA
    // =====================================================

    private void simpanData() {

        int indexBudidaya =
                cbBudidaya.getSelectedIndex();

        int indexJenis =
                cbJenisItem.getSelectedIndex();

        if (indexBudidaya < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih budidaya terlebih dahulu!"
            );

            return;
        }

        if (indexJenis < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih jenis item terlebih dahulu!"
            );

            return;
        }

        if (txtTitle.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Nama item belum diisi!"
            );

            txtTitle.requestFocus();

            return;
        }

        long budidayaId =
                idBudidayaList.get(
                        indexBudidaya
                );

        long jenisItemId =
                idJenisItemList.get(
                        indexJenis
                );

        String sql =
                "INSERT INTO item_budidayas " +
                "(budidaya_id, jenis_item_id, tanggal, " +
                "title, jumlah, harga, keterangan) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setLong(1, budidayaId);

            ps.setLong(2, jenisItemId);

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            txtTanggal.getText().trim()
                    )
            );

            ps.setString(
                    4,
                    txtTitle.getText().trim()
            );

            ps.setString(
                    5,
                    txtJumlah.getText().trim()
            );

            ps.setString(
                    6,
                    txtHarga.getText().trim()
            );

            ps.setString(
                    7,
                    txtKeterangan.getText().trim()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data item berhasil disimpan!"
            );

            resetForm();
            loadData();

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Format tanggal harus:\n" +
                    "yyyy-MM-dd\n\n" +
                    "Contoh: 2026-10-05",
                    "Format Salah",
                    JOptionPane.WARNING_MESSAGE
            );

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

    // =====================================================
    // PILIH DATA
    // =====================================================

    private void pilihData() {

        int row =
                table.getSelectedRow();

        if (row < 0) {
            return;
        }

        String namaPetani =
                model.getValueAt(
                        row,
                        1
                ).toString();

        String jenis =
                model.getValueAt(
                        row,
                        2
                ).toString();

        String tanggal =
                model.getValueAt(
                        row,
                        3
                ).toString();

        String title =
                model.getValueAt(
                        row,
                        4
                ).toString();

        String jumlah =
                model.getValueAt(
                        row,
                        5
                ).toString();

        String harga =
                model.getValueAt(
                        row,
                        6
                ).toString();

        String keterangan =
                model.getValueAt(
                        row,
                        7
                ).toString();

        // Pilih budidaya berdasarkan nama petani
        for (int i = 0;
             i < cbBudidaya.getItemCount();
             i++) {

            String item =
                    cbBudidaya.getItemAt(i);

            if (item.contains(
                    " - " + namaPetani
            )) {

                cbBudidaya.setSelectedIndex(i);
                break;
            }
        }

        // Pilih jenis item
        for (int i = 0;
             i < cbJenisItem.getItemCount();
             i++) {

            if (cbJenisItem
                    .getItemAt(i)
                    .equals(jenis)) {

                cbJenisItem.setSelectedIndex(i);
                break;
            }
        }

        txtTanggal.setText(tanggal);
        txtTitle.setText(title);
        txtJumlah.setText(jumlah);
        txtHarga.setText(harga);
        txtKeterangan.setText(keterangan);
    }

    // =====================================================
    // EDIT DATA
    // =====================================================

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

        int indexBudidaya =
                cbBudidaya.getSelectedIndex();

        int indexJenis =
                cbJenisItem.getSelectedIndex();

        if (indexBudidaya < 0 ||
            indexJenis < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Budidaya dan jenis item harus dipilih!"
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

        long budidayaId =
                idBudidayaList.get(
                        indexBudidaya
                );

        long jenisItemId =
                idJenisItemList.get(
                        indexJenis
                );

        String sql =
                "UPDATE item_budidayas SET " +
                "budidaya_id=?, " +
                "jenis_item_id=?, " +
                "tanggal=?, " +
                "title=?, " +
                "jumlah=?, " +
                "harga=?, " +
                "keterangan=? " +
                "WHERE id=?";

        try (
                Connection conn =
                        Koneksi.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setLong(1, budidayaId);

            ps.setLong(2, jenisItemId);

            ps.setDate(
                    3,
                    java.sql.Date.valueOf(
                            txtTanggal.getText().trim()
                    )
            );

            ps.setString(
                    4,
                    txtTitle.getText().trim()
            );

            ps.setString(
                    5,
                    txtJumlah.getText().trim()
            );

            ps.setString(
                    6,
                    txtHarga.getText().trim()
            );

            ps.setString(
                    7,
                    txtKeterangan.getText().trim()
            );

            ps.setLong(8, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data item berhasil diperbarui!"
            );

            resetForm();
            loadData();

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Format tanggal harus yyyy-MM-dd!",
                    "Format Salah",
                    JOptionPane.WARNING_MESSAGE
            );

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

    // =====================================================
    // HAPUS DATA
    // =====================================================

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
                "DELETE FROM item_budidayas " +
                "WHERE id=?";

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
                    "Data item berhasil dihapus!"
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

    // =====================================================
    // RESET
    // =====================================================

    private void resetForm() {

        if (cbBudidaya.getItemCount() > 0) {
            cbBudidaya.setSelectedIndex(0);
        }

        if (cbJenisItem.getItemCount() > 0) {
            cbJenisItem.setSelectedIndex(0);
        }

        txtTanggal.setText(
                new SimpleDateFormat("yyyy-MM-dd")
                        .format(new Date())
        );

        txtTitle.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");
        txtKeterangan.setText("");

        table.clearSelection();
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ItemBudidaya().setVisible(true);

        });
    }
}