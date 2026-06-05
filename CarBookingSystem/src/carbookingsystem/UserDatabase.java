/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package carbookingsystem;

import java.util.HashMap;
import java.util.Map;

// UserDatabase class with overloaded addUser method
public class UserDatabase {
    
    private Map<String, User> users;

    public UserDatabase() {
        users = new HashMap<>();
    }

    public boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) {
            return false; 
        }
        users.put(user.getUsername(), user);
        return true;
    }

    // Overloaded method to add user with role specified
    public boolean addUser(String username, String password, String role) {
        User newUser = new User(username, password, role);
        return addUser(newUser);
    }

    public boolean validateUser(String username, String password) {
        if (!users.containsKey(username)) {
            return false;
        }
        User user = users.get(username);
        return user.getPassword().equals(password);
    }

    public User getUser(String username) {
        return users.get(username);
    }
}