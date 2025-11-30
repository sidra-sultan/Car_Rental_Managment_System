package ui;

import model.Booking;
import service.BookingService;
import service.CarService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class CustomerDashboardUI extends JFrame {

    private String username;

    private JButton bookBtn, cancelBtn, logoutBtn;
    private JTable bookingTable;
    private DefaultTableModel tableModel;

    private CarService carService = new CarService();
    private BookingService bookingService = new BookingService(carService);

    public CustomerDashboardUI(String username) {
        this.username = username;

        setTitle("Customer Dashboard - Car Rental System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        bookBtn = createRoundedButton("Book Car");
        cancelBtn = createRoundedButton("Cancel Booking");
        logoutBtn = createRoundedButton("Logout");

        topPanel.add(bookBtn);
        topPanel.add(cancelBtn);
        topPanel.add(logoutBtn);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Booking ID", "Car ID", "Start Date", "End Date", "Price/Day", "Days", "Total Price"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);
        bookingTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(bookingTable);
        add(scrollPane, BorderLayout.CENTER);

        refreshBookingTable();

        bookBtn.addActionListener((ActionEvent e) -> new BookingFormUI(username, this).setVisible(true));
        cancelBtn.addActionListener((ActionEvent e) -> cancelBooking());
        logoutBtn.addActionListener((ActionEvent e) -> {
            new MainUI().setVisible(true);
            dispose();
        });
    }

    public void refreshBookingTable() {
        tableModel.setRowCount(0);
        List<Booking> bookings = bookingService.getBookingsByCustomer(username);

        for (Booking b : bookings) {
            long days = ChronoUnit.DAYS.between(b.getStartDate(), b.getEndDate()) + 1;
            double totalPrice = b.getPricePerDay() * days;

            tableModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getCarId(),
                    b.getStartDate(),
                    b.getEndDate(),
                    b.getPricePerDay(),
                    days,
                    totalPrice
            });
        }
    }

    private void cancelBooking() {
        String idStr = JOptionPane.showInputDialog(this, "Enter Booking ID to cancel:");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                bookingService.cancelBooking(id);
                JOptionPane.showMessageDialog(this, "Booking cancelled!");
                refreshBookingTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        }
    }

    private JButton createRoundedButton(String text) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0x1976D2));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                super.paintComponent(g);
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 40));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CustomerDashboardUI("Sidra").setVisible(true));
    }
}
