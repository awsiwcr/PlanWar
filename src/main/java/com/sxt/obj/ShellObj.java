package com.sxt.obj;

import com.sxt.GameWin;

import java.awt.*;

public class ShellObj extends GameObj{
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public ShellObj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public ShellObj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public ShellObj() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        //实现坐标的移动
        y -= speed;
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
