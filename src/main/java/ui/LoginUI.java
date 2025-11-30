package ui;

import service.AdminService;
import service.CustomerService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginUI extends JFrame {

    private final String role;

    public LoginUI(String role) {
        this.role = role;

        setTitle(role.substring(0, 1).toUpperCase() + role.substring(1) + " Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(new Color(0xEAF4FF));
        GridBagConstraints gbc = new GridBagConstraints();

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(450, 350));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(5, 5, 5, 5, new Color(0xDCE6F2)),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel title = new JLabel(role.equals("admin") ? "Admin Login" : "Customer Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0x1565C0));

        RoundedTextField usernameField = new RoundedTextField(20);
        RoundedPasswordField passwordField = new RoundedPasswordField(20);

        RoundedButton loginBtn = new RoundedButton("Login");

        GridBagConstraints f = new GridBagConstraints();
        f.insets = new Insets(12, 12, 12, 12);
        f.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        f.gridx = 0; f.gridy = y++; f.gridwidth = 2;
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, f);

        f.gridwidth = 1;

        f.gridx = 0; f.gridy = y;
        card.add(new JLabel("Username:"), f);
        f.gridx = 1;
        card.add(usernameField, f);
        y++;

        f.gridx = 0; f.gridy = y;
        card.add(new JLabel("Password:"), f);
        f.gridx = 1;
        card.add(passwordField, f);
        y++;

        f.gridx = 0; f.gridy = y; f.gridwidth = 2;
        card.add(loginBtn, f);

        gbc.gridx = 0; gbc.gridy = 0;
        main.add(card, gbc);
        add(main);

        loginBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (role.equals("admin")) {
                AdminService service = new AdminService();

                if (!service.usernameExists(username)) {
                    JOptionPane.showMessageDialog(this, "Username not found!");
                    return;
                }
                if (!service.passwordMatches(username, password)) {
                    JOptionPane.showMessageDialog(this, "Incorrect password!");
                    return;
                }

                new AdminDashboardUI().setVisible(true);
                dispose();
                return;
            }

            CustomerService service = new CustomerService();

            if (!service.usernameExists(username)) {
                JOptionPane.showMessageDialog(this, "Username does not exist!");
                return;
            }
            if (!service.passwordMatches(username, password)) {
                JOptionPane.showMessageDialog(this, "Wrong password!");
                return;
            }

            new CustomerDashboardUI(username).setVisible(true);
            dispose();
        });
    }

    class RoundedTextField extends JTextField {
        public RoundedTextField(int size) {
            super(size);
            setFont(new Font("Segoe UI", Font.PLAIN, 16));
            setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        }
    }

    class RoundedPasswordField extends JPasswordField {
        public RoundedPasswordField(int size) {
            super(size);
            setFont(new Font("Segoe UI", Font.PLAIN, 16));
            setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        }
    }

    class RoundedButton extends JButton {
        private Color base = new Color(0x1976D2);
        private Color hover = new Color(0x1565C0);
        private boolean hovering = false;

        public RoundedButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 20));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hovering = true;
                    repaint();
                }
                public void mouseExited(MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(hovering ? hover : base);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            super.paintComponent(g);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginUI("customer").setVisible(true));
    }
}
