package com.onlinerestaurant.dao;

import com.onlinerestaurant.model.Reservation;
import com.onlinerestaurant.utils.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {
    public void save(Reservation r) {
        String sql = "INSERT INTO reservations(user_id,datetime,people) VALUES (?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getUserId());
            ps.setTimestamp(2, Timestamp.valueOf(r.getDateTime()));
            ps.setInt(3, r.getPeople());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Reservation> findByUser(int userId) {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT * FROM reservations WHERE user_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setUserId(rs.getInt("user_id"));
                r.setDateTime(rs.getTimestamp("datetime").toLocalDateTime());
                r.setPeople(rs.getInt("people"));
                list.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
