package com.onlinerestaurant.service;

import com.onlinerestaurant.dao.DishDAO;
import com.onlinerestaurant.model.Dish;

import java.util.List;

public class DishService {
    private final DishDAO dishDAO = new DishDAO();

    public void addDish(String name, String desc, double price) {
        Dish d = new Dish();
        d.setName(name);
        d.setDescription(desc);
        d.setPrice(price);
        dishDAO.save(d);
    }

    public List<Dish> getAllDishes() {
        return dishDAO.findAll();
    }
}
