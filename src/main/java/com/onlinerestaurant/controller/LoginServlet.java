package com.onlinerestaurant.controller;

import com.onlinerestaurant.dao.UserDAO;
import com.onlinerestaurant.model.User;
import com.onlinerestaurant.utils.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userDAO.findByUsername(username);

        if (user != null && PasswordUtil.verifyPassword(password, user.getPassword())) {
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", user);
            response.sendRedirect("index.jsp");  // chuyển đến trang chủ
        } else {
            request.getSession().setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            response.sendRedirect("login.jsp");
        }
    }
}
