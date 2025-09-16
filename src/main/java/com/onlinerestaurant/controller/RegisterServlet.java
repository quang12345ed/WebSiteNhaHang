package com.onlinerestaurant.controller;

import com.onlinerestaurant.dao.UserDAO;
import com.onlinerestaurant.model.User;
import com.onlinerestaurant.utils.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = "customer";  // mặc định role là customer

        if (userDAO.findByUsername(username) != null) {
            // đã tồn tại
            request.getSession().setAttribute("error", "Tên đăng nhập đã tồn tại!");
            response.sendRedirect("register.jsp");
            return;
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(PasswordUtil.hashPassword(password));
        newUser.setRole(role);
        newUser.setApproved(true);

        if (userDAO.save(newUser)) {
            request.getSession().setAttribute("message", "Đăng ký thành công! Vui lòng đăng nhập.");
            response.sendRedirect("login.jsp");
        } else {
            request.getSession().setAttribute("error", "Đăng ký thất bại, thử lại.");
            response.sendRedirect("register.jsp");
        }
    }
}
