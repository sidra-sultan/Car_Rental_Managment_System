package ui;

import model.Booking;
import service.BookingService;
import service.CarService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewBookingUI extends JFrame {
    private JTable bookingTable;

    public ViewBookingUI() {
        setTitle("View Bookings");
        setSize(600,400);
        setLocationRelativeTo(null);

        bookingTable = new JTable();
        refreshBookingTable();

        add(new JScrollPane(bookingTable));
    }

    public void refreshBookingTable() {
        String[] columns = {"Booking ID","Customer","Car ID","Start Date","End Date"};
        DefaultTableModel model = new DefaultTableModel(columns,0);
        BookingService bs = new BookingService(new CarService());
        for (Booking b: bs.getAllBookings()) {
            model.addRow(new Object[]{b.getBookingId(), b.getCustomerUsername(), b.getCarId(),
                    b.getStartDate(), b.getEndDate()});
        }
        bookingTable.setModel(model);
    }
}
