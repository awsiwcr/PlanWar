package com.sxt.obj;

import com.sxt.GameWin;

import java.awt.*;

public class BgObj extends GameObj{
    public BgObj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }


    public BgObj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    @Override
    public void paintSelf(Graphics g) {

        // 绘制背景（调用父类方法）
        super.paintSelf(g);

    }
    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
