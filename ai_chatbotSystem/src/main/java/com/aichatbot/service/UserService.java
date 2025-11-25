package com.aichatbot.service;

import com.aichatbot.dao.UserDAO;
import com.aichatbot.model.User;
import com.aichatbot.util.PasswordUtil;

import java.sql.SQLException;

public class UserService {
    private final UserDAO userDAO = new UserDAO();

    public User login(String email, String password) throws SQLException {
        User user = userDAO.findByEmail(email);
        if (user != null && PasswordUtil.verify(password, user.getPasswordHash())) {
            return user;
        }
        return null;
    }

    public void register(User user) throws SQLException {
        // Password should already be hashed by caller or we hash here
        if (user.getPasswordHash() == null) {
            throw new IllegalArgumentException("Password hash is required");
        }
        userDAO.create(user);
    }
}
