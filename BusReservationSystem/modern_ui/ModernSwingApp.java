package BusReservationSystem.modern_ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ModernSwingApp extends JFrame {

    // Colors
    private static final Color PRIMARY_COLOR = new Color(198, 40, 40); // Dark Red
    private static final Color ACCENT_COLOR = new Color(255, 152, 0); // Orange
    private static final Color BG_COLOR = new Color(245, 245, 245); // Light Grey
    private static final Color TEXT_PRIMARY = new Color(33, 33, 33);
    private static final Font MAIN_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);

    public ModernSwingApp() {
        setTitle("SRM BusConnect - Modern Booking");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Layout
        setLayout(new BorderLayout());

        // 1. Navbar
        add(createNavbar(), BorderLayout.NORTH);

        // 2. Content (CardLayout to switch between Home and Results)
        JPanel contentPanel = new JPanel(new CardLayout());
        contentPanel.add(createHomePanel(contentPanel), "HOME");
        contentPanel.add(createResultsPanel(contentPanel), "RESULTS");

        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createNavbar() {
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(PRIMARY_COLOR);
        navbar.setPreferredSize(new Dimension(getWidth(), 60));
        navbar.setBorder(new EmptyBorder(0, 30, 0, 30));

        JLabel logo = new JLabel("SRM BusConnect");
        logo.setForeground(Color.WHITE);
        logo.setFont(TITLE_FONT);
        navbar.add(logo, BorderLayout.WEST);

        JPanel links = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        links.setOpaque(false);

        links.add(createNavLink("Home"));
        links.add(createNavLink("My Bookings"));
        links.add(createNavLink("Help"));

        JButton loginBtn = new JButton("Login / Sign Up");
        loginBtn.setBackground(Color.WHITE);
        loginBtn.setForeground(PRIMARY_COLOR);
        loginBtn.setFocusPainted(false);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        links.add(loginBtn);

        navbar.add(links, BorderLayout.EAST);
        return navbar;
    }

    private JLabel createNavLink(String text) {
        JLabel link = new JLabel(text);
        link.setForeground(Color.WHITE);
        link.setFont(new Font("Segoe UI", Font.BOLD, 14));
        link.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return link;
    }

    // --- HOME PAGE ---
    private JPanel createHomePanel(JPanel cardPanel) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_COLOR);

        // Hero Section Background (Gradient simulation using JPanel)
        JPanel heroCard = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(211, 47, 47), getWidth(), getHeight(),
                        new Color(255, 205, 210));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        heroCard.setPreferredSize(new Dimension(1200, 400));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel title = new JLabel("Travel with Comfort & Safety");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        heroCard.add(title, gbc);

        // Search Widget
        gbc.gridy = 1;
        gbc.insets = new Insets(30, 0, 0, 0);
        JPanel searchWidget = createSearchWidget(cardPanel);
        heroCard.add(searchWidget, gbc);

        // Add Hero to Main Panel
        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.gridx = 0;
        mainGbc.gridy = 0;
        mainGbc.fill = GridBagConstraints.BOTH;
        mainGbc.weightx = 1.0;
        mainGbc.weighty = 0.5;
        panel.add(heroCard, mainGbc);

        // Offers Section
        JPanel offersPanel = new JPanel();
        offersPanel.setBackground(BG_COLOR);
        offersPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        offersPanel.add(new JLabel("Exclusive Offers (Placeholder)"));

        mainGbc.gridy = 1;
        mainGbc.weighty = 0.5;
        panel.add(offersPanel, mainGbc);

        return panel;
    }

    private JPanel createSearchWidget(JPanel cardPanel) {
        JPanel widget = new JPanel(new GridBagLayout());
        widget.setBackground(Color.WHITE);
        widget.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(224, 224, 224), 1),
                new EmptyBorder(20, 30, 20, 30)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 10, 0, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // From
        gbc.gridx = 0;
        widget.add(createInputGroup("From", "Enter Source City"), gbc);

        // To
        gbc.gridx = 1;
        widget.add(createInputGroup("To", "Enter Destination"), gbc);

        // Date
        gbc.gridx = 2;
        widget.add(createInputGroup("Journey Date", "DD/MM/YYYY"), gbc);

        // Search Button
        gbc.gridx = 3;
        JButton searchBtn = new JButton("SEARCH BUSES");
        searchBtn.setBackground(ACCENT_COLOR);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchBtn.setFocusPainted(false);
        searchBtn.setPreferredSize(new Dimension(150, 40));
        searchBtn.addActionListener(e -> {
            CardLayout cl = (CardLayout) cardPanel.getLayout();
            cl.show(cardPanel, "RESULTS");
        });
        widget.add(searchBtn, gbc);

        return widget;
    }

    private JPanel createInputGroup(String label, String placeholder) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setBackground(Color.WHITE);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(Color.GRAY);

        JTextField field = new JTextField(15);
        field.setText(placeholder);
        field.setFont(MAIN_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.LIGHT_GRAY),
                new EmptyBorder(5, 5, 5, 5)));

        panel.add(lbl, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    // --- RESULTS PAGE ---
    private JPanel createResultsPanel(JPanel cardPanel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(BG_COLOR);
        header.setBorder(new EmptyBorder(10, 20, 10, 20));
        JLabel title = new JLabel("Buses from Chennai to Bangalore");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.add(title);
        panel.add(header, BorderLayout.NORTH);

        // Content: Sidebar + List
        JPanel content = new JPanel(new BorderLayout(20, 0));
        content.setBackground(BG_COLOR);
        content.setBorder(new EmptyBorder(0, 20, 20, 20));

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBackground(Color.WHITE);
        sidebar.setBorder(new LineBorder(Color.LIGHT_GRAY));
        sidebar.add(new JLabel("Filters (Placeholder)"));
        content.add(sidebar, BorderLayout.WEST);

        // Bus List
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG_COLOR);

        listPanel.add(createBusCard("IntrCity SmartBus", "AC Sleeper (2+1)", "22:00", "06:00", "08h 00m", 850));
        listPanel.add(Box.createVerticalStrut(15));
        listPanel.add(createBusCard("SRM Transports", "Non-AC Seater", "20:30", "04:30", "08h 00m", 550));
        listPanel.add(Box.createVerticalStrut(15));
        listPanel.add(createBusCard("KPN Travels", "Volvo Multi-Axle AC", "23:15", "07:00", "07h 45m", 1100));

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        content.add(scrollPane, BorderLayout.CENTER);

        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createBusCard(String name, String type, String dep, String arr, String dur, int price) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.LIGHT_GRAY),
                new EmptyBorder(15, 15, 15, 15)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        // Left: Info
        JPanel info = new JPanel(new GridLayout(2, 1));
        info.setBackground(Color.WHITE);
        JLabel nameLbl = new JLabel(name);
        nameLbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel typeLbl = new JLabel(type);
        typeLbl.setForeground(Color.GRAY);
        info.add(nameLbl);
        info.add(typeLbl);

        // Center: Time
        JPanel time = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        time.setBackground(Color.WHITE);
        time.add(createTimeBox(dep, "Chennai"));
        JLabel durLbl = new JLabel("--- " + dur + " ---");
        durLbl.setForeground(Color.GRAY);
        time.add(durLbl);
        time.add(createTimeBox(arr, "Bangalore"));

        // Right: Price & Button
        JPanel action = new JPanel(new GridLayout(2, 1, 0, 5));
        action.setBackground(Color.WHITE);
        JLabel priceLbl = new JLabel("INR " + price);
        priceLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        priceLbl.setHorizontalAlignment(SwingConstants.RIGHT);

        JButton viewBtn = new JButton("View Seats");
        viewBtn.setBackground(PRIMARY_COLOR);
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFocusPainted(false);

        action.add(priceLbl);
        action.add(viewBtn);

        card.add(info, BorderLayout.WEST);
        card.add(time, BorderLayout.CENTER);
        card.add(action, BorderLayout.EAST);

        return card;
    }

    private JPanel createTimeBox(String time, String loc) {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBackground(Color.WHITE);
        JLabel t = new JLabel(time);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JLabel l = new JLabel(loc);
        l.setForeground(Color.GRAY);
        panel.add(t);
        panel.add(l);
        return panel;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> new ModernSwingApp().setVisible(true));
    }
}
