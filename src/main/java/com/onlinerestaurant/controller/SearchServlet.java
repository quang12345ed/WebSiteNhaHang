package com.onlinerestaurant.controller;

import com.onlinerestaurant.dao.DishDAO;
import com.onlinerestaurant.model.Dish;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    private final DishDAO dishDAO = new DishDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("q");
        List<Dish> dishes = dishDAO.findAll(); // chưa có search nâng cao
        req.setAttribute("dishes", dishes);
        RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
        rd.forward(req, resp);
    }
}
