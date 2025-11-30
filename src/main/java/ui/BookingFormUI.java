package ui;

import model.Booking;
import model.Car;
import service.BookingService;
import service.CarService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class BookingFormUI extends JFrame {

    private String username;
    private CustomerDashboardUI parent;
    private CarService carService = new CarService();
    private BookingService bookingService = new BookingService(carService);

    public BookingFormUI(String username, CustomerDashboardUI parent) {
        this.username = username;
        this.parent = parent;

        setTitle("Book Cars");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        GridBagConstraints gbc = new GridBagConstraints();
        setLayout(new GridBagLayout());

        // Rounded card panel
        JPanel card = new RoundedPanel(30);
        card.setLayout(new GridBagLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Components ---
        JLabel selectCarLabel = new JLabel("Select Cars:");
        DefaultListModel<Car> carListModel = new DefaultListModel<>();
        List<Car> cars = carService.getAllCars();
        for (Car c : cars) {
            if (c.isAvailable()) carListModel.addElement(c);
        }
        JList<Car> carList = new JList<>(carListModel);
        carList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane carScroll = new JScrollPane(carList);
        carScroll.setPreferredSize(new Dimension(300, 120));

        JLabel startLabel = new JLabel("Start Date (YYYY-MM-DD):");
        JTextField startField = new JTextField(15);
        JLabel endLabel = new JLabel("End Date (YYYY-MM-DD):");
        JTextField endField = new JTextField(15);

        JLabel totalLabel = new JLabel("Total Price: $0.0");
        JButton bookBtn = createRoundedButton("Book Now");

        // --- Layout ---
        gbc.gridx = 0; gbc.gridy = 0; card.add(selectCarLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; card.add(carScroll, gbc);
        gbc.gridx = 0; gbc.gridy = 1; card.add(startLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; card.add(startField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; card.add(endLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2; card.add(endField, gbc);
        gbc.gridx = 0; gbc.gridy = 3; card.add(totalLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 3; card.add(bookBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 1; gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        add(card, gbc);

        // --- Calculate total dynamically ---
        carList.addListSelectionListener(e -> {
            try {
                LocalDate start = LocalDate.parse(startField.getText().trim());
                LocalDate end = LocalDate.parse(endField.getText().trim());
                int days = (int) (end.toEpochDay() - start.toEpochDay() + 1);
                double total = 0;
                for (Car c : carList.getSelectedValuesList()) total += c.getPricePerDay() * days;
                totalLabel.setText("Total Price: $" + total);
            } catch (Exception ex) {
                totalLabel.setText("Total Price: $0.0");
            }
        });

        // --- Book button action ---
        bookBtn.addActionListener((ActionEvent e) -> {
            List<Car> selectedCars = carList.getSelectedValuesList();
            if (selectedCars.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select at least one car!");
                return;
            }
            try {
                LocalDate start = LocalDate.parse(startField.getText().trim());
                LocalDate end = LocalDate.parse(endField.getText().trim());
                LocalDate today = LocalDate.now();

                if (start.isBefore(today)) {
                    JOptionPane.showMessageDialog(this, "Start date cannot be in the past!");
                    return;
                }
                if (end.isBefore(start)) {
                    JOptionPane.showMessageDialog(this, "End date cannot be before start date!");
                    return;
                }

                // Book each car
                for (Car car : selectedCars) {
                    int bookingId = (int) (Math.random() * 10000);
                    Booking booking = new Booking(
                            bookingId,
                            username,
                            car.getId(),
                            start,
                            end,
                            car.getPricePerDay()
                    );
                    bookingService.bookCar(booking);
                }

                JOptionPane.showMessageDialog(this, "Cars booked successfully!");
                parent.refreshBookingTable();
                dispose();

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format! Use YYYY-MM-DD");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    // --- Rounded Button ---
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // --- Rounded Panel ---
    class RoundedPanel extends JPanel {
        private int radius;
        public RoundedPanel(int radius) {
            this.radius = radius;
            setOpaque(false);
        }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        }
    }
}
