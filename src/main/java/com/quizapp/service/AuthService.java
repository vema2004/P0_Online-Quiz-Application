
package com.quizapp.service;

import com.quizapp.dao.UserDAO;
import com.quizapp.dao.impl.UserDAOImpl;
import com.quizapp.model.User;

public class AuthService {
    private final UserDAO userDAO = new UserDAOImpl();

    public User login(String username, String password) {
        try {
            User u = userDAO.findByUsername(username);
            if (u != null && u.getPassword().equals(password)) return u;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public User register(String username, String password) {
        try {
            User existing = userDAO.findByUsername(username);
            if (existing != null) throw new IllegalArgumentException("Username already taken");
            User u = new User(username, password, "USER");
            return userDAO.create(u);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
