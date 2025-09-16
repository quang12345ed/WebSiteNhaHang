package com.onlinerestaurant.controller;

import com.onlinerestaurant.service.DishService;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/dish")
public class DishServlet extends HttpServlet {
    private final DishService dishService = new DishService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String desc = req.getParameter("description");
        double price = Double.parseDouble(req.getParameter("price"));

        dishService.addDish(name, desc, price);
        resp.sendRedirect("index.jsp?msg=DishAdded");
    }
}
