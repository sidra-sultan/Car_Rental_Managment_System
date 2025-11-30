package ui;

import model.Car;
import service.CarService;

import javax.swing.*;
import java.awt.*;

public class AddCarUI extends JFrame {

    private JTextField brandField, modelField, priceField;
    private AdminDashboardUI parent;
    private CarService carService;

    public AddCarUI(AdminDashboardUI parent, CarService carService) {
        this.parent = parent;
        this.carService = carService;

        setTitle("Add New Car");
        setSize(450, 350);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(0xF5F5F5));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        brandField = new JTextField(20);
        modelField = new JTextField(20);
        priceField = new JTextField(20);

        JLabel brandLabel = new JLabel("Brand:");
        JLabel modelLabel = new JLabel("Model:");
        JLabel priceLabel = new JLabel("Price per Day:");

        JButton addBtn = createRoundedButton("Add Car");
        JButton cancelBtn = createRoundedButton("Cancel");

        // Row 0 - Brand
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(brandLabel, gbc);
        gbc.gridx = 1;
        mainPanel.add(brandField, gbc);

        // Row 1 - Model
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(modelLabel, gbc);
        gbc.gridx = 1;
        mainPanel.add(modelField, gbc);

        // Row 2 - Price
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(priceLabel, gbc);
        gbc.gridx = 1;
        mainPanel.add(priceField, gbc);

        // Row 3 - Buttons
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(addBtn);
        btnPanel.add(cancelBtn);
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);

        // -------- BUTTON ACTIONS --------
        addBtn.addActionListener(e -> {
            String brand = brandField.getText().trim();
            String model = modelField.getText().trim();
            String priceText = priceField.getText().trim();

            if (brand.isEmpty() || model.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            try {
                double price = Double.parseDouble(priceText);

                // Use CarService to generate unique ID
                int id = carService.getNextId();

                Car car = new Car(id, brand, model, price, true);
                carService.addCar(car);
                JOptionPane.showMessageDialog(this, "Car added successfully!");

                if (parent != null) parent.refreshCarTable();
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid price format!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding car: " + ex.getMessage());
            }
        });

        cancelBtn.addActionListener(e -> dispose());
    }

    // --------- ROUNDED BUTTON ----------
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
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 40));
        return btn;
    }
}
