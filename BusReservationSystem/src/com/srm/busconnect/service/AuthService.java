package com.srm.busconnect.service;

import com.srm.busconnect.model.User;
import java.util.Optional;

public class AuthService {
    private DataStore dataStore = DataStore.getInstance();
    private static User currentUser;

    public User login(String emailOrMobile, String password) {
        Optional<User> user = dataStore.getUsers().stream()
                .filter(u -> (u.getEmail().equalsIgnoreCase(emailOrMobile) || u.getMobile().equals(emailOrMobile))
                        && u.getPassword().equals(password))
                .findFirst();

        if (user.isPresent()) {
            currentUser = user.get();
            return currentUser;
        }
        return null;
    }

    public boolean signUp(String fullName, String mobile, String email, String password) {
        // Check for duplicate
        boolean exists = dataStore.getUsers().stream()
                .anyMatch(u -> u.getMobile().equals(mobile) || u.getEmail().equalsIgnoreCase(email));

        if (exists) {
            return false;
        }

        User newUser = new User(email, mobile, fullName, password);
        dataStore.getUsers().add(newUser);
        return true;
    }

    public void logout() {
        currentUser = null;
    }

    public static User getCurrentUser() {
        return currentUser;
    }
}
