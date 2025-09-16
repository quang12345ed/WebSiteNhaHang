package com.onlinerestaurant.service;

import com.onlinerestaurant.dao.UserDAO;
import com.onlinerestaurant.model.User;
import com.onlinerestaurant.utils.PasswordUtil;

public class UserService {
    private final UserDAO userDAO = new UserDAO();

    public boolean register(String username, String password, String role) {
        if (userDAO.findByUsername(username) != null) return false;
        User u = new User();
        u.setUsername(username);
        u.setPassword(PasswordUtil.hashPassword(password));
        u.setRole(role);
        u.setApproved("chef".equals(role) ? false : true);
        userDAO.save(u);
        return true;
    }

    public User login(String username, String password) {
        User u = userDAO.findByUsername(username);
        if (u != null && u.getPassword().equals(PasswordUtil.hashPassword(password))) {
            if (!u.isApproved() && "chef".equals(u.getRole())) return null;
            return u;
        }
        return null;
    }
}
