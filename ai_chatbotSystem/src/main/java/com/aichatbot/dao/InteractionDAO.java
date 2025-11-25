package com.aichatbot.dao;

import com.aichatbot.model.Interaction;
import com.aichatbot.util.DBConnectionPool;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InteractionDAO {
    public void save(Interaction interaction) throws SQLException {
        String sql = "INSERT INTO interactions (user_id, query, response, timestamp) VALUES (?,?,?,?)";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            conn.setAutoCommit(false);
            ps.setInt(1, interaction.getUserId());
            ps.setString(2, interaction.getQuery());
            ps.setString(3, interaction.getResponse());
            ps.setTimestamp(4, Timestamp.valueOf(interaction.getTimestamp()));
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    interaction.setId(keys.getInt(1));
                }
            }
            conn.commit();
        } catch (SQLException e) {
            throw e;
        }
    }

    public List<Interaction> findByUserId(int userId) throws SQLException {
        List<Interaction> list = new ArrayList<>();
        String sql = "SELECT * FROM interactions WHERE user_id = ? ORDER BY timestamp DESC";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Interaction i = new Interaction();
                    i.setId(rs.getInt("id"));
                    i.setUserId(rs.getInt("user_id"));
                    i.setQuery(rs.getString("query"));
                    i.setResponse(rs.getString("response"));
                    i.setTimestamp(rs.getTimestamp("timestamp").toLocalDateTime());
                    list.add(i);
                }
            }
        }
        return list;
    }
}
