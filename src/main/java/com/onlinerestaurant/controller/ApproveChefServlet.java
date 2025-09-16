package com.onlinerestaurant.controller;

import com.onlinerestaurant.dao.UserDAO;
import com.onlinerestaurant.model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/approveChef")
public class ApproveChefServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int userId = Integer.parseInt(req.getParameter("userId"));
        User u = userDAO.findById(userId);
        if (u != null && "chef".equals(u.getRole())) {
            u.setApproved(true);
            userDAO.update(u);
        }
        resp.sendRedirect("index.jsp?msg=ChefApproved");
    }
}
