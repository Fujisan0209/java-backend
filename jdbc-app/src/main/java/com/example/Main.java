package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {
    public static void main(String[] args) {
        // 接続情報
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "postgres";  // ← あなたのpostgresのパスワード

        try {
            // ① データベースに接続
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("接続成功!");

            // ② SQLを実行
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students ORDER BY id");

            // ③ 結果を1行ずつ取り出す
            System.out.println("=== Students ===");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int score = rs.getInt("score");
                System.out.println(id + ": " + name + " (" + score + ")");
            }

            // ④ 後片付け
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("エラー: " + e.getMessage());
        }
    }
}
