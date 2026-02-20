package com.sxt.obj;

import com.sxt.GameWin;

import java.awt.*;

public class LittleBoss1 extends GameObj{
    public LittleBoss1(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public LittleBoss1(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public LittleBoss1() {
        super();
    }

    public LittleBoss1(int x, int y) {
        super(x, y);
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        x+=speed;
        if(x>240){
            speed = -1;
        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
