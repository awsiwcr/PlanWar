package com.sxt.domain;

public class Player {
    private String username;
    private String password;
    private int Score;

    public Player(String username, String password, int score) {
        this.username = username;
        this.password = password;
        Score = score;
    }

    public Player() {
    }

    public Player(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getScore() {
        return Score;
    }

    public void setScore(int score) {
        Score = score;
    }
}
