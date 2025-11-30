package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {
    private int bookingId;
    private String customerUsername;
    private int carId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double pricePerDay;

    public Booking(int bookingId, String customerUsername, int carId, LocalDate startDate, LocalDate endDate, double pricePerDay) {
        this.bookingId = bookingId;
        this.customerUsername = customerUsername;
        this.carId = carId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePerDay = pricePerDay;
    }

    // Getters & Setters
    public int getBookingId() { return bookingId; }
    public String getCustomerUsername() { return customerUsername; }
    public int getCarId() { return carId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public double getPricePerDay() { return pricePerDay; }

    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public void setCustomerUsername(String customerUsername) { this.customerUsername = customerUsername; }
    public void setCarId(int carId) { this.carId = carId; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }
}
