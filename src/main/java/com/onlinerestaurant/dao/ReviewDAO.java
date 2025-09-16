package com.onlinerestaurant.dao;

import com.onlinerestaurant.model.Review;
import com.onlinerestaurant.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDAO {
    public void save(Review r) {
        String sql = "INSERT INTO reviews(user_id,dish_id,comment,rating) VALUES (?,?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getDishId());
            ps.setString(3, r.getComment());
            ps.setInt(4, r.getRating());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Review> findByDish(int dishId) {
        List<Review> list = new ArrayList<>();
        String sql = "SELECT * FROM reviews WHERE dish_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dishId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Review r = new Review();
                r.setReviewId(rs.getInt("review_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setDishId(rs.getInt("dish_id"));
                r.setComment(rs.getString("comment"));
                r.setRating(rs.getInt("rating"));
                list.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
