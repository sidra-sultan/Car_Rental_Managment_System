package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainUI extends JFrame {

    public MainUI() {
        setTitle("Car Rental System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);


        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(0xEAF4FF));


        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        RoundedButton adminBtn = new RoundedButton("Admin Login");
        RoundedButton customerBtn = new RoundedButton("Customer Login");
        RoundedButton registerBtn = new RoundedButton("Register");

        centerPanel.add(adminBtn);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(customerBtn);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(registerBtn);


        mainPanel.add(centerPanel, new GridBagConstraints());

        add(mainPanel);

        adminBtn.addActionListener(e -> {
            new LoginUI("admin").setVisible(true);
            dispose();
        });

        customerBtn.addActionListener(e -> {
            new LoginUI("customer").setVisible(true);
            dispose();
        });

        registerBtn.addActionListener(e -> {
            new RegisterUI().setVisible(true);
            dispose();
        });
    }


    class RoundedButton extends JButton {
        private Color baseColor = new Color(0x1976D2);
        private Color hoverColor = new Color(0x1565C0);
        private boolean hovered = false;

        public RoundedButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 26));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(320, 65));
            setMaximumSize(new Dimension(320, 65));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(hovered ? hoverColor : baseColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

            super.paintComponent(g);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainUI().setVisible(true));
    }
}
