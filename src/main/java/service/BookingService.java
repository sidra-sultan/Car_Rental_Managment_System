package service;

import model.Booking;
import model.Car;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class BookingService {
    private List<Booking> bookings;
    private final String fileName = "bookings.dat";
    private final CarService carService;

    public BookingService(CarService carService) {
        bookings = FileManager.loadData(fileName);
        this.carService = carService;
    }

    public void bookCar(Booking booking) {
        bookings.add(booking);
        Car car = carService.findById(booking.getCarId());
        if (car != null) {
            car.setAvailable(false);
            carService.updateCar(car);
        }
        FileManager.saveData(bookings, fileName);
    }

    public void cancelBooking(int bookingId) {
        Booking booking = bookings.stream()
                .filter(b -> b.getBookingId() == bookingId)
                .findFirst().orElse(null);
        if (booking != null) {
            Car car = carService.findById(booking.getCarId());
            if (car != null) car.setAvailable(true);
            carService.updateCar(car);
            bookings.remove(booking);
            FileManager.saveData(bookings, fileName);
        }
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> getBookingsByCustomer(String username) {
        return bookings.stream()
                .filter(b -> b.getCustomerUsername().equals(username))
                .collect(Collectors.toList());
    }
}
