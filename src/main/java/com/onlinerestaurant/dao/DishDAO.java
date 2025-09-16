package com.onlinerestaurant.dao;

import com.onlinerestaurant.model.Dish;
import com.onlinerestaurant.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DishDAO {
    public void save(Dish dish) {
        String sql = "INSERT INTO dishes(name,description,price) VALUES (?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dish.getName());
            ps.setString(2, dish.getDescription());
            ps.setDouble(3, dish.getPrice());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Dish> findAll() {
        List<Dish> list = new ArrayList<>();
        String sql = "SELECT * FROM dishes";
        try (Connection conn = DBConnect.getConnection();
             Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Dish d = new Dish();
                d.setDishId(rs.getInt("dish_id"));
                d.setName(rs.getString("name"));
                d.setDescription(rs.getString("description"));
                d.setPrice(rs.getDouble("price"));
                list.add(d);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
