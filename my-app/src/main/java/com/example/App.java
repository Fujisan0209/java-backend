package com.example;

import com.google.gson.Gson;

public class App {
    public static void main(String[] args) {
        // ボールのデータ（前に作った Ball みたいなやつ）
        Ball ball = new Ball(50, 100, "red");

        // Gson で Java オブジェクト → JSON に変換
        Gson gson = new Gson();
        String json = gson.toJson(ball);

        System.out.println("Java object → JSON:");
        System.out.println(json);
    }
}

class Ball {
    int x;
    int y;
    String color;

    public Ball(int x, int y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }
}