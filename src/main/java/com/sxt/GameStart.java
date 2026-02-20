package com.sxt;

import com.sxt.Jframe.LoginRegisterFrame;
import com.sxt.Utils.DbUtils;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GameStart {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginRegisterFrame frame = new LoginRegisterFrame();
            frame.setVisible(true);
        });



        GameWin gameWin = new GameWin();
        gameWin.launch();
    }
}
