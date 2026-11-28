package perikanan_2410010627;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * AQUAFARM
 * Sistem Informasi Budidaya Ikan
 *
 * ULTRA PROMAX DASHBOARD
 */
public class MenuUtama extends JFrame {

    // =========================================================
    // WARNA UTAMA
    // =========================================================

    private final Color BG = new Color(245, 247, 251);
    private final Color WHITE = Color.WHITE;

    private final Color NAVY = new Color(15, 23, 42);
    private final Color NAVY2 = new Color(30, 41, 59);

    private final Color PURPLE = new Color(99, 102, 241);
    private final Color PURPLE_DARK = new Color(79, 70, 229);

    private final Color BLUE = new Color(59, 130, 246);
    private final Color GREEN = new Color(16, 185, 129);
    private final Color ORANGE = new Color(245, 158, 11);
    private final Color RED = new Color(239, 68, 68);

    private final Color TEXT = new Color(15, 23, 42);
    private final Color TEXT2 = new Color(71, 85, 105);
    private final Color MUTED = new Color(148, 163, 184);

    // =========================================================
    // LABEL STATISTIK
    // =========================================================

    private JLabel lblPetani;
    private JLabel lblBudidaya;
    private JLabel lblJenis;
    private JLabel lblItem;

    private JLabel lblDatabase;
    private JLabel lblDate;

    private RoundedButton activeButton;

    private DashboardChart chart;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public MenuUtama() {

        setTitle("AQUAFARM | Sistem Informasi Budidaya Ikan");

        setSize(1280, 800);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);

        buildUI();

        refreshDashboard();
    }

    // =========================================================
    // BUILD UI
    // =========================================================

    private void buildUI() {

        JPanel root = new JPanel(null);
        root.setBackground(BG);

        setContentPane(root);

        // =====================================================
        // SIDEBAR
        // =====================================================

        JPanel sidebar = new JPanel(null);

        sidebar.setBackground(NAVY);

        sidebar.setBounds(
                0,
                0,
                250,
                800
        );

        root.add(sidebar);

        // -----------------------------------------------------
        // LOGO
        // -----------------------------------------------------

        JLabel logoIcon =
                new JLabel("A");

        logoIcon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        logoIcon.setForeground(Color.WHITE);

        logoIcon.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        logoIcon.setBackground(PURPLE);

        logoIcon.setOpaque(true);

        logoIcon.setBounds(
                25,
                25,
                42,
                42
        );

        sidebar.add(logoIcon);

        JLabel logo =
                new JLabel("AQUAFARM");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        logo.setBounds(
                78,
                23,
                150,
                25
        );

        sidebar.add(logo);

        JLabel logoSub =
                new JLabel(
                        "FISH FARM MANAGEMENT"
                );

        logoSub.setForeground(
                new Color(100, 116, 139)
        );

        logoSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        8
                )
        );

        logoSub.setBounds(
                80,
                48,
                150,
                18
        );

        sidebar.add(logoSub);

        // -----------------------------------------------------
        // GARIS
        // -----------------------------------------------------

        JPanel separator =
                new JPanel();

        separator.setBackground(
                new Color(51, 65, 85)
        );

        separator.setBounds(
                25,
                88,
                200,
                1
        );

        sidebar.add(separator);

        // -----------------------------------------------------
        // MENU LABEL
        // -----------------------------------------------------

        JLabel menuLabel =
                new JLabel("MAIN MENU");

        menuLabel.setForeground(
                new Color(100, 116, 139)
        );

        menuLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        9
                )
        );

        menuLabel.setBounds(
                27,
                108,
                180,
                20
        );

        sidebar.add(menuLabel);

        // -----------------------------------------------------
        // MENU BUTTON
        // -----------------------------------------------------

        int menuY = 135;

        RoundedButton dashboard =
                createMenuButton(
                        "⌂",
                        "Dashboard"
                );

        dashboard.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(dashboard);

        activeButton = dashboard;

        dashboard.setActive(true);

        dashboard.addActionListener(
                e -> {

                    setActive(dashboard);

                    refreshDashboard();
                }
        );

        menuY += 53;

        RoundedButton petani =
                createMenuButton(
                        "P",
                        "Data Petani"
                );

        petani.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(petani);

        petani.addActionListener(
                e -> {

                    setActive(petani);

                    bukaPetani();
                }
        );

        menuY += 53;

        RoundedButton budidaya =
                createMenuButton(
                        "B",
                        "Budidaya"
                );

        budidaya.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(budidaya);

        budidaya.addActionListener(
                e -> {

                    setActive(budidaya);

                    bukaBudidaya();
                }
        );

        menuY += 53;

        RoundedButton jenis =
                createMenuButton(
                        "J",
                        "Jenis Item"
                );

        jenis.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(jenis);

        jenis.addActionListener(
                e -> {

                    setActive(jenis);

                    bukaJenisItem();
                }
        );

        menuY += 53;

        RoundedButton item =
                createMenuButton(
                        "I",
                        "Item Budidaya"
                );

        item.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(item);

        item.addActionListener(
                e -> {

                    setActive(item);

                    bukaItemBudidaya();
                }
        );

        menuY += 53;

        RoundedButton laporan =
                createMenuButton(
                        "L",
                        "Laporan"
                );

        laporan.setBounds(
                18,
                menuY,
                214,
                45
        );

        sidebar.add(laporan);

        laporan.addActionListener(
                e -> {

                    setActive(laporan);

                    bukaLaporan();
                }
        );

        // =====================================================
        // SIDEBAR BOTTOM
        // =====================================================

        JLabel system =
                new JLabel("SYSTEM");

        system.setForeground(
                new Color(100, 116, 139)
        );

        system.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        9
                )
        );

        system.setBounds(
                27,
                540,
                150,
                20
        );

        sidebar.add(system);

        // -----------------------------------------------------
        // DATABASE STATUS
        // -----------------------------------------------------

        RoundedPanel dbCard =
                new RoundedPanel(
                        NAVY2,
                        15
                );

        dbCard.setBounds(
                18,
                565,
                214,
                65
        );

        dbCard.setLayout(null);

        sidebar.add(dbCard);

        JLabel dbDot =
                new JLabel("●");

        dbDot.setForeground(GREEN);

        dbDot.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        dbDot.setBounds(
                15,
                11,
                20,
                20
        );

        dbCard.add(dbDot);

        lblDatabase =
                new JLabel("Database Connected");

        lblDatabase.setForeground(Color.WHITE);

        lblDatabase.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        10
                )
        );

        lblDatabase.setBounds(
                36,
                8,
                165,
                20
        );

        dbCard.add(lblDatabase);

        JLabel dbName =
                new JLabel(
                        "MySQL • localhost"
                );

        dbName.setForeground(
                new Color(148, 163, 184)
        );

        dbName.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        dbName.setBounds(
                36,
                29,
                165,
                18
        );

        dbCard.add(dbName);

        // -----------------------------------------------------
        // LOGOUT
        // -----------------------------------------------------

        RoundedButton logout =
                createMenuButton(
                        "X",
                        "Keluar Aplikasi"
                );

        logout.setBounds(
                18,
                690,
                214,
                43
        );

        sidebar.add(logout);

        logout.addActionListener(
                e -> keluar()
        );

        // =====================================================
        // MAIN AREA
        // =====================================================

        JPanel main =
                new JPanel(null);

        main.setBackground(BG);

        main.setBounds(
                250,
                0,
                1030,
                800
        );

        root.add(main);

        // =====================================================
        // TOP HEADER
        // =====================================================

        JLabel pageTitle =
                new JLabel("Dashboard");

        pageTitle.setForeground(TEXT);

        pageTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        27
                )
        );

        pageTitle.setBounds(
                32,
                25,
                300,
                35
        );

        main.add(pageTitle);

        JLabel pageSub =
                new JLabel(
                        "Overview sistem budidaya ikan"
                );

        pageSub.setForeground(TEXT2);

        pageSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        pageSub.setBounds(
                34,
                57,
                300,
                20
        );

        main.add(pageSub);

        // -----------------------------------------------------
        // SEARCH
        // -----------------------------------------------------

        RoundedPanel search =
                new RoundedPanel(
                        Color.WHITE,
                        13
                );

        search.setBounds(
                545,
                23,
                190,
                43
        );

        search.setLayout(null);

        main.add(search);

        JLabel searchIcon =
                new JLabel("⌕");

        searchIcon.setForeground(MUTED);

        searchIcon.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        searchIcon.setBounds(
                14,
                8,
                25,
                25
        );

        search.add(searchIcon);

        JLabel searchText =
                new JLabel("Search...");

        searchText.setForeground(MUTED);

        searchText.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        searchText.setBounds(
                43,
                10,
                120,
                22
        );

        search.add(searchText);

        // -----------------------------------------------------
        // DATE
        // -----------------------------------------------------

        lblDate =
                new JLabel();

        lblDate.setForeground(TEXT2);

        lblDate.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        10
                )
        );

        lblDate.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        lblDate.setBounds(
                745,
                20,
                250,
                20
        );

        main.add(lblDate);

        updateDate();

        // -----------------------------------------------------
        // PROFILE
        // -----------------------------------------------------

        RoundedPanel profile =
                new RoundedPanel(
                        Color.WHITE,
                        15
                );

        profile.setBounds(
                755,
                45,
                240,
                45
        );

        profile.setLayout(null);

        main.add(profile);

        JLabel avatar =
                new JLabel("SA");

        avatar.setForeground(Color.WHITE);

        avatar.setBackground(PURPLE);

        avatar.setOpaque(true);

        avatar.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        avatar.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        11
                )
        );

        avatar.setBounds(
                10,
                7,
                32,
                32
        );

        profile.add(avatar);

        JLabel admin =
                new JLabel("Sandi Arsyad");

        admin.setForeground(TEXT);

        admin.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        10
                )
        );

        admin.setBounds(
                52,
                7,
                130,
                18
        );

        profile.add(admin);

        JLabel role =
                new JLabel("Administrator");

        role.setForeground(MUTED);

        role.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        role.setBounds(
                52,
                23,
                130,
                15
        );

        profile.add(role);

        // =====================================================
        // HERO
        // =====================================================

        GradientPanel hero =
                new GradientPanel(
                        PURPLE_DARK,
                        new Color(124, 58, 237),
                        25
                );

        hero.setBounds(
                30,
                105,
                965,
                125
        );

        hero.setLayout(null);

        main.add(hero);

        JLabel heroTitle =
                new JLabel(
                        "Selamat Datang di AQUAFARM"
                );

        heroTitle.setForeground(Color.WHITE);

        heroTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        23
                )
        );

        heroTitle.setBounds(
                25,
                20,
                550,
                30
        );

        hero.add(heroTitle);

        JLabel heroSub =
                new JLabel(
                        "Pantau dan kelola seluruh aktivitas budidaya ikan dengan lebih mudah."
                );

        heroSub.setForeground(
                new Color(224, 231, 255)
        );

        heroSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        11
                )
        );

        heroSub.setBounds(
                27,
                55,
                600,
                25
        );

        hero.add(heroSub);

        RoundedButton heroButton =
                new RoundedButton(
                        "Lihat Laporan  →",
                        Color.WHITE,
                        PURPLE_DARK
                );

        heroButton.setBounds(
                27,
                82,
                145,
                32
        );

        heroButton.addActionListener(
                e -> bukaLaporan()
        );

        hero.add(heroButton);

        // Dekorasi
        JLabel fish =
                new JLabel("FISH");

        fish.setForeground(
                new Color(
                        255,
                        255,
                        255,
                        35
                )
        );

        fish.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        55
                )
        );

        fish.setBounds(
                775,
                30,
                170,
                70
        );

        hero.add(fish);

        // =====================================================
        // SECTION TITLE
        // =====================================================

        JLabel overview =
                new JLabel(
                        "System Overview"
                );

        overview.setForeground(TEXT);

        overview.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        overview.setBounds(
                30,
                250,
                300,
                25
        );

        main.add(overview);

        // =====================================================
        // KPI CARDS
        // =====================================================

        createKPI(
                main,
                30,
                285,
                225,
                105,
                "DATA PETANI",
                "P",
                GREEN,
                "petani"
        );

        createKPI(
                main,
                265,
                285,
                225,
                105,
                "BUDIDAYA AKTIF",
                "B",
                BLUE,
                "budidaya"
        );

        createKPI(
                main,
                500,
                285,
                225,
                105,
                "JENIS ITEM",
                "J",
                ORANGE,
                "jenis"
        );

        createKPI(
                main,
                735,
                285,
                260,
                105,
                "ITEM BUDIDAYA",
                "I",
                PURPLE,
                "item"
        );

        // =====================================================
        // CHART PANEL
        // =====================================================

        RoundedPanel chartPanel =
                new RoundedPanel(
                        WHITE,
                        20
                );

        chartPanel.setBounds(
                30,
                410,
                580,
                300
        );

        chartPanel.setLayout(null);

        main.add(chartPanel);

        JLabel chartTitle =
                new JLabel(
                        "Statistik Sistem"
                );

        chartTitle.setForeground(TEXT);

        chartTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        chartTitle.setBounds(
                22,
                18,
                250,
                25
        );

        chartPanel.add(chartTitle);

        JLabel chartSub =
                new JLabel(
                        "Jumlah data pada setiap modul"
                );

        chartSub.setForeground(MUTED);

        chartSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        chartSub.setBounds(
                22,
                42,
                300,
                18
        );

        chartPanel.add(chartSub);

        chart =
                new DashboardChart();

        chart.setBounds(
                15,
                65,
                550,
                215
        );

        chartPanel.add(chart);

        // =====================================================
        // RIGHT PANEL
        // =====================================================

        RoundedPanel rightPanel =
                new RoundedPanel(
                        WHITE,
                        20
                );

        rightPanel.setBounds(
                630,
                410,
                365,
                300
        );

        rightPanel.setLayout(null);

        main.add(rightPanel);

        JLabel quickTitle =
                new JLabel(
                        "Akses Cepat"
                );

        quickTitle.setForeground(TEXT);

        quickTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        quickTitle.setBounds(
                20,
                18,
                250,
                25
        );

        rightPanel.add(quickTitle);

        JLabel quickSub =
                new JLabel(
                        "Buka modul aplikasi"
                );

        quickSub.setForeground(MUTED);

        quickSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        quickSub.setBounds(
                20,
                42,
                250,
                18
        );

        rightPanel.add(quickSub);

        // =====================================================
        // QUICK ACTIONS
        // =====================================================

        addQuickAction(
                rightPanel,
                20,
                72,
                "P",
                "Data Petani",
                GREEN,
                e -> bukaPetani()
        );

        addQuickAction(
                rightPanel,
                190,
                72,
                "B",
                "Budidaya",
                BLUE,
                e -> bukaBudidaya()
        );

        addQuickAction(
                rightPanel,
                20,
                132,
                "J",
                "Jenis Item",
                ORANGE,
                e -> bukaJenisItem()
        );

        addQuickAction(
                rightPanel,
                190,
                132,
                "I",
                "Item Budidaya",
                PURPLE,
                e -> bukaItemBudidaya()
        );

        // LAPORAN LEBAR

        RoundedButton report =
                new RoundedButton(
                        "L    Laporan & Analisis       →",
                        new Color(
                                248,
                                250,
                                252
                        ),
                        RED
                );

        report.setBounds(
                20,
                205,
                325,
                45
        );

        report.addActionListener(
                e -> bukaLaporan()
        );

        rightPanel.add(report);

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footer =
                new JLabel(
                        "AQUAFARM • Sistem Informasi Budidaya Ikan"
                );

        footer.setForeground(MUTED);

        footer.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        footer.setBounds(
                30,
                730,
                400,
                20
        );

        main.add(footer);

        JLabel version =
                new JLabel(
                        "v1.0 • System Ready"
                );

        version.setForeground(MUTED);

        version.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        9
                )
        );

        version.setHorizontalAlignment(
                SwingConstants.RIGHT
        );

        version.setBounds(
                750,
                730,
                245,
                20
        );

        main.add(version);
    }

    // =========================================================
    // KPI CARD
    // =========================================================

    private void createKPI(
            JPanel parent,
            int x,
            int y,
            int width,
            int height,
            String title,
            String icon,
            Color accent,
            String type
    ) {

        RoundedPanel card =
                new RoundedPanel(
                        WHITE,
                        18
                );

        card.setBounds(
                x,
                y,
                width,
                height
        );

        card.setLayout(null);

        parent.add(card);

        // ICON BOX

        RoundedPanel iconBox =
                new RoundedPanel(
                        new Color(
                                accent.getRed(),
                                accent.getGreen(),
                                accent.getBlue(),
                                25
                        ),
                        13
                );

        iconBox.setBounds(
                15,
                18,
                50,
                50
        );

        iconBox.setLayout(null);

        card.add(iconBox);

        JLabel iconLabel =
                new JLabel(icon);

        iconLabel.setForeground(accent);

        iconLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        iconLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        iconLabel.setBounds(
                0,
                0,
                50,
                50
        );

        iconBox.add(iconLabel);

        // TITLE

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(MUTED);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        8
                )
        );

        titleLabel.setBounds(
                80,
                18,
                width - 95,
                18
        );

        card.add(titleLabel);

        // VALUE

        JLabel value =
                new JLabel("0");

        value.setForeground(TEXT);

        value.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        25
                )
        );

        value.setBounds(
                80,
                34,
                width - 95,
                35
        );

        card.add(value);

        if (type.equals("petani")) {
            lblPetani = value;
        }

        if (type.equals("budidaya")) {
            lblBudidaya = value;
        }

        if (type.equals("jenis")) {
            lblJenis = value;
        }

        if (type.equals("item")) {
            lblItem = value;
        }
    }

    // =========================================================
    // QUICK ACTION
    // =========================================================

    private void addQuickAction(
            JPanel parent,
            int x,
            int y,
            String icon,
            String title,
            Color color,
            ActionListener action
    ) {

        RoundedButton button =
                new RoundedButton(
                        icon + "   " + title,
                        new Color(
                                248,
                                250,
                                252
                        ),
                        color
                );

        button.setBounds(
                x,
                y,
                155,
                45
        );

        button.addActionListener(action);

        parent.add(button);
    }

    // =========================================================
    // MENU BUTTON
    // =========================================================

    private RoundedButton createMenuButton(
            String icon,
            String text
    ) {

        return new RoundedButton(
                icon + "     " + text,
                NAVY,
                new Color(
                        203,
                        213,
                        225
                )
        );
    }

    // =========================================================
    // ACTIVE MENU
    // =========================================================

    private void setActive(
            RoundedButton button
    ) {

        if (activeButton != null) {

            activeButton.setActive(false);
        }

        activeButton = button;

        activeButton.setActive(true);
    }

    // =========================================================
    // REFRESH DATABASE
    // =========================================================

    private void refreshDashboard() {

        updateDate();

        Connection conn = null;

        try {

            conn = Koneksi.getConnection();

            if (conn == null) {

                lblDatabase.setText(
                        "Database Error"
                );

                return;
            }

            lblDatabase.setText(
                    "Database Connected"
            );

            int petani =
                    count(conn, "petanis");

            int budidaya =
                    count(conn, "budidayas");

            int jenis =
                    count(conn, "jenis_items");

            int item =
                    count(conn, "item_budidayas");

            lblPetani.setText(
                    String.valueOf(petani)
            );

            lblBudidaya.setText(
                    String.valueOf(budidaya)
            );

            lblJenis.setText(
                    String.valueOf(jenis)
            );

            lblItem.setText(
                    String.valueOf(item)
            );

            if (chart != null) {

                chart.setData(
                        petani,
                        budidaya,
                        jenis,
                        item
                );
            }

        } catch (SQLException e) {

            lblDatabase.setText(
                    "Database Error"
            );

            System.out.println(
                    "Dashboard Error: "
                    + e.getMessage()
            );

        } finally {

            if (conn != null) {

                try {
                    conn.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    // =========================================================
    // COUNT TABLE
    // =========================================================

    private int count(
            Connection conn,
            String table
    ) throws SQLException {

        String sql;

        switch (table) {

            case "petanis":
                sql =
                        "SELECT COUNT(*) FROM petanis";
                break;

            case "budidayas":
                sql =
                        "SELECT COUNT(*) FROM budidayas";
                break;

            case "jenis_items":
                sql =
                        "SELECT COUNT(*) FROM jenis_items";
                break;

            case "item_budidayas":
                sql =
                        "SELECT COUNT(*) FROM item_budidayas";
                break;

            default:
                return 0;
        }

        try (
                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }
        }

        return 0;
    }

    // =========================================================
    // DATE
    // =========================================================

    private void updateDate() {

        if (lblDate == null) {
            return;
        }

        SimpleDateFormat sdf =
                new SimpleDateFormat(
                        "EEEE, dd MMMM yyyy"
                );

        lblDate.setText(
                sdf.format(new Date())
        );
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void bukaPetani() {

        new DataPetani().setVisible(true);
    }

    private void bukaBudidaya() {

        new DataBudidaya().setVisible(true);
    }

    private void bukaJenisItem() {

        new JenisItem().setVisible(true);
    }

    private void bukaItemBudidaya() {

        new ItemBudidaya().setVisible(true);
    }

    private void bukaLaporan() {

        new Laporan().setVisible(true);
    }

    // =========================================================
    // KELUAR
    // =========================================================

    private void keluar() {

        int pilih =
                JOptionPane.showConfirmDialog(
                        this,
                        "Yakin ingin keluar dari AQUAFARM?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                pilih ==
                JOptionPane.YES_OPTION
        ) {

            System.exit(0);
        }
    }

    // =========================================================
    // ROUNDED PANEL
    // =========================================================

    class RoundedPanel
            extends JPanel {

        private final Color color;
        private final int radius;

        public RoundedPanel(
                Color color,
                int radius
        ) {

            this.color = color;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(
                Graphics g
        ) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================================
    // GRADIENT PANEL
    // =========================================================

    class GradientPanel
            extends JPanel {

        private final Color color1;
        private final Color color2;
        private final int radius;

        public GradientPanel(
                Color color1,
                Color color2,
                int radius
        ) {

            this.color1 = color1;
            this.color2 = color2;
            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(
                Graphics g
        ) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient =
                    new GradientPaint(
                            0,
                            0,
                            color1,
                            getWidth(),
                            getHeight(),
                            color2
                    );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================================
    // ROUNDED BUTTON
    // =========================================================

    class RoundedButton
            extends JButton {

        private Color background;
        private final Color foreground;

        private boolean active = false;
        private boolean hover = false;

        public RoundedButton(
                String text,
                Color background,
                Color foreground
        ) {

            super(text);

            this.background = background;
            this.foreground = foreground;

            setForeground(foreground);

            setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            10
                    )
            );

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);

            setHorizontalAlignment(
                    SwingConstants.LEFT
            );

            setCursor(
                    new Cursor(
                            Cursor.HAND_CURSOR
                    )
            );

            addMouseListener(
                    new MouseAdapter() {

                        @Override
                        public void mouseEntered(
                                MouseEvent e
                        ) {

                            hover = true;

                            repaint();
                        }

                        @Override
                        public void mouseExited(
                                MouseEvent e
                        ) {

                            hover = false;

                            repaint();
                        }
                    }
            );
        }

        public void setActive(
                boolean active
        ) {

            this.active = active;

            if (active) {

                background = PURPLE;

            } else {

                background = NAVY;
            }

            repaint();
        }

        @Override
        protected void paintComponent(
                Graphics g
        ) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            Color paintColor =
                    background;

            if (hover && !active) {

                paintColor =
                        new Color(
                                51,
                                65,
                                85
                        );
            }

            g2.setColor(paintColor);

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    13,
                    13
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // =========================================================
    // CUSTOM CHART
    // =========================================================

    class DashboardChart
            extends JPanel {

        private int petani = 0;
        private int budidaya = 0;
        private int jenis = 0;
        private int item = 0;

        public DashboardChart() {

            setOpaque(false);
        }

        public void setData(
                int petani,
                int budidaya,
                int jenis,
                int item
        ) {

            this.petani = petani;
            this.budidaya = budidaya;
            this.jenis = jenis;
            this.item = item;

            repaint();
        }

        @Override
        protected void paintComponent(
                Graphics g
        ) {

            super.paintComponent(g);

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int max =
                    Math.max(
                            1,
                            Math.max(
                                    Math.max(
                                            petani,
                                            budidaya
                                    ),
                                    Math.max(
                                            jenis,
                                            item
                                    )
                            )
                    );

            int[] values = {
                petani,
                budidaya,
                jenis,
                item
            };

            String[] labels = {
                "Petani",
                "Budidaya",
                "Jenis",
                "Item"
            };

            Color[] colors = {
                GREEN,
                BLUE,
                ORANGE,
                PURPLE
            };

            int startX = 55;

            int baseY = 175;

            int barWidth = 65;

            int gap = 55;

            // GRID

            g2.setStroke(
                    new BasicStroke(1)
            );

            g2.setColor(
                    new Color(
                            226,
                            232,
                            240
                    )
            );

            for (
                    int i = 0;
                    i < 4;
                    i++
            ) {

                int y =
                        35 + i * 35;

                g2.drawLine(
                        35,
                        y,
                        525,
                        y
                );
            }

            // BAR

            for (
                    int i = 0;
                    i < values.length;
                    i++
            ) {

                int value =
                        values[i];

                int barHeight =
                        (int)
                        (
                                120.0
                                *
                                value
                                /
                                max
                        );

                int x =
                        startX
                        +
                        i
                        *
                        (
                                barWidth
                                +
                                gap
                        );

                int y =
                        baseY
                        -
                        barHeight;

                g2.setColor(
                        new Color(
                                colors[i].getRed(),
                                colors[i].getGreen(),
                                colors[i].getBlue(),
                                40
                        )
                );

                g2.fillRoundRect(
                        x,
                        y,
                        barWidth,
                        barHeight,
                        12,
                        12
                );

                g2.setColor(
                        colors[i]
                );

                g2.fillRoundRect(
                        x,
                        y,
                        barWidth,
                        barHeight,
                        12,
                        12
                );

                // VALUE

                g2.setColor(TEXT);

                g2.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                11
                        )
                );

                String valueText =
                        String.valueOf(value);

                FontMetrics fm =
                        g2.getFontMetrics();

                int tx =
                        x
                        +
                        (
                                barWidth
                                -
                                fm.stringWidth(
                                        valueText
                                )
                        )
                        / 2;

                g2.drawString(
                        valueText,
                        tx,
                        y - 8
                );

                // LABEL

                g2.setColor(
                        TEXT2
                );

                g2.setFont(
                        new Font(
                                "Segoe UI",
                                Font.PLAIN,
                                9
                        )
                );

                int lx =
                        x
                        +
                        (
                                barWidth
                                -
                                fm.stringWidth(
                                        labels[i]
                                )
                        )
                        / 2;

                g2.drawString(
                        labels[i],
                        lx,
                        198
                );
            }

            g2.dispose();
        }
    }

    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> {

                    try {

                        UIManager.setLookAndFeel(
                                UIManager
                                        .getSystemLookAndFeelClassName()
                        );

                    } catch (Exception ignored) {
                    }

                    new MenuUtama()
                            .setVisible(true);
                }
        );
    }
}