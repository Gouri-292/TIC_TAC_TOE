package com.example.TIC_TAC_TOE;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConfig {

    public static void createDatabase() {

        String url = "jdbc:mysql://localhost:3306/";
        String username = "root";
        String password = "";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            Statement stmt = con.createStatement();

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS tictactoe");

            System.out.println("Database created successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
