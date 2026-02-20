package com.sxt.obj;

import com.sxt.GameWin;

import java.awt.*;

public class Enemy2BulletObj extends GameObj{
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public Enemy2BulletObj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public Enemy2BulletObj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public Enemy2BulletObj() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        y += speed;
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
