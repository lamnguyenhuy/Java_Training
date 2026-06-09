package com.example.todo.util;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DBConnectionTest {

    @AfterEach
    void clearDatabaseProperties() {
        System.clearProperty("todo.db.url");
        System.clearProperty("todo.db.username");
        System.clearProperty("todo.db.password");
    }

    @Test
    void registersPostgresDriverBeforeOpeningConnection() throws SQLException {
        deregisterPostgresDrivers();
        System.setProperty("todo.db.url", "jdbc:postgresql://localhost:1/todo_db");
        System.setProperty("todo.db.username", "postgres");
        System.setProperty("todo.db.password", "postgres");

        SQLException exception = assertThrows(SQLException.class, DBConnection::getConnection);

        assertFalse(exception.getMessage().contains("No suitable driver"));
    }

    private static void deregisterPostgresDrivers() throws SQLException {
        List<Driver> drivers = Collections.list(DriverManager.getDrivers());
        for (Driver driver : new ArrayList<>(drivers)) {
            if (driver.getClass().getName().startsWith("org.postgresql.")) {
                DriverManager.deregisterDriver(driver);
            }
        }
    }
}
