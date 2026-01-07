package com.codegnan.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    private static final String URL =
    		"jdbc:mysql://localhost:3306/jfs44";
    private static final String USER = "root";
    private static final String PASSWORD = "sathish";

    public static Connection getConnection()
            throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
