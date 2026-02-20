package com.sxt.dao;

import java.sql.*;

public class DatebaseManager {
    // 数据库连接信息
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/user";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "msj20050903";

    // 初始化数据库连接
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
    }


    public boolean registerAccount(String username, String password) {
        String sql = "INSERT INTO planewarplayer (username, password, score) VALUES (?, ?, NULL)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("注册账号时出错: " + e.getMessage());
            return false;
        }
    }



    public boolean updateScore(String account, int newScore) {
        String sql = "UPDATE planewarplayer SET score = ? " +
                "WHERE username = ? AND (score IS NULL OR score < ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newScore);
            pstmt.setString(2, account);
            pstmt.setInt(3, newScore);

            pstmt.executeUpdate();


        } catch (SQLException e) {
            System.err.println("更新成绩出错: " + e.getMessage());
        }
        return false;
    }

    /**
     * 辅助方法：获取当前成绩
     */
    private int getCurrentScore(String account) throws SQLException {
        String sql = "SELECT score FROM user_accounts WHERE account = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, account);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("score");
            }
            return -1; // 账号不存在
        }
    }


    public boolean verifyAccount(String username, String password) {
        String sql = "SELECT 1 FROM planewarplayer WHERE username = ? AND password = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);


            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next(); // 如果有结果返回true，否则false
            }

        } catch (SQLException e) {
            System.err.println("验证账号时出错: " + e.getMessage());
            return false;
        }
    }

    // 创建表的辅助方法（如果需要）
    public void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS planewarplayer (" +
                "username VARCHAR(50) PRIMARY KEY, " +
                "password VARCHAR(50) NOT NULL, " +
                "score INT)";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("表已创建或已存在");

        } catch (SQLException e) {
            System.err.println("创建表时出错: " + e.getMessage());
        }
    }

}