package perikanan_2410010627;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;
import java.sql.*;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Laporan extends JFrame {

    // ============================================================
    // COMPONENT
    // ============================================================

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtSearch;
    private JComboBox<String> cmbStatus;

    private JLabel lblTotalData;
    private JLabel lblTotalHarga;
    private JLabel lblTotalAktif;

    private JLabel lblDataInfo;
    private JLabel lblFooter;

    // ============================================================
    // COLORS
    // ============================================================

    private final Color DARK =
            new Color(15, 23, 42);

    private final Color DARK_2 =
            new Color(30, 41, 59);

    private final Color TEAL =
            new Color(20, 184, 166);

    private final Color TEAL_DARK =
            new Color(13, 148, 136);

    private final Color BACKGROUND =
            new Color(241, 245, 249);

    private final Color WHITE =
            Color.WHITE;

    private final Color TEXT =
            new Color(30, 41, 59);

    private final Color SECONDARY =
            new Color(100, 116, 139);

    private final Color BORDER =
            new Color(226, 232, 240);

    private final Color GREEN =
            new Color(16, 185, 129);

    private final Color RED =
            new Color(239, 68, 68);

    private final Color BLUE =
            new Color(59, 130, 246);

    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public Laporan() {

        setTitle(
                "AQUAFARM - Laporan Budidaya"
        );

        setSize(1400, 800);

        setMinimumSize(
                new Dimension(1100, 650)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        initComponents();

        loadData();
    }

    // ============================================================
    // MAIN UI
    // ============================================================

    private void initComponents() {

        JPanel root =
                new JPanel(
                        new BorderLayout()
                );

        root.setBackground(
                BACKGROUND
        );

        // ========================================================
        // SIDEBAR
        // ========================================================

        JPanel sidebar =
                createSidebar();

        root.add(
                sidebar,
                BorderLayout.WEST
        );

        // ========================================================
        // MAIN AREA
        // ========================================================

        JPanel main =
                new JPanel(
                        new BorderLayout()
                );

        main.setBackground(
                BACKGROUND
        );

        // HEADER
        main.add(
                createHeader(),
                BorderLayout.NORTH
        );

        // CONTENT
        main.add(
                createContent(),
                BorderLayout.CENTER
        );

        // FOOTER
        main.add(
                createFooter(),
                BorderLayout.SOUTH
        );

        root.add(
                main,
                BorderLayout.CENTER
        );

        add(root);
    }

    // ============================================================
    // SIDEBAR
    // ============================================================

    private JPanel createSidebar() {

        JPanel sidebar =
                new JPanel(
                        new BorderLayout()
                );

        sidebar.setPreferredSize(
                new Dimension(245, 0)
        );

        sidebar.setBackground(
                DARK
        );

        // --------------------------------------------------------
        // LOGO
        // --------------------------------------------------------

        JPanel logoPanel =
                new JPanel();

        logoPanel.setBackground(
                DARK
        );

        logoPanel.setLayout(
                new BoxLayout(
                        logoPanel,
                        BoxLayout.Y_AXIS
                )
        );

        logoPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        28,
                        22,
                        25,
                        22
                )
        );

        JLabel logo =
                new JLabel(
                        "🐟  AQUAFARM"
                );

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        logo.setForeground(
                WHITE
        );

        JLabel logoSub =
                new JLabel(
                        "SISTEM INFORMASI BUDIDAYA"
                );

        logoSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        10
                )
        );

        logoSub.setForeground(
                new Color(
                        148,
                        163,
                        184
                )
        );

        logoPanel.add(logo);

        logoPanel.add(
                Box.createVerticalStrut(5)
        );

        logoPanel.add(logoSub);

        sidebar.add(
                logoPanel,
                BorderLayout.NORTH
        );

        // --------------------------------------------------------
        // MENU
        // --------------------------------------------------------

        JPanel menu =
                new JPanel();

        menu.setBackground(
                DARK
        );

        menu.setLayout(
                new BoxLayout(
                        menu,
                        BoxLayout.Y_AXIS
                )
        );

        menu.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        12,
                        10,
                        12
                )
        );

        JLabel menuLabel =
                new JLabel(
                        "  MENU UTAMA"
                );

        menuLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        10
                )
        );

        menuLabel.setForeground(
                new Color(
                        100,
                        116,
                        139
                )
        );

        menuLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        menu.add(menuLabel);

        menu.add(
                Box.createVerticalStrut(10)
        );

        JButton btnDashboard =
                createMenuButton(
                        "⌂   Dashboard",
                        false
                );

        JButton btnPetani =
                createMenuButton(
                        "♙   Pembudidaya",
                        false
                );

        JButton btnBudidaya =
                createMenuButton(
                        "🐟   Budidaya",
                        false
                );

        JButton btnJenis =
                createMenuButton(
                        "▣   Jenis Item",
                        false
                );

        JButton btnItem =
                createMenuButton(
                        "▤   Item Budidaya",
                        false
                );

        JButton btnLaporan =
                createMenuButton(
                        "▥   Laporan",
                        true
                );

        menu.add(btnDashboard);
        menu.add(btnPetani);
        menu.add(btnBudidaya);
        menu.add(btnJenis);
        menu.add(btnItem);
        menu.add(btnLaporan);

        sidebar.add(
                menu,
                BorderLayout.CENTER
        );

        // --------------------------------------------------------
        // BOTTOM
        // --------------------------------------------------------

        JPanel bottom =
                new JPanel();

        bottom.setBackground(
                DARK
        );

        bottom.setLayout(
                new BoxLayout(
                        bottom,
                        BoxLayout.Y_AXIS
                )
        );

        bottom.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        22,
                        25,
                        22
                )
        );

        JLabel line =
                new JLabel(
                        "────────────────────"
                );

        line.setForeground(
                new Color(
                        51,
                        65,
                        85
                )
        );

        JLabel version =
                new JLabel(
                        "AquaFarm v1.0 • Professional"
                );

        version.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        10
                )
        );

        version.setForeground(
                new Color(
                        100,
                        116,
                        139
                )
        );

        bottom.add(line);

        bottom.add(
                Box.createVerticalStrut(8)
        );

        bottom.add(version);

        sidebar.add(
                bottom,
                BorderLayout.SOUTH
        );

        // --------------------------------------------------------
        // EVENTS
        // --------------------------------------------------------

        btnPetani.addActionListener(
                e -> {

                    new DataPetani()
                            .setVisible(true);

                    dispose();
                }
        );

        btnBudidaya.addActionListener(
                e -> {

                    new DataBudidaya()
                            .setVisible(true);

                    dispose();
                }
        );

        btnJenis.addActionListener(
                e -> {

                    new JenisItem()
                            .setVisible(true);

                    dispose();
                }
        );

        btnItem.addActionListener(
                e -> {

                    new ItemBudidaya()
                            .setVisible(true);

                    dispose();
                }
        );

        btnDashboard.addActionListener(
                e -> {

                    JOptionPane.showMessageDialog(
                            this,
                            "Dashboard akan dibuka dari Menu Utama.",
                            "AquaFarm",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
        );

        return sidebar;
    }

    // ============================================================
    // MENU BUTTON
    // ============================================================

    private JButton createMenuButton(
            String text,
            boolean active
    ) {

        JButton button =
                new JButton(text);

        button.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        46
                )
        );

        button.setPreferredSize(
                new Dimension(
                        215,
                        46
                )
        );

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setFont(
                new Font(
                        "Segoe UI",
                        active
                                ? Font.BOLD
                                : Font.PLAIN,
                        13
                )
        );

        button.setForeground(
                active
                        ? WHITE
                        : new Color(
                                148,
                                163,
                                184
                        )
        );

        button.setBackground(
                active
                        ? TEAL_DARK
                        : DARK
        );

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        15,
                        0,
                        10
                )
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        return button;
    }

    // ============================================================
    // HEADER
    // ============================================================

    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                WHITE
        );

        header.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0,
                                0,
                                1,
                                0,
                                BORDER
                        ),
                        BorderFactory.createEmptyBorder(
                                18,
                                28,
                                18,
                                28
                        )
                )
        );

        JPanel left =
                new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "Laporan Budidaya"
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        title.setForeground(
                TEXT
        );

        JLabel breadcrumb =
                new JLabel(
                        "Dashboard  /  Laporan  /  Rekapitulasi"
                );

        breadcrumb.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        breadcrumb.setForeground(
                SECONDARY
        );

        left.add(title);

        left.add(
                Box.createVerticalStrut(4)
        );

        left.add(breadcrumb);

        header.add(
                left,
                BorderLayout.WEST
        );

        JPanel right =
                new JPanel();

        right.setOpaque(false);

        right.setLayout(
                new BoxLayout(
                        right,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel system =
                new JLabel(
                        "●  SISTEM AKTIF"
                );

        system.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        system.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        system.setForeground(
                GREEN
        );

        JLabel today =
                new JLabel(
                        "Laporan data budidaya"
                );

        today.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        today.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        today.setForeground(
                SECONDARY
        );

        right.add(system);

        right.add(
                Box.createVerticalStrut(3)
        );

        right.add(today);

        header.add(
                right,
                BorderLayout.EAST
        );

        return header;
    }

    // ============================================================
    // CONTENT
    // ============================================================

    private JPanel createContent() {

        JPanel content =
                new JPanel(
                        new BorderLayout(
                                0,
                                18
                        )
                );

        content.setBackground(
                BACKGROUND
        );

        content.setBorder(
                BorderFactory.createEmptyBorder(
                        22,
                        25,
                        10,
                        25
                )
        );

        // ========================================================
        // KPI
        // ========================================================

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                18,
                                0
                        )
                );

        cards.setOpaque(false);

        JPanel cardData =
                createKpiCard(
                        "TOTAL DATA",
                        "0",
                        "Jumlah item tercatat",
                        "▤",
                        TEAL
                );

        lblTotalData =
                (JLabel)
                        cardData.getClientProperty(
                                "value"
                        );

        JPanel cardHarga =
                createKpiCard(
                        "TOTAL PENGELUARAN",
                        "Rp 0",
                        "Akumulasi harga item",
                        "Rp",
                        BLUE
                );

        lblTotalHarga =
                (JLabel)
                        cardHarga.getClientProperty(
                                "value"
                        );

        JPanel cardAktif =
                createKpiCard(
                        "BUDIDAYA AKTIF",
                        "0",
                        "Budidaya sedang berjalan",
                        "●",
                        GREEN
                );

        lblTotalAktif =
                (JLabel)
                        cardAktif.getClientProperty(
                                "value"
                        );

        cards.add(cardData);
        cards.add(cardHarga);
        cards.add(cardAktif);

        content.add(
                cards,
                BorderLayout.NORTH
        );

        // ========================================================
        // TABLE PANEL
        // ========================================================

        JPanel tablePanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                15
                        )
                );

        tablePanel.setBackground(
                WHITE
        );

        tablePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        BorderFactory.createEmptyBorder(
                                18,
                                18,
                                18,
                                18
                        )
                )
        );

        // --------------------------------------------------------
        // TABLE TOP
        // --------------------------------------------------------

        JPanel top =
                new JPanel(
                        new BorderLayout()
                );

        top.setOpaque(false);

        JPanel titleBox =
                new JPanel();

        titleBox.setOpaque(false);

        titleBox.setLayout(
                new BoxLayout(
                        titleBox,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel tableTitle =
                new JLabel(
                        "Data Laporan"
                );

        tableTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        tableTitle.setForeground(
                TEXT
        );

        JLabel tableSubtitle =
                new JLabel(
                        "Rekap seluruh penggunaan item budidaya"
                );

        tableSubtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        tableSubtitle.setForeground(
                SECONDARY
        );

        titleBox.add(tableTitle);

        titleBox.add(
                Box.createVerticalStrut(3)
        );

        titleBox.add(tableSubtitle);

        top.add(
                titleBox,
                BorderLayout.WEST
        );

        // --------------------------------------------------------
        // SEARCH
        // --------------------------------------------------------

        JPanel tools =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                8,
                                0
                        )
                );

        tools.setOpaque(false);

        txtSearch =
                new JTextField();

        txtSearch.setPreferredSize(
                new Dimension(
                        210,
                        36
                )
        );

        txtSearch.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        txtSearch.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        BorderFactory.createEmptyBorder(
                                0,
                                10,
                                0,
                                10
                        )
                )
        );

        txtSearch.setToolTipText(
                "Cari pembudidaya, item, keterangan..."
        );

        cmbStatus =
                new JComboBox<>(
                        new String[]{
                            "Semua Status",
                            "Aktif",
                            "Selesai"
                        }
                );

        cmbStatus.setPreferredSize(
                new Dimension(
                        135,
                        36
                )
        );

        cmbStatus.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        JButton btnRefresh =
                createSmallButton(
                        "⟳",
                        TEAL
                );

        JButton btnPrint =
                createSmallButton(
                        "🖨️",
                        DARK_2
                );

        tools.add(txtSearch);

        tools.add(cmbStatus);

        tools.add(btnRefresh);

        tools.add(btnPrint);

        top.add(
                tools,
                BorderLayout.EAST
        );

        tablePanel.add(
                top,
                BorderLayout.NORTH
        );

        // ========================================================
        // TABLE
        // ========================================================

        model =
                new DefaultTableModel(
                        new String[]{
                            "ID",
                            "PEMBUDIDAYA",
                            "STATUS",
                            "JENIS ITEM",
                            "TANGGAL",
                            "NAMA ITEM",
                            "JUMLAH",
                            "HARGA",
                            "KETERANGAN"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        table =
                new JTable(model);

        table.setRowHeight(38);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        table.setForeground(
                TEXT
        );

        table.setBackground(
                WHITE
        );

        table.setGridColor(
                new Color(
                        241,
                        245,
                        249
                )
        );

        table.setShowVerticalLines(
                false
        );

        table.setSelectionBackground(
                new Color(
                        204,
                        251,
                        241
                )
        );

        table.setSelectionForeground(
                TEXT
        );

        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        // --------------------------------------------------------
        // HEADER
        // --------------------------------------------------------

        JTableHeader header =
                table.getTableHeader();

        header.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        header.setForeground(
                WHITE
        );

        header.setBackground(
                DARK
        );

        header.setPreferredSize(
                new Dimension(
                        0,
                        42
                )
        );

        // --------------------------------------------------------
        // COLUMN WIDTH
        // --------------------------------------------------------

        int[] widths = {
            55,
            175,
            100,
            135,
            110,
            165,
            80,
            130,
            280
        };

        for (
                int i = 0;
                i < widths.length;
                i++
        ) {

            table.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(
                            widths[i]
                    );
        }

        // --------------------------------------------------------
        // RENDERER
        // --------------------------------------------------------

        CenterRenderer center =
                new CenterRenderer();

        table.getColumnModel()
                .getColumn(0)
                .setCellRenderer(center);

        table.getColumnModel()
                .getColumn(2)
                .setCellRenderer(
                        new StatusRenderer()
                );

        table.getColumnModel()
                .getColumn(4)
                .setCellRenderer(center);

        table.getColumnModel()
                .getColumn(6)
                .setCellRenderer(center);

        JScrollPane scroll =
                new JScrollPane(table);

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        tablePanel.add(
                scroll,
                BorderLayout.CENTER
        );

        // --------------------------------------------------------
        // INFO BAR
        // --------------------------------------------------------

        JPanel infoBar =
                new JPanel(
                        new BorderLayout()
                );

        infoBar.setOpaque(false);

        lblDataInfo =
                new JLabel(
                        "Menampilkan 0 data"
                );

        lblDataInfo.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        lblDataInfo.setForeground(
                SECONDARY
        );

        infoBar.add(
                lblDataInfo,
                BorderLayout.WEST
        );

        tablePanel.add(
                infoBar,
                BorderLayout.SOUTH
        );

        content.add(
                tablePanel,
                BorderLayout.CENTER
        );

        // ========================================================
        // EVENTS
        // ========================================================

        txtSearch.addKeyListener(
                new KeyAdapter() {

                    @Override
                    public void keyReleased(
                            KeyEvent e
                    ) {

                        filterTable();
                    }
                }
        );

        cmbStatus.addActionListener(
                e -> filterTable()
        );

        btnRefresh.addActionListener(
                e -> loadData()
        );

        btnPrint.addActionListener(
                e -> printTable()
        );

        return content;
    }

    // ============================================================
    // KPI CARD
    // ============================================================

    private JPanel createKpiCard(
            String title,
            String value,
            String description,
            String icon,
            Color accent
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                WHITE
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        BorderFactory.createEmptyBorder(
                                17,
                                20,
                                17,
                                20
                        )
                )
        );

        JPanel iconBox =
                new JPanel(
                        new BorderLayout()
                );

        iconBox.setBackground(
                new Color(
                        accent.getRed(),
                        accent.getGreen(),
                        accent.getBlue(),
                        25
                )
        );

        iconBox.setPreferredSize(
                new Dimension(
                        58,
                        58
                )
        );

        JLabel iconLabel =
                new JLabel(icon);

        iconLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        iconLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        iconLabel.setForeground(
                accent
        );

        iconBox.add(
                iconLabel,
                BorderLayout.CENTER
        );

        JPanel text =
                new JPanel();

        text.setOpaque(false);

        text.setLayout(
                new BoxLayout(
                        text,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        10
                )
        );

        titleLabel.setForeground(
                SECONDARY
        );

        JLabel valueLabel =
                new JLabel(value);

        valueLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        valueLabel.setForeground(
                TEXT
        );

        JLabel descLabel =
                new JLabel(description);

        descLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        10
                )
        );

        descLabel.setForeground(
                SECONDARY
        );

        text.add(titleLabel);

        text.add(
                Box.createVerticalStrut(4)
        );

        text.add(valueLabel);

        text.add(
                Box.createVerticalStrut(3)
        );

        text.add(descLabel);

        card.add(
                iconBox,
                BorderLayout.WEST
        );

        card.add(
                Box.createHorizontalStrut(15),
                BorderLayout.CENTER
        );

        JPanel wrapper =
                new JPanel(
                        new BorderLayout()
                );

        wrapper.setOpaque(false);

        wrapper.add(
                text,
                BorderLayout.CENTER
        );

        card.add(
                wrapper,
                BorderLayout.CENTER
        );

        card.putClientProperty(
                "value",
                valueLabel
        );

        return card;
    }

    // ============================================================
    // SMALL BUTTON
    // ============================================================

    private JButton createSmallButton(
            String text,
            Color color
    ) {

        JButton button =
                new JButton(text);

        button.setPreferredSize(
                new Dimension(
                        42,
                        36
                )
        );

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        button.setForeground(
                WHITE
        );

        button.setBackground(
                color
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        return button;
    }

    // ============================================================
    // FOOTER
    // ============================================================

    private JPanel createFooter() {

        JPanel footer =
                new JPanel(
                        new BorderLayout()
                );

        footer.setBackground(
                BACKGROUND
        );

        footer.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        25,
                        12,
                        25
                )
        );

        lblFooter =
                new JLabel(
                        "AquaFarm • Sistem Informasi Budidaya Ikan"
                );

        lblFooter.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        10
                )
        );

        lblFooter.setForeground(
                SECONDARY
        );

        JButton btnTutup =
                new JButton(
                        "✕  TUTUP"
                );

        btnTutup.setPreferredSize(
                new Dimension(
                        105,
                        36
                )
        );

        btnTutup.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        btnTutup.setForeground(
                WHITE
        );

        btnTutup.setBackground(
                RED
        );

        btnTutup.setFocusPainted(
                false
        );

        btnTutup.setBorderPainted(
                false
        );

        btnTutup.addActionListener(
                e -> dispose()
        );

        footer.add(
                lblFooter,
                BorderLayout.WEST
        );

        footer.add(
                btnTutup,
                BorderLayout.EAST
        );

        return footer;
    }

    // ============================================================
    // LOAD DATA
    // ============================================================

    private void loadData() {

        model.setRowCount(0);

        long totalData = 0;

        double totalHarga = 0;

        long totalAktif = 0;

        String sql =
                "SELECT ib.id, " +
                "p.nama AS nama_petani, " +
                "b.status, " +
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

                totalData++;

                double harga = 0;

                try {

                    String hargaText =
                            rs.getString(
                                    "harga"
                            );

                    if (
                            hargaText != null
                            &&
                            !hargaText
                                    .trim()
                                    .isEmpty()
                    ) {

                        harga =
                                Double.parseDouble(
                                        hargaText
                                );
                    }

                } catch (
                        NumberFormatException e
                ) {

                    harga = 0;
                }

                totalHarga += harga;

                model.addRow(
                        new Object[]{
                            rs.getLong("id"),

                            rs.getString(
                                    "nama_petani"
                            ),

                            rs.getString(
                                    "status"
                            ),

                            rs.getString(
                                    "jenis"
                            ),

                            rs.getDate(
                                    "tanggal"
                            ),

                            rs.getString(
                                    "title"
                            ),

                            rs.getString(
                                    "jumlah"
                            ),

                            formatRupiah(
                                    harga
                            ),

                            rs.getString(
                                    "keterangan"
                            )
                        }
                );
            }

            // ----------------------------------------------------
            // TOTAL BUDIDAYA AKTIF
            // ----------------------------------------------------

            String sqlAktif =
                    "SELECT COUNT(*) AS total " +
                    "FROM budidayas " +
                    "WHERE status = 'Aktif'";

            try (
                    Statement st2 =
                            conn.createStatement();

                    ResultSet rs2 =
                            st2.executeQuery(
                                    sqlAktif
                            )
            ) {

                if (rs2.next()) {

                    totalAktif =
                            rs2.getLong(
                                    "total"
                            );
                }
            }

            // ----------------------------------------------------
            // UPDATE KPI
            // ----------------------------------------------------

            lblTotalData.setText(
                    String.valueOf(
                            totalData
                    )
            );

            lblTotalHarga.setText(
                    formatRupiah(
                            totalHarga
                    )
            );

            lblTotalAktif.setText(
                    String.valueOf(
                            totalAktif
                    )
            );

            lblDataInfo.setText(
                    "Menampilkan "
                    + totalData
                    + " data"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mengambil data laporan:\n\n"
                    + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ============================================================
    // FILTER
    // ============================================================

    private void filterTable() {

        String keyword =
                txtSearch
                        .getText()
                        .trim()
                        .toLowerCase();

        String status =
                String.valueOf(
                        cmbStatus
                                .getSelectedItem()
                );

        TableRowSorter<
                DefaultTableModel
                > sorter =
                new TableRowSorter<>(
                        model
                );

        table.setRowSorter(
                sorter
        );

        RowFilter<
                DefaultTableModel,
                Object
                > filter =
                new RowFilter<
                        DefaultTableModel,
                        Object
                        >() {

                    @Override
                    public boolean include(
                            Entry<
                                    ? extends DefaultTableModel,
                                    ? extends Object
                                    > entry
                    ) {

                        StringBuilder row =
                                new StringBuilder();

                        for (
                                int i = 0;
                                i < entry
                                        .getValueCount();
                                i++
                        ) {

                            row.append(
                                    entry.getStringValue(
                                            i
                                    )
                            );

                            row.append(" ");
                        }

                        String data =
                                row.toString()
                                        .toLowerCase();

                        String rowStatus =
                                entry.getStringValue(
                                        2
                                );

                        boolean matchSearch =
                                data.contains(
                                        keyword
                                );

                        boolean matchStatus =
                                status.equals(
                                        "Semua Status"
                                )
                                ||
                                rowStatus.equalsIgnoreCase(
                                        status
                                );

                        return
                                matchSearch
                                &&
                                matchStatus;
                    }
                };

        sorter.setRowFilter(
                filter
        );

        int visible =
                table.getRowCount();

        lblDataInfo.setText(
                "Menampilkan "
                + visible
                + " data"
        );
    }

    // ============================================================
    // FORMAT RUPIAH
    // ============================================================

    private String formatRupiah(
            double value
    ) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        new Locale(
                                "id",
                                "ID"
                        )
                );

        format.setMaximumFractionDigits(
                0
        );

        format.setMinimumFractionDigits(
                0
        );

        return format.format(
                value
        );
    }

    // ============================================================
    // PRINT
    // ============================================================

    private void printTable() {

        try {

            boolean complete =
                    table.print(
                            JTable.PrintMode.FIT_WIDTH,
                            new MessageFormat(
                                    "LAPORAN BUDIDAYA IKAN"
                            ),
                            new MessageFormat(
                                    "AquaFarm"
                            )
                    );

            if (complete) {

                JOptionPane.showMessageDialog(
                        this,
                        "Laporan berhasil dikirim ke printer.",
                        "Cetak Laporan",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (PrinterException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal mencetak laporan:\n"
                    + e.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ============================================================
    // CENTER RENDERER
    // ============================================================

    private class CenterRenderer
            extends DefaultTableCellRenderer {

        public CenterRenderer() {

            setHorizontalAlignment(
                    SwingConstants.CENTER
            );
        }
    }

    // ============================================================
    // STATUS RENDERER
    // ============================================================

    private class StatusRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component
        getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean selected,
                boolean focus,
                int row,
                int column
        ) {

            JLabel label =
                    (JLabel)
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            selected,
                            focus,
                            row,
                            column
                    );

            label.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            label.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            11
                    )
            );

            if (!selected) {

                String status =
                        String.valueOf(
                                value
                        );

                if (
                        status.equalsIgnoreCase(
                                "Aktif"
                        )
                ) {

                    label.setForeground(
                            GREEN
                    );

                } else {

                    label.setForeground(
                            RED
                    );
                }
            }

            return label;
        }
    }

    // ============================================================
    // MAIN
    // ============================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> {

                    new Laporan()
                            .setVisible(true);

                }
        );
    }
}