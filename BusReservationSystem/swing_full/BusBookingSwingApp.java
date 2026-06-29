package BusReservationSystem.swing_full;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BusBookingSwingApp extends JFrame {

    // Dark Theme Colors
    private static final Color BG_COLOR = new Color(18, 18, 18);
    private static final Color SURFACE_COLOR = new Color(30, 30, 30);
    private static final Color ACCENT_COLOR = new Color(33, 150, 243); // Blue
    private static final Color TEXT_PRIMARY = new Color(224, 224, 224);
    private static final Color TEXT_SECONDARY = new Color(176, 176, 176);
    private static final Color SUCCESS_COLOR = new Color(76, 175, 80);
    private static final Color ERROR_COLOR = new Color(207, 102, 121);

    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font REGULAR_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private DataStore dataStore = DataStore.getInstance();
    private JPanel mainContainer;
    private CardLayout cardLayout;
    private JPanel sidebar;

    public BusBookingSwingApp() {
        setTitle("SRM BusConnect - Premium");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_COLOR);

        // Custom UI Defaults
        UIManager.put("Panel.background", BG_COLOR);
        UIManager.put("OptionPane.background", SURFACE_COLOR);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("Button.background", ACCENT_COLOR);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("TextField.background", new Color(45, 45, 45));
        UIManager.put("TextField.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground", TEXT_PRIMARY);
        UIManager.put("ComboBox.background", new Color(45, 45, 45));
        UIManager.put("ComboBox.foreground", TEXT_PRIMARY);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.setBackground(BG_COLOR);

        // Add Screens
        mainContainer.add(createLoginPanel(), "LOGIN");
        mainContainer.add(createSignUpPanel(), "SIGNUP");
        mainContainer.add(createMainAppPanel(), "APP");

        add(mainContainer);
        showScreen("LOGIN");
    }

    private void showScreen(String name) {
        cardLayout.show(mainContainer, name);
    }

    // ==========================================
    // CUSTOM COMPONENTS
    // ==========================================
    private static class DarkPanel extends JPanel {
        public DarkPanel() {
            setBackground(SURFACE_COLOR);
            setBorder(new LineBorder(new Color(50, 50, 50), 1, true));
        }
    }

    private static class DarkButton extends JButton {
        public DarkButton(String text, Color bg) {
            super(text);
            setBackground(bg);
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setBorder(new EmptyBorder(10, 20, 10, 20));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
    }

    private static class DarkTextField extends JTextField {
        public DarkTextField(int cols) {
            super(cols);
            setBackground(new Color(45, 45, 45));
            setForeground(TEXT_PRIMARY);
            setCaretColor(TEXT_PRIMARY);
            setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(60, 60, 60)),
                    new EmptyBorder(5, 10, 5, 10)));
            setFont(REGULAR_FONT);
        }
    }

    private static class DarkPasswordField extends JPasswordField {
        public DarkPasswordField(int cols) {
            super(cols);
            setBackground(new Color(45, 45, 45));
            setForeground(TEXT_PRIMARY);
            setCaretColor(TEXT_PRIMARY);
            setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(60, 60, 60)),
                    new EmptyBorder(5, 10, 5, 10)));
            setFont(REGULAR_FONT);
        }
    }

    // ==========================================
    // 1. LOGIN SCREEN
    // ==========================================
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_COLOR);

        JPanel card = new DarkPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("SRM BusConnect");
        title.setFont(TITLE_FONT);
        title.setForeground(ACCENT_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, gbc);

        gbc.gridy++;
        JLabel sub = new JLabel("Login to your account");
        sub.setForeground(TEXT_SECONDARY);
        sub.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(sub, gbc);

        gbc.gridy++;
        JLabel mobileLabel = new JLabel("Mobile Number");
        mobileLabel.setForeground(TEXT_PRIMARY);
        card.add(mobileLabel, gbc);
        gbc.gridy++;
        DarkTextField mobileField = new DarkTextField(20);
        card.add(mobileField, gbc);

        gbc.gridy++;
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(TEXT_PRIMARY);
        card.add(passLabel, gbc);
        gbc.gridy++;
        DarkPasswordField passField = new DarkPasswordField(20);
        card.add(passField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(20, 0, 10, 0);
        JButton loginBtn = new DarkButton("Login", ACCENT_COLOR);
        loginBtn.addActionListener(e -> {
            if (dataStore.validateLogin(mobileField.getText(), new String(passField.getPassword()))) {
                updateSidebarProfile();
                showScreen("APP");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        });
        card.add(loginBtn, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 0, 0);
        JButton signUpBtn = new JButton("New User? Sign Up");
        signUpBtn.setContentAreaFilled(false);
        signUpBtn.setBorderPainted(false);
        signUpBtn.setForeground(ACCENT_COLOR);
        signUpBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUpBtn.addActionListener(e -> showScreen("SIGNUP"));
        card.add(signUpBtn, gbc);

        panel.add(card);
        return panel;
    }

    // ==========================================
    // 1.1 SIGN UP SCREEN
    // ==========================================
    private JPanel createSignUpPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_COLOR);

        JPanel card = new DarkPanel();
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Create Account");
        title.setFont(TITLE_FONT);
        title.setForeground(ACCENT_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, gbc);

        gbc.gridy++;
        JLabel sub = new JLabel("Join SRM BusConnect");
        sub.setForeground(TEXT_SECONDARY);
        sub.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(sub, gbc);

        // Name
        gbc.gridy++;
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setForeground(TEXT_PRIMARY);
        card.add(nameLabel, gbc);
        gbc.gridy++;
        DarkTextField nameField = new DarkTextField(20);
        card.add(nameField, gbc);

        // Mobile
        gbc.gridy++;
        JLabel mobileLabel = new JLabel("Mobile Number");
        mobileLabel.setForeground(TEXT_PRIMARY);
        card.add(mobileLabel, gbc);
        gbc.gridy++;
        DarkTextField mobileField = new DarkTextField(20);
        card.add(mobileField, gbc);

        // Email
        gbc.gridy++;
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setForeground(TEXT_PRIMARY);
        card.add(emailLabel, gbc);
        gbc.gridy++;
        DarkTextField emailField = new DarkTextField(20);
        card.add(emailField, gbc);

        // Password
        gbc.gridy++;
        JLabel passLabel = new JLabel("Password");
        passLabel.setForeground(TEXT_PRIMARY);
        card.add(passLabel, gbc);
        gbc.gridy++;
        DarkPasswordField passField = new DarkPasswordField(20);
        card.add(passField, gbc);

        // Register Button
        gbc.gridy++;
        gbc.insets = new Insets(20, 0, 10, 0);
        JButton registerBtn = new DarkButton("Register", SUCCESS_COLOR);
        registerBtn.addActionListener(e -> {
            String name = nameField.getText();
            String mobile = mobileField.getText();
            String email = emailField.getText();
            String pass = new String(passField.getPassword());

            if (name.isEmpty() || mobile.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (dataStore.registerUser(name, mobile, email, pass)) {
                JOptionPane.showMessageDialog(this, "Registration Successful! Please Login.");
                showScreen("LOGIN");
            } else {
                JOptionPane.showMessageDialog(this, "User already exists with this mobile number.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
        card.add(registerBtn, gbc);

        // Back to Login
        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 0, 0);
        JButton backBtn = new JButton("Already have an account? Login");
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setForeground(ACCENT_COLOR);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> showScreen("LOGIN"));
        card.add(backBtn, gbc);

        panel.add(card);
        return panel;
    }

    // ==========================================
    // 2. MAIN APP STRUCTURE (Sidebar + Content)
    // ==========================================
    private JPanel contentArea;
    private JLabel profileNameLbl;
    private JLabel walletLbl;

    private JPanel createMainAppPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Sidebar
        sidebar = createSidebar();
        panel.add(sidebar, BorderLayout.WEST);

        // Content
        contentArea = new JPanel(new CardLayout());
        contentArea.setBackground(BG_COLOR);
        contentArea.add(createSearchPanel(), "SEARCH");
        contentArea.add(createPassengerDetailsPanel(), "PASSENGERS");
        contentArea.add(createMyBookingsPanel(), "BOOKINGS");
        contentArea.add(createWalletPanel(), "WALLET");

        panel.add(contentArea, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSidebar() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SURFACE_COLOR);
        panel.setPreferredSize(new Dimension(250, getHeight()));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Profile Section
        profileNameLbl = new JLabel("Guest");
        profileNameLbl.setFont(HEADER_FONT);
        profileNameLbl.setForeground(Color.WHITE);

        walletLbl = new JLabel("₹0.0");
        walletLbl.setForeground(SUCCESS_COLOR);
        walletLbl.setFont(REGULAR_FONT);

        panel.add(profileNameLbl);
        panel.add(walletLbl);
        panel.add(Box.createVerticalStrut(40));

        // Navigation
        panel.add(createSidebarButton("Search Buses", "SEARCH"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createSidebarButton("My Bookings", "BOOKINGS"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createSidebarButton("Wallet", "WALLET"));

        panel.add(Box.createVerticalGlue());

        JButton logoutBtn = new DarkButton("Logout", ERROR_COLOR);
        logoutBtn.setMaximumSize(new Dimension(200, 40));
        logoutBtn.addActionListener(e -> {
            dataStore.logout();
            showScreen("LOGIN");
        });
        panel.add(logoutBtn);

        return panel;
    }

    private JButton createSidebarButton(String text, String viewName) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setBackground(BG_COLOR);
        btn.setForeground(TEXT_PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.addActionListener(e -> {
            CardLayout cl = (CardLayout) contentArea.getLayout();
            cl.show(contentArea, viewName);
            if (viewName.equals("BOOKINGS"))
                refreshMyBookings();
        });
        return btn;
    }

    private void updateSidebarProfile() {
        Models.User user = dataStore.getCurrentUser();
        if (user != null) {
            profileNameLbl.setText(user.getName());
            walletLbl.setText("Wallet: ₹" + user.getWalletBalance());
        }
    }

    // ==========================================
    // 3. SEARCH & RESULTS
    // ==========================================
    private JPanel resultsListPanel;
    private JComboBox<String> sortBox;
    private JCheckBox acFilter;
    private JCheckBox sleeperFilter;

    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Top Search Bar
        JPanel searchBar = new DarkPanel();
        searchBar.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));

        List<String> cities = dataStore.getCities();
        JComboBox<String> fromBox = new JComboBox<>(cities.toArray(new String[0]));
        JComboBox<String> toBox = new JComboBox<>(cities.toArray(new String[0]));
        if (cities.size() > 1)
            toBox.setSelectedIndex(1);

        searchBar.add(new JLabel("From:") {
            {
                setForeground(TEXT_PRIMARY);
            }
        });
        searchBar.add(fromBox);
        searchBar.add(new JLabel("To:") {
            {
                setForeground(TEXT_PRIMARY);
            }
        });
        searchBar.add(toBox);

        JButton searchBtn = new DarkButton("Search", ACCENT_COLOR);
        searchBar.add(searchBtn);

        panel.add(searchBar, BorderLayout.NORTH);

        // Filters & Results
        JPanel centerPanel = new JPanel(new BorderLayout(20, 0));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

        // Filters Sidebar
        JPanel filters = new DarkPanel();
        filters.setPreferredSize(new Dimension(200, 0));
        filters.setLayout(new BoxLayout(filters, BoxLayout.Y_AXIS));
        filters.setBorder(new EmptyBorder(15, 15, 15, 15));

        filters.add(new JLabel("Filters") {
            {
                setForeground(ACCENT_COLOR);
                setFont(HEADER_FONT);
            }
        });
        filters.add(Box.createVerticalStrut(15));

        acFilter = new JCheckBox("AC Only");
        acFilter.setBackground(SURFACE_COLOR);
        acFilter.setForeground(TEXT_PRIMARY);
        filters.add(acFilter);

        sleeperFilter = new JCheckBox("Sleeper Only");
        sleeperFilter.setBackground(SURFACE_COLOR);
        sleeperFilter.setForeground(TEXT_PRIMARY);
        filters.add(sleeperFilter);

        filters.add(Box.createVerticalStrut(20));
        filters.add(new JLabel("Sort By") {
            {
                setForeground(ACCENT_COLOR);
                setFont(HEADER_FONT);
            }
        });
        String[] sorts = { "Price: Low to High", "Price: High to Low", "Duration" };
        sortBox = new JComboBox<>(sorts);
        sortBox.setMaximumSize(new Dimension(180, 30));
        filters.add(sortBox);

        JButton applyBtn = new DarkButton("Apply", SURFACE_COLOR.brighter());
        applyBtn.addActionListener(
                e -> performSearch((String) fromBox.getSelectedItem(), (String) toBox.getSelectedItem()));
        filters.add(Box.createVerticalStrut(15));
        filters.add(applyBtn);

        centerPanel.add(filters, BorderLayout.WEST);

        // Results List
        resultsListPanel = new JPanel();
        resultsListPanel.setLayout(new BoxLayout(resultsListPanel, BoxLayout.Y_AXIS));
        resultsListPanel.setBackground(BG_COLOR);

        JScrollPane scroll = new JScrollPane(resultsListPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_COLOR);
        centerPanel.add(scroll, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        searchBtn.addActionListener(
                e -> performSearch((String) fromBox.getSelectedItem(), (String) toBox.getSelectedItem()));

        return panel;
    }

    private void performSearch(String from, String to) {
        resultsListPanel.removeAll();
        List<Models.Bus> buses = dataStore.searchBuses(from, to);

        // Filter
        if (acFilter.isSelected())
            buses = buses.stream().filter(b -> b.getType().contains("AC")).collect(Collectors.toList());
        if (sleeperFilter.isSelected())
            buses = buses.stream().filter(b -> b.getType().contains("Sleeper")).collect(Collectors.toList());

        // Sort
        if (sortBox.getSelectedIndex() == 0)
            buses.sort(Comparator.comparingDouble(Models.Bus::getPrice));
        else if (sortBox.getSelectedIndex() == 1)
            buses.sort((b1, b2) -> Double.compare(b2.getPrice(), b1.getPrice()));

        if (buses.isEmpty()) {
            JLabel noBus = new JLabel("No buses found.");
            noBus.setForeground(TEXT_SECONDARY);
            resultsListPanel.add(noBus);
        } else {
            for (Models.Bus bus : buses) {
                resultsListPanel.add(createBusCard(bus));
                resultsListPanel.add(Box.createVerticalStrut(15));
            }
        }
        resultsListPanel.revalidate();
        resultsListPanel.repaint();
    }

    private JPanel createBusCard(Models.Bus bus) {
        JPanel card = new DarkPanel();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15, 20, 15, 20));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        JLabel name = new JLabel(bus.getName());
        name.setFont(HEADER_FONT);
        name.setForeground(TEXT_PRIMARY);
        JLabel type = new JLabel(bus.getType());
        type.setForeground(TEXT_SECONDARY);
        left.add(name);
        left.add(type);

        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER));
        center.setOpaque(false);
        JLabel time = new JLabel(bus.getDepartureTime() + " ➔ " + bus.getArrivalTime());
        time.setFont(new Font("Segoe UI", Font.BOLD, 16));
        time.setForeground(ACCENT_COLOR);
        center.add(time);

        JPanel right = new JPanel(new GridLayout(2, 1, 0, 5));
        right.setOpaque(false);
        JLabel price = new JLabel("₹" + bus.getPrice());
        price.setFont(HEADER_FONT);
        price.setForeground(SUCCESS_COLOR);
        price.setHorizontalAlignment(SwingConstants.RIGHT);

        JButton bookBtn = new DarkButton("Select Seats", ACCENT_COLOR);
        bookBtn.addActionListener(e -> showSeatSelection(bus));

        right.add(price);
        right.add(bookBtn);

        card.add(left, BorderLayout.WEST);
        card.add(center, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        return card;
    }

    // ==========================================
    // 4. SEAT SELECTION
    // ==========================================
    private void showSeatSelection(Models.Bus bus) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_COLOR);
        JButton backBtn = new DarkButton("← Back", SURFACE_COLOR);
        backBtn.addActionListener(e -> ((CardLayout) contentArea.getLayout()).show(contentArea, "SEARCH"));
        JLabel title = new JLabel("Select Seats - " + bus.getName());
        title.setFont(HEADER_FONT);
        title.setForeground(TEXT_PRIMARY);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        header.add(backBtn, BorderLayout.WEST);
        header.add(title, BorderLayout.CENTER);
        panel.add(header, BorderLayout.NORTH);

        // Seat Map
        JPanel gridContainer = new JPanel(new GridBagLayout());
        gridContainer.setBackground(BG_COLOR);

        JPanel seatGrid = new JPanel(new GridLayout(0, 4, 15, 15));
        seatGrid.setBackground(BG_COLOR);

        List<String> selectedSeats = new ArrayList<>();
        JLabel totalLbl = new JLabel("Total: ₹0.0");
        totalLbl.setForeground(TEXT_PRIMARY);
        totalLbl.setFont(HEADER_FONT);
        JButton proceedBtn = new DarkButton("Proceed", SUCCESS_COLOR);
        proceedBtn.setEnabled(false);

        for (Models.Seat seat : bus.getSeats()) {
            JToggleButton btn = new JToggleButton(seat.getNumber());
            btn.setPreferredSize(new Dimension(50, 50));
            btn.setFocusPainted(false);
            btn.setBorder(new LineBorder(Color.GRAY));

            if (seat.isBooked()) {
                btn.setBackground(new Color(60, 60, 60));
                btn.setEnabled(false);
            } else {
                btn.setBackground(SURFACE_COLOR);
                btn.setForeground(TEXT_PRIMARY);
                btn.addActionListener(e -> {
                    if (btn.isSelected()) {
                        btn.setBackground(ACCENT_COLOR);
                        selectedSeats.add(seat.getNumber());
                    } else {
                        btn.setBackground(SURFACE_COLOR);
                        selectedSeats.remove(seat.getNumber());
                    }
                    totalLbl.setText("Total: ₹" + (selectedSeats.size() * bus.getPrice()));
                    proceedBtn.setEnabled(!selectedSeats.isEmpty());
                });
            }
            seatGrid.add(btn);
        }
        gridContainer.add(seatGrid);
        panel.add(new JScrollPane(gridContainer), BorderLayout.CENTER);

        // Footer
        JPanel footer = new DarkPanel();
        footer.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        footer.add(totalLbl);

        proceedBtn.addActionListener(e -> {
            showPassengerDetails(bus, selectedSeats);
        });
        footer.add(proceedBtn);
        panel.add(footer, BorderLayout.SOUTH);

        contentArea.add(panel, "SEATS");
        ((CardLayout) contentArea.getLayout()).show(contentArea, "SEATS");
    }

    // ==========================================
    // 5. PASSENGER DETAILS & EMAIL
    // ==========================================
    private JPanel passengerPanelContainer;
    private JTextField emailField;
    private Models.Bus currentBus;
    private List<String> currentSeats;

    private JPanel createPassengerDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Passenger Details");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        panel.add(title, BorderLayout.NORTH);

        passengerPanelContainer = new JPanel();
        passengerPanelContainer.setLayout(new BoxLayout(passengerPanelContainer, BoxLayout.Y_AXIS));
        passengerPanelContainer.setBackground(BG_COLOR);

        JScrollPane scroll = new JScrollPane(passengerPanelContainer);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_COLOR);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel footer = new DarkPanel();
        footer.setLayout(new FlowLayout(FlowLayout.RIGHT));
        JButton payBtn = new DarkButton("Proceed to Pay", ACCENT_COLOR);
        payBtn.addActionListener(e -> validateAndProceedToPay());
        footer.add(payBtn);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    private void showPassengerDetails(Models.Bus bus, List<String> seats) {
        this.currentBus = bus;
        this.currentSeats = seats;
        passengerPanelContainer.removeAll();

        // Email Field
        JPanel emailPanel = new DarkPanel();
        emailPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        emailPanel.add(new JLabel("Email Address for Ticket:") {
            {
                setForeground(TEXT_PRIMARY);
            }
        });
        emailField = new DarkTextField(25);
        emailPanel.add(emailField);
        passengerPanelContainer.add(emailPanel);
        passengerPanelContainer.add(Box.createVerticalStrut(20));

        // Passenger Rows
        for (String seat : seats) {
            JPanel row = new DarkPanel();
            row.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
            row.setBorder(BorderFactory.createTitledBorder(new LineBorder(Color.GRAY), "Seat " + seat, 0, 0,
                    REGULAR_FONT, ACCENT_COLOR));
            row.setBackground(SURFACE_COLOR);

            row.add(new JLabel("Name:") {
                {
                    setForeground(TEXT_PRIMARY);
                }
            });
            JTextField nameField = new DarkTextField(15);
            nameField.setName("NAME_" + seat);
            row.add(nameField);

            row.add(new JLabel("Age:") {
                {
                    setForeground(TEXT_PRIMARY);
                }
            });
            JTextField ageField = new DarkTextField(3);
            ageField.setName("AGE_" + seat);
            row.add(ageField);

            row.add(new JLabel("Gender:") {
                {
                    setForeground(TEXT_PRIMARY);
                }
            });
            JComboBox<String> genderBox = new JComboBox<>(new String[] { "Male", "Female", "Other" });
            genderBox.setName("GENDER_" + seat);
            row.add(genderBox);

            passengerPanelContainer.add(row);
            passengerPanelContainer.add(Box.createVerticalStrut(10));
        }

        passengerPanelContainer.revalidate();
        passengerPanelContainer.repaint();
        ((CardLayout) contentArea.getLayout()).show(contentArea, "PASSENGERS");
    }

    private void validateAndProceedToPay() {
        String email = emailField.getText();
        if (email.isEmpty() || !email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.");
            return;
        }

        List<Models.Passenger> passengers = new ArrayList<>();
        for (Component c : passengerPanelContainer.getComponents()) {
            if (c instanceof JPanel && ((JPanel) c).getBorder() instanceof TitledBorder) { // It's a passenger row
                JPanel row = (JPanel) c;
                String seat = ((TitledBorder) row.getBorder()).getTitle().replace("Seat ", "");
                String name = "";
                int age = 0;
                String gender = "Male";

                for (Component field : row.getComponents()) {
                    if (field instanceof JTextField) {
                        JTextField tf = (JTextField) field;
                        if (tf.getName() != null && tf.getName().startsWith("NAME"))
                            name = tf.getText();
                        if (tf.getName() != null && tf.getName().startsWith("AGE")) {
                            try {
                                age = Integer.parseInt(tf.getText());
                            } catch (Exception e) {
                            }
                        }
                    } else if (field instanceof JComboBox) {
                        gender = (String) ((JComboBox<?>) field).getSelectedItem();
                    }
                }

                if (name.isEmpty() || age <= 0) {
                    JOptionPane.showMessageDialog(this, "Please fill all passenger details correctly.");
                    return;
                }
                passengers.add(new Models.Passenger(name, age, gender, seat));
            }
        }

        showPaymentDialog(currentBus, currentSeats, passengers, email, currentSeats.size() * currentBus.getPrice());
    }

    // ==========================================
    // 6. PAYMENT & BOOKING
    // ==========================================
    private void refreshWalletUI() {
        Models.User user = dataStore.getCurrentUser();
        if (user != null) {
            updateSidebarProfile();
        }
    }

    private void showPaymentDialog(Models.Bus bus, List<String> seats, List<Models.Passenger> passengers, String email,
            double amount) {
        JDialog dialog = new JDialog(this, "Select Payment Method", true);
        dialog.setSize(400, 450);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(BG_COLOR);

        JPanel content = new DarkPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Total Amount: ₹" + amount);
        title.setFont(HEADER_FONT);
        title.setForeground(TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        content.add(title);
        content.add(Box.createVerticalStrut(20));

        // Wallet Option
        JButton walletBtn = new DarkButton("Pay with Wallet (₹" + dataStore.getCurrentUser().getWalletBalance() + ")",
                SURFACE_COLOR.brighter());
        walletBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        walletBtn.setMaximumSize(new Dimension(300, 40));
        walletBtn.addActionListener(e -> {
            if (dataStore.getCurrentUser().getWalletBalance() >= amount) {
                dataStore.updateWallet(-amount);
                simulateEmailSending(bus, seats, passengers, email, amount, dialog);
            } else {
                JOptionPane.showMessageDialog(dialog, "Insufficient Wallet Balance!", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
        content.add(walletBtn);
        content.add(Box.createVerticalStrut(10));

        // UPI Option
        JButton upiBtn = new DarkButton("Pay with UPI", SURFACE_COLOR.brighter());
        upiBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        upiBtn.setMaximumSize(new Dimension(300, 40));
        upiBtn.addActionListener(e -> {
            String upiId = JOptionPane.showInputDialog(dialog, "Enter UPI ID:");
            if (upiId != null && !upiId.isEmpty()) {
                simulateEmailSending(bus, seats, passengers, email, amount, dialog);
            }
        });
        content.add(upiBtn);
        content.add(Box.createVerticalStrut(10));

        // Card Option
        JButton cardBtn = new DarkButton("Pay with Card", SURFACE_COLOR.brighter());
        cardBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardBtn.setMaximumSize(new Dimension(300, 40));
        cardBtn.addActionListener(e -> {
            String cardNum = JOptionPane.showInputDialog(dialog, "Enter Card Number:");
            if (cardNum != null && !cardNum.isEmpty()) {
                simulateEmailSending(bus, seats, passengers, email, amount, dialog);
            }
        });
        content.add(cardBtn);

        dialog.add(content);
        dialog.setVisible(true);
    }

    private void simulateEmailSending(Models.Bus bus, List<String> seats, List<Models.Passenger> passengers,
            String email, double amount, JDialog paymentDialog) {
        paymentDialog.dispose();

        JDialog loadingDialog = new JDialog(this, "Processing", true);
        loadingDialog.setSize(300, 150);
        loadingDialog.setLocationRelativeTo(this);
        loadingDialog.setLayout(new GridBagLayout());
        ((JPanel) loadingDialog.getContentPane()).setBorder(new EmptyBorder(20, 20, 20, 20));

        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setStringPainted(true);
        progressBar.setString("Sending Ticket to " + email + "...");

        loadingDialog.add(progressBar);

        Timer timer = new Timer(2000, e -> {
            loadingDialog.dispose();
            completeBooking(bus, seats, passengers, email, amount);
        });
        timer.setRepeats(false);
        timer.start();

        loadingDialog.setVisible(true);
    }

    private void completeBooking(Models.Bus bus, List<String> seats, List<Models.Passenger> passengers, String email,
            double amount) {
        String bookingId = "PNR" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Models.Booking booking = new Models.Booking(
                bookingId, dataStore.getCurrentUser().getMobile(), email, bus.getId(), bus.getName(),
                bus.getSource() + "-" + bus.getDestination(), LocalDate.now(), seats, passengers, amount);
        dataStore.addBooking(booking);
        refreshWalletUI();
        JOptionPane.showMessageDialog(this, "Booking Confirmed!\nTicket sent to " + email + "\nPNR: " + bookingId);
        refreshMyBookings();
        ((CardLayout) contentArea.getLayout()).show(contentArea, "BOOKINGS");
    }

    // ==========================================
    // 7. MY BOOKINGS
    // ==========================================
    private JPanel bookingsListPanel;

    private JPanel createMyBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("My Bookings");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        panel.add(title, BorderLayout.NORTH);

        bookingsListPanel = new JPanel();
        bookingsListPanel.setLayout(new BoxLayout(bookingsListPanel, BoxLayout.Y_AXIS));
        bookingsListPanel.setBackground(BG_COLOR);

        JScrollPane scroll = new JScrollPane(bookingsListPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_COLOR);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void refreshMyBookings() {
        bookingsListPanel.removeAll();
        List<Models.Booking> bookings = dataStore.getUserBookings();

        if (bookings.isEmpty()) {
            JLabel lbl = new JLabel("No bookings yet.");
            lbl.setForeground(TEXT_SECONDARY);
            bookingsListPanel.add(lbl);
        } else {
            for (Models.Booking b : bookings) {
                JPanel card = new DarkPanel();
                card.setLayout(new BorderLayout());
                card.setBorder(new EmptyBorder(15, 20, 15, 20));
                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

                JPanel info = new JPanel(new GridLayout(3, 1));
                info.setOpaque(false);
                JLabel pnr = new JLabel("PNR: " + b.getBookingId());
                pnr.setFont(HEADER_FONT);
                pnr.setForeground(ACCENT_COLOR);
                JLabel busName = new JLabel(b.getBusName());
                busName.setForeground(TEXT_PRIMARY);
                JLabel route = new JLabel(b.getRoute() + " | " + b.getJourneyDate());
                route.setForeground(TEXT_SECONDARY);
                info.add(pnr);
                info.add(busName);
                info.add(route);

                JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
                statusPanel.setOpaque(false);

                JLabel status = new JLabel(b.getStatus());
                status.setFont(HEADER_FONT);
                status.setForeground(b.getStatus().equals("BOOKED") ? SUCCESS_COLOR : ERROR_COLOR);

                statusPanel.add(status);

                if (b.getStatus().equals("BOOKED")) {
                    JButton cancelBtn = new DarkButton("Cancel", ERROR_COLOR);
                    cancelBtn.addActionListener(e -> {
                        int choice = JOptionPane.showConfirmDialog(this, "Cancel this ticket?", "Confirm",
                                JOptionPane.YES_NO_OPTION);
                        if (choice == JOptionPane.YES_OPTION) {
                            dataStore.cancelBooking(b.getBookingId());
                            refreshMyBookings();
                        }
                    });
                    statusPanel.add(cancelBtn);
                }

                card.add(info, BorderLayout.CENTER);
                card.add(statusPanel, BorderLayout.EAST);

                bookingsListPanel.add(card);
                bookingsListPanel.add(Box.createVerticalStrut(15));
            }
        }
        bookingsListPanel.revalidate();
        bookingsListPanel.repaint();
    }

    // ==========================================
    // 8. WALLET (Mock)
    // ==========================================
    private JPanel createWalletPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BG_COLOR);

        JPanel card = new DarkPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(40, 60, 40, 60));

        JLabel title = new JLabel("My Wallet");
        title.setFont(TITLE_FONT);
        title.setForeground(TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel bal = new JLabel("₹5,000.00");
        bal.setFont(new Font("Segoe UI", Font.BOLD, 48));
        bal.setForeground(SUCCESS_COLOR);
        bal.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton addBtn = new DarkButton("Add Money", ACCENT_COLOR);
        addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        addBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter Amount to Add:");
            if (input != null) {
                try {
                    double amount = Double.parseDouble(input);
                    if (amount > 0) {
                        dataStore.updateWallet(amount);
                        bal.setText("₹" + dataStore.getCurrentUser().getWalletBalance());
                        refreshWalletUI();
                        JOptionPane.showMessageDialog(this, "Money Added Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid Amount");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Amount");
                }
            }
        });

        card.add(title);
        card.add(Box.createVerticalStrut(20));
        card.add(bal);
        card.add(Box.createVerticalStrut(30));
        card.add(addBtn);

        panel.add(card);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BusBookingSwingApp().setVisible(true));
    }
}
