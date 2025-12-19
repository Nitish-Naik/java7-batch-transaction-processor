package com.enterprise.batch.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;


public class DBConnectionUtil {
    

    private static String url;
    private static String username;
    private static String password;

    static {
        try {
            Properties properties = new Properties();
            InputStream inputStream = DBConnectionUtil.class.getClassLoader().getResourceAsStream("db.properties");
            properties.load(inputStream);
            url = properties.getProperty("db.url");
            username = properties.getProperty("db.username");
            password = properties.getProperty("db.password");

            Class.forName("org.postgresql.Driver");
        } catch (Exception e) {
            throw new Exception("Failed to load DB config", e);
            // e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, username, password);
    }
}   



// **************** Interview points: *****************

// Externalized config

// Explicit driver loading (common in Java 7)

// Centralized connection logic