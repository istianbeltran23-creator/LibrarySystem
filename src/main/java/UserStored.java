/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
import java.util.ArrayList;

public class UserStored {

    public static ArrayList<User> users = new ArrayList<>();

    // Add user
    public static void addUser(User user) {
        users.add(user);
    }

    // Find user (for login)
    public static User findUser(String username, String password, String role) {
        for (User u : users) {
            if (u.getUsername().equals(username) &&
                u.getPassword().equals(password) &&
                u.getRole().equalsIgnoreCase(role)) {
                return u;
            }
        }
        return null;
    }
}