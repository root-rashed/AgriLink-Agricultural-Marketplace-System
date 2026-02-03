package com.example.agrilink.utils;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConnectionSingleton{
    private static String DB_HOST = "localhost";
    private static String DB_PORT = "3306";
    private static String DB_USER = "root";
    private static String DB_PASS = "371946852R";
    private static String DB_NAME = "final";
    private static String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;



    private static Connection connection;
    private final static ConnectionSingleton instance = new ConnectionSingleton();


    private ConnectionSingleton() {
        try{
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            e.fillInStackTrace();
        }
    }


    public static Connection getConnection() {
        return connection;
    }

}
