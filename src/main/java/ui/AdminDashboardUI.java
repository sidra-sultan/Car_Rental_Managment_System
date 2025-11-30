package ui;

import service.CarService;
import model.Car;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminDashboardUI extends JFrame {

    private JButton addCarBtn, deleteCarBtn, backBtn;
    private JTable carTable;
    private DefaultTableModel tableModel;
    private CarService carService = new CarService();

    public AdminDashboardUI() {
        setTitle("Admin Dashboard - Car Rental System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        addCarBtn = createRoundedButton("Add Car");
        deleteCarBtn = createRoundedButton("Delete Car");
        backBtn = createRoundedButton("Back");

        topPanel.add(addCarBtn);
        topPanel.add(deleteCarBtn);
        topPanel.add(backBtn);

        add(topPanel, BorderLayout.NORTH);


        String[] columns = {"ID", "Brand", "Model", "Price/Day", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        carTable = new JTable(tableModel);
        carTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(carTable);
        add(scrollPane, BorderLayout.CENTER);

        refreshCarTable();


        addCarBtn.addActionListener(e -> new AddCarUI(this, carService).setVisible(true));

        deleteCarBtn.addActionListener(e -> {
            int selectedRow = carTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Select a car to delete!");
                return;
            }
            int carId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean deleted = carService.deleteCar(carId);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Car deleted successfully!");
                refreshCarTable();
            } else {
                JOptionPane.showMessageDialog(this, "Car not found!");
            }
        });

        backBtn.addActionListener(e -> {
            new MainUI().setVisible(true);
            dispose();
        });
    }


    public void refreshCarTable() {
        tableModel.setRowCount(0);
        List<Car> cars = carService.getAllCars();
        for (Car c : cars) {
            tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getBrand(),
                    c.getModel(),
                    c.getPricePerDay(),
                    c.isAvailable() ? "Available" : "Rented"
            });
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
        SwingUtilities.invokeLater(() -> new AdminDashboardUI().setVisible(true));
    }
}
