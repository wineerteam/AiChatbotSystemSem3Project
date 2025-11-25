package com.aichatbot.dao;

import com.aichatbot.model.Feedback;
import com.aichatbot.util.DBConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAO {
    public void save(Feedback feedback) throws SQLException {
        String sql = "INSERT INTO feedback (user_id, rating, message) VALUES (?,?,?)";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            conn.setAutoCommit(false);
            ps.setInt(1, feedback.getUserId());
            ps.setInt(2, feedback.getRating());
            ps.setString(3, feedback.getMessage());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    feedback.setId(keys.getInt(1));
                }
            }
            conn.commit();
        }
    }

    public List<Feedback> findByUserId(int userId) throws SQLException {
        List<Feedback> list = new ArrayList<>();
        String sql = "SELECT * FROM feedback WHERE user_id = ? ORDER BY created_at DESC";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Feedback f = new Feedback();
                    f.setId(rs.getInt("id"));
                    f.setUserId(rs.getInt("user_id"));
                    f.setRating(rs.getInt("rating"));
                    f.setMessage(rs.getString("message"));
                    list.add(f);
                }
            }
        }
        return list;
    }
}
