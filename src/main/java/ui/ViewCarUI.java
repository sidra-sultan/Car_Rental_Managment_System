package ui;

import service.CarService;
import model.Car;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewCarUI extends JFrame {
    private CarService carService = new CarService(); // instance

    public ViewCarUI(JFrame parent) {
        setTitle("View All Cars");
        setSize(600,400);
        setLocationRelativeTo(parent);

        String[] columns = {"ID","Brand","Model","Price","Status"};
        DefaultTableModel model = new DefaultTableModel(columns,0);
        JTable table = new JTable(model);

        List<Car> cars = carService.getAllCars(); // use instance
        for(Car c : cars) {
            model.addRow(new Object[]{
                    c.getId(), c.getBrand(), c.getModel(),
                    c.getPricePerDay(), c.isAvailable() ? "Available" : "Rented"
            });
        }

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });
        add(closeBtn, BorderLayout.SOUTH);
    }
}
