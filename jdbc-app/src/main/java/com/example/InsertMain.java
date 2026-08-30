package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class InsertMain {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "postgres";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            int rows = stmt.executeUpdate(
                "INSERT INTO students (name, score, club_id) VALUES ('Ito', 78, 2)"
            );
            System.out.println("追加した行数: " + rows);

            ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id");
            System.out.println("=== Students ===");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ": " + rs.getString("name")
                    + " (" + rs.getInt("score") + ")");
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("エラー: " + e.getMessage());
        }
    }
}
