package com.aichatbot.dao;

import com.aichatbot.model.ChatbotConfig;
import com.aichatbot.util.DBConnectionPool;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class ConfigDAO {
    public void set(String key, String value) throws SQLException {
        String sql = "INSERT INTO chatbot_config (`key`, `value`) VALUES (?,?) ON DUPLICATE KEY UPDATE `value` = VALUES(`value`)";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, key);
            ps.setString(2, value);
            ps.executeUpdate();
        }
    }

    public String get(String key) throws SQLException {
        String sql = "SELECT `value` FROM chatbot_config WHERE `key` = ?";
        try (Connection conn = DBConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, key);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("value");
                }
            }
        }
        return null;
    }

    public Map<String, String> getAll() throws SQLException {
        Map<String, String> map = new HashMap<>();
        String sql = "SELECT `key`, `value` FROM chatbot_config";
        try (Connection conn = DBConnectionPool.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getString("key"), rs.getString("value"));
            }
        }
        return map;
    }
}
