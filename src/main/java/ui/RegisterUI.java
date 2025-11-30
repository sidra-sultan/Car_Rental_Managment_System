package ui;

import model.Customer;
import service.CustomerService;
import util.Validator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegisterUI extends JFrame {

    public RegisterUI() {
        setTitle("Customer Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);


        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(0xEAF4FF));  // soft pastel blue
        GridBagConstraints gbc = new GridBagConstraints();


        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(500, 480));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xD0D0D0), 2, true),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));


        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(5, 5, 5, 5, new Color(0xDCE6F2)),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));


        JLabel title = new JLabel("Register Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0x1565C0));


        RoundedTextField nameField = new RoundedTextField(20);
        RoundedTextField emailField = new RoundedTextField(20);
        RoundedTextField usernameField = new RoundedTextField(20);
        RoundedPasswordField passwordField = new RoundedPasswordField(20);
        RoundedTextField phoneField = new RoundedTextField(20);

        RoundedButton registerBtn = new RoundedButton("Register");

        GridBagConstraints f = new GridBagConstraints();
        f.insets = new Insets(12, 10, 12, 10);
        f.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        f.gridx = 0; f.gridy = y++; f.gridwidth = 2;
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, f);

        f.gridwidth = 1;

        f.gridx = 0; f.gridy = y;
        card.add(new JLabel("Name:"), f);
        f.gridx = 1;
        card.add(nameField, f);
        y++;

        f.gridx = 0; f.gridy = y;
        card.add(new JLabel("Email:"), f);
        f.gridx = 1;
        card.add(emailField, f);
        y++;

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

        f.gridx = 0; f.gridy = y;
        card.add(new JLabel("Phone:"), f);
        f.gridx = 1;
        card.add(phoneField, f);
        y++;

        f.gridx = 0; f.gridy = y; f.gridwidth = 2;
        card.add(registerBtn, f);

        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(card, gbc);

        add(mainPanel);


        registerBtn.addActionListener((ActionEvent e) -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String phone = phoneField.getText().trim();

            if (!Validator.isNotEmpty(name) || !Validator.isNotEmpty(email) ||
                    !Validator.isNotEmpty(username) || !Validator.isNotEmpty(password) ||
                    !Validator.isNotEmpty(phone)) {

                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            if (!Validator.isValidEmail(email)) {
                JOptionPane.showMessageDialog(this, "Invalid email format!");
                return;
            }

            if (!Validator.isValidPhone(phone)) {
                JOptionPane.showMessageDialog(this, "Invalid phone number!");
                return;
            }

            CustomerService cs = new CustomerService();
            if (cs.findByUsername(username) != null) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
                return;
            }

            cs.registerCustomer(new Customer(name, username, password, email, phone));
            JOptionPane.showMessageDialog(this, "Registration successful!");
            new LoginUI("customer").setVisible(true);
            dispose();
        });
    }


    class RoundedTextField extends JTextField {
        public RoundedTextField(int size) {
            super(size);
            setFont(new Font("Segoe UI", Font.PLAIN, 16));
            setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        }
    }

    class RoundedPasswordField extends JPasswordField {
        public RoundedPasswordField(int size) {
            super(size);
            setFont(new Font("Segoe UI", Font.PLAIN, 16));
            setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        }
    }


    class RoundedButton extends JButton {
        private Color baseColor = new Color(0x1976D2);
        private Color hoverColor = new Color(0x1565C0);
        private boolean hovered = false;

        public RoundedButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 20));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(200, 50));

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
        SwingUtilities.invokeLater(() -> new RegisterUI().setVisible(true));
    }
}
