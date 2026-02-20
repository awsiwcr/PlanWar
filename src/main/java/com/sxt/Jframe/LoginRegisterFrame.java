package com.sxt.Jframe;

import com.sxt.dao.DatebaseManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginRegisterFrame extends JFrame {
    private DatebaseManager dbManager;
    private JTextField accountField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel messageLabel;

    public  static String username;
    public LoginRegisterFrame() {
        // 初始化数据库管理器
        dbManager = new DatebaseManager();
        dbManager.createTableIfNotExists();

        // 设置窗口属性
        setTitle("登录/注册系统");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // 居中显示

        // 创建主面板
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // 账号标签和输入框
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(new JLabel("账号:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        accountField = new JTextField(15);
        mainPanel.add(accountField, gbc);

        // 密码标签和输入框
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(new JLabel("密码:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        passwordField = new JPasswordField(15);
        mainPanel.add(passwordField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        loginButton = new JButton("登录");
        registerButton = new JButton("注册");
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        mainPanel.add(buttonPanel, gbc);

        // 消息标签
        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        gbc.gridy = 3;
        mainPanel.add(messageLabel, gbc);

        // 添加主面板到窗口
        add(mainPanel);

        // 添加事件监听器
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                register();
            }
        });
    }

    private void login() {
        String account = accountField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (account.isEmpty() || password.isEmpty()) {
            messageLabel.setText("账号和密码不能为空");
            return;
        }

        boolean isValid = dbManager.verifyAccount(account, password);
        if (isValid) {
            messageLabel.setForeground(Color.GREEN);
            messageLabel.setText("登录成功！");
            username = account;
            // 这里可以打开主界面
            openMainWindow(account);
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("账号或密码错误");
        }
    }

    private void register() {
        String account = accountField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (account.isEmpty() || password.isEmpty()) {
            messageLabel.setText("账号和密码不能为空");
            return;
        }

        boolean isRegistered = dbManager.registerAccount(account, password);
        if (isRegistered) {
            messageLabel.setForeground(Color.GREEN);
            messageLabel.setText("注册成功！");
        } else {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("注册失败，账号可能已存在");
        }
    }

    private void openMainWindow(String account) {
        // 创建一个简单的主窗口，显示欢迎信息和成绩管理功能
        JFrame mainFrame = new JFrame("主界面");
        mainFrame.setSize(400, 300);
        mainFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("欢迎, " + account + "!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        panel.add(welcomeLabel);

        JButton updateScoreButton = new JButton("更新成绩");
        JLabel scoreLabel = new JLabel("当前成绩: 未设置", SwingConstants.CENTER);

        // 这里可以添加获取当前成绩的功能
        // int currentScore = dbManager.getScore(account);
        // scoreLabel.setText("当前成绩: " + (currentScore >= 0 ? currentScore : "未设置"));

        updateScoreButton.addActionListener(e -> {
            String scoreStr = JOptionPane.showInputDialog(mainFrame, "请输入新成绩:", "更新成绩", JOptionPane.PLAIN_MESSAGE);
            try {
                int score = Integer.parseInt(scoreStr);
                boolean success = dbManager.updateScore(account, score);
                if (success) {
                    scoreLabel.setText("当前成绩: " + score);
                    JOptionPane.showMessageDialog(mainFrame, "成绩更新成功!");
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "成绩更新失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(mainFrame, "请输入有效的数字!", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(scoreLabel);
        panel.add(updateScoreButton);

        mainFrame.add(panel);
        mainFrame.setVisible(true);
        this.dispose(); // 关闭登录窗口
    }

}