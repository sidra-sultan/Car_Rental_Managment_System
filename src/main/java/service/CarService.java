package service;

import model.Car;
import service.FileManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CarService {
    private static List<Car> cars;
    private static final String fileName = "cars.dat";

    public CarService() {
        cars = FileManager.loadData(fileName);
        if (cars == null) cars = new ArrayList<>();
    }


    public int getNextId() {
        int id = 1;
        for (Car c : cars) {
            if (c.getId() >= id) id = c.getId() + 1;
        }
        return id;
    }

    public void addCar(Car car) {
        cars.add(car);
        FileManager.saveData(cars, fileName);
    }

    public void updateCar(Car updatedCar) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getId() == updatedCar.getId()) {
                cars.set(i, updatedCar);
                FileManager.saveData(cars, fileName);
                break;
            }
        }
    }

    public boolean deleteCar(int id) {
        Iterator<Car> iterator = cars.iterator();
        boolean deleted = false;

        while (iterator.hasNext()) {
            Car c = iterator.next();
            if (c.getId() == id) {
                iterator.remove();
                deleted = true;
                break;
            }
        }

        if (deleted) FileManager.saveData(cars, fileName);
        return deleted;
    }

    public List<Car> getAllCars() {
        return cars;
    }

    public Car findById(int id) {
        return cars.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }
}
