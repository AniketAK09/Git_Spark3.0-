package com.ak.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConfig {

    static String url = "JDBC:mysql://localhost:3306/bookmymovies";
    static String username = "root";
    static String password = "Aniket@09122000";

    public static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(url,username,password);
    }
}
