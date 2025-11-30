package ui;

import service.CarService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DeleteCarUI extends JFrame {
    private AdminDashboardUI parent;
    private int carId; // selected car ID

    public DeleteCarUI(AdminDashboardUI parent, int carId) {
        this.parent = parent;
        this.carId = carId;

        setTitle("Delete Car");
        setSize(300, 150);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(0xF5F5F5));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel confirmLabel = new JLabel("Are you sure you want to delete this car?");
        confirmLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton deleteBtn = createRoundedButton("Delete");
        JButton cancelBtn = createRoundedButton("Cancel");


        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(confirmLabel, gbc);


        gbc.gridy = 1; gbc.anchor = GridBagConstraints.CENTER;
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(deleteBtn);
        btnPanel.add(cancelBtn);
        mainPanel.add(btnPanel, gbc);

        add(mainPanel);


        deleteBtn.addActionListener((ActionEvent e) -> {
            boolean deleted = new CarService().deleteCar(carId);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Car deleted successfully!");
                if (parent != null) parent.refreshCarTable();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete the car!");
            }
        });

        cancelBtn.addActionListener(e -> dispose());
    }


    private JButton createRoundedButton(String text) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(text.equals("Delete") ? new Color(0xD32F2F) : new Color(0x1976D2));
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
        btn.setPreferredSize(new Dimension(100, 35));
        return btn;
    }
}
