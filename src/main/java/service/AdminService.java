package service;

import model.Admin;
import java.util.List;

public class AdminService {
    private List<Admin> admins;
    private final String fileName = "admins.dat";

    public AdminService() {
        admins = FileManager.loadData(fileName);

        if (admins.isEmpty()) {
            Admin defaultAdmin = new Admin("Default Admin", "admin", "admin123", "admin@carrent.com", "0000000000");
            admins.add(defaultAdmin);
            FileManager.saveData(admins, fileName);
        }
    }


    public boolean usernameExists(String username) {
        return admins.stream()
                .anyMatch(a -> a.getUsername().equals(username));
    }


    public boolean passwordMatches(String username, String password) {
        return admins.stream()
                .anyMatch(a -> a.getUsername().equals(username) && a.getPassword().equals(password));
    }


    public boolean login(String username, String password) {
        return admins.stream()
                .anyMatch(a -> a.getUsername().equals(username) && a.getPassword().equals(password));
    }

    public List<Admin> getAllAdmins() {
        return admins;
    }
}
