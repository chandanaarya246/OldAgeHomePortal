
package com.oldage.portal.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/old_age_home_portal";

    private static final String USER = "root";

    public static Connection getConnection() throws SQLException {

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new SQLException(
                "Database password is missing. "
                + "Please configure the DB_PASSWORD environment variable."
            );
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "MySQL JDBC Driver not found!", e
            );
        }

        return DriverManager.getConnection(
            URL, USER, password
        );
    }
}
