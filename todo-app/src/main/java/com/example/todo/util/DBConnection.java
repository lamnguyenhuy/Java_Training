package com.example.todo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String DEFAULT_URL = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String DEFAULT_USERNAME = "postgres";
    private static final String DEFAULT_PASSWORD = "postgres";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        loadPostgresDriver();
        String url = getSetting("todo.db.url", DEFAULT_URL, "TODO_DB_URL", "DB_URL");
        String username = getSetting("todo.db.username", DEFAULT_USERNAME, "TODO_DB_USERNAME", "DB_USERNAME");
        String password = getSetting("todo.db.password", DEFAULT_PASSWORD, "TODO_DB_PASSWORD", "DB_PASSWORD");
        return DriverManager.getConnection(url, username, password);
    }

    private static void loadPostgresDriver() throws SQLException {
        try {
            DriverManager.getDriver("jdbc:postgresql://localhost/");
        } catch (SQLException exception) {
            DriverManager.registerDriver(new org.postgresql.Driver());
        }
    }

    private static String getSetting(String propertyName, String defaultValue, String... environmentNames) {
        String propertyValue = System.getProperty(propertyName);
        if (hasText(propertyValue)) {
            return propertyValue;
        }

        for (String environmentName : environmentNames) {
            String environmentValue = System.getenv(environmentName);
            if (hasText(environmentValue)) {
                return environmentValue;
            }
        }

        return defaultValue;
    }

    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
