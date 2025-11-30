package service;

import model.Customer;
import java.util.List;

public class CustomerService {
    private List<Customer> customers;
    private final String fileName = "customers.dat";

    public CustomerService() {
        customers = FileManager.loadData(fileName);
    }

    public boolean registerCustomer(Customer customer) {
        if (findByUsername(customer.getUsername()) != null) return false;
        customers.add(customer);
        FileManager.saveData(customers, fileName);
        return true;
    }

    public Customer findByUsername(String username) {
        return customers.stream()
                .filter(c -> c.getUsername().equals(username))
                .findFirst().orElse(null);
    }

    // NEW: check if username exists
    public boolean usernameExists(String username) {
        return customers.stream()
                .anyMatch(c -> c.getUsername().equals(username));
    }

    // NEW: check if password matches for that username
    public boolean passwordMatches(String username, String password) {
        return customers.stream()
                .anyMatch(c -> c.getUsername().equals(username)
                        && c.getPassword().equals(password));
    }

    public boolean login(String username, String password) {
        Customer c = findByUsername(username);
        return c != null && c.getPassword().equals(password);
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }
}
