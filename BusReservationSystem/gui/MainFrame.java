package BusReservationSystem.gui;

import BusReservationSystem.Bus;
import BusReservationSystem.Passenger;
import BusReservationSystem.ReservationSystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainFrame extends JFrame {

    private ReservationSystem system;
    private JTable busTable;
    private DefaultTableModel busModel;
    private JTable passengerTable;
    private DefaultTableModel passengerModel;
    private JComboBox<String> busSelector;

    public MainFrame() {
        system = new ReservationSystem(); // Initialize the system

        setTitle("Bus Reservation System - Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Layout
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255));
        JLabel headerLabel = new JLabel("Bus Reservation System");
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // 1. Available Buses Tab
        JPanel busPanel = createBusPanel();
        tabbedPane.addTab("Available Buses", new ImageIcon(), busPanel, "View all buses");

        // 2. Book Ticket Tab
        JPanel bookingPanel = createBookingPanel();
        tabbedPane.addTab("Book Ticket", new ImageIcon(), bookingPanel, "Book a new ticket");

        // 3. Passengers Tab
        JPanel passengerPanel = createPassengerPanel();
        tabbedPane.addTab("My Bookings", new ImageIcon(), passengerPanel, "View and cancel bookings");

        add(tabbedPane, BorderLayout.CENTER);

        // Refresh data initially
        refreshBusTable();
        refreshPassengerTable();
        refreshBusSelector();
    }

    private JPanel createBusPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = { "Bus ID", "Source", "Destination", "Fare ($)", "Seats (Booked/Total)" };
        busModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        busTable = new JTable(busModel);
        busTable.setRowHeight(25);
        busTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        busTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(busTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh List");
        refreshButton.addActionListener(e -> refreshBusTable());
        panel.add(refreshButton, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Form Title
        JLabel title = new JLabel("Book a New Ticket");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        // Bus Selection
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Select Bus:"), gbc);

        gbc.gridx = 1;
        busSelector = new JComboBox<>();
        panel.add(busSelector, gbc);

        // Name Input
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Passenger Name:"), gbc);

        gbc.gridx = 1;
        JTextField nameField = new JTextField(20);
        panel.add(nameField, gbc);

        // Age Input
        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("Age:"), gbc);

        gbc.gridx = 1;
        JTextField ageField = new JTextField(5);
        panel.add(ageField, gbc);

        // Book Button
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JButton bookButton = new JButton("Confirm Booking");
        bookButton.setBackground(new Color(46, 204, 113)); // Emerald Green
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(bookButton, gbc);

        bookButton.addActionListener(e -> {
            try {
                String selectedBusStr = (String) busSelector.getSelectedItem();
                if (selectedBusStr == null) {
                    JOptionPane.showMessageDialog(this, "Please select a bus.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Extract Bus ID from string "ID: 101 - New York -> Boston"
                int busId = Integer.parseInt(selectedBusStr.split(" ")[1]);
                String name = nameField.getText().trim();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a name.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int age = Integer.parseInt(ageField.getText().trim());
                if (age <= 0) {
                    JOptionPane.showMessageDialog(this, "Invalid age.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean success = system.bookTicket(name, age, busId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Booking Successful!", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    nameField.setText("");
                    ageField.setText("");
                    refreshBusTable();
                    refreshPassengerTable();
                    refreshBusSelector();
                } else {
                    JOptionPane.showMessageDialog(this, "Booking Failed. Bus might be full.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Age.", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel createPassengerPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = { "Booking ID", "Name", "Age", "Bus ID" };
        passengerModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        passengerTable = new JTable(passengerModel);
        passengerTable.setRowHeight(25);
        passengerTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passengerTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(passengerTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton cancelButton = new JButton("Cancel Selected Ticket");
        cancelButton.setBackground(new Color(231, 76, 60)); // Alizarin Red
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 12));

        cancelButton.addActionListener(e -> {
            int selectedRow = passengerTable.getSelectedRow();
            if (selectedRow != -1) {
                int bookingId = (int) passengerModel.getValueAt(selectedRow, 0);
                boolean success = system.cancelTicket(bookingId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Ticket Cancelled Successfully.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    refreshPassengerTable();
                    refreshBusTable();
                    refreshBusSelector();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to cancel ticket.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a passenger to cancel.", "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        });

        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshBusTable() {
        busModel.setRowCount(0);
        for (Bus bus : system.getBuses()) {
            busModel.addRow(new Object[] {
                    bus.getBusId(),
                    bus.getSource(),
                    bus.getDestination(),
                    bus.getFare(),
                    bus.getBookedSeats() + "/" + bus.getCapacity()
            });
        }
    }

    private void refreshPassengerTable() {
        passengerModel.setRowCount(0);
        for (Passenger p : system.getPassengers()) {
            passengerModel.addRow(new Object[] {
                    p.getBookingId(),
                    p.getName(),
                    p.getAge(),
                    p.getBusId()
            });
        }
    }

    private void refreshBusSelector() {
        busSelector.removeAllItems();
        for (Bus bus : system.getBuses()) {
            // Format: "ID: 101 - New York -> Boston (Seats: 5)"
            String item = String.format("ID: %d - %s -> %s (Avail: %d)",
                    bus.getBusId(), bus.getSource(), bus.getDestination(), bus.getAvailableSeats());
            busSelector.addItem(item);
        }
    }
}
