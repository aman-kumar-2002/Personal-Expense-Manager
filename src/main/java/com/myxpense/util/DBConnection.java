package com.myxpense.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database Connection Utility Class
 * IMPORTANT: Update DB_USER and DB_PASSWORD with your MySQL credentials
 */
public class DBConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/myxpense?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";        // TODO: Update with your MySQL username
    private static final String DB_PASSWORD = "root";    // TODO: Update with your MySQL password
    
    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection failed. Check your database configuration.");
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

