package com.aichatbot.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionPool {
    private static final HikariDataSource ds;

    static {
        HikariConfig cfg = new HikariConfig();
        // TODO: Update these credentials as needed
        cfg.setJdbcUrl("jdbc:mysql://localhost:3306/ai_chatbot?useSSL=false&serverTimezone=UTC");
        cfg.setUsername("root");
        cfg.setPassword("password");
        cfg.addDataSourceProperty("cachePrepStmts", "true");
        cfg.addDataSourceProperty("prepStmtCacheSize", "250");
        cfg.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        ds = new HikariDataSource(cfg);
    }

    private DBConnectionPool() {}

    public static Connection getConnection() throws SQLException {
        return ds.getConnection();
    }
}
