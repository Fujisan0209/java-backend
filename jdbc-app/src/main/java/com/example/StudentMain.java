package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class StudentMain {
    public static void main(String[] args) {
        // 1
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "postgres";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("接続成功!");

            // 2
            Statement stmt = conn.createStatement();
          
            // 3
            ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id");

            System.out.println("=== Students ===");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int score = rs.getInt("score");
                System.out.println(id + ": " + name + " (" + score + ")");
            }

            // 4
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("エラー: " + e.getMessage());
        }
    }
}
