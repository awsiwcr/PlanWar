package com.sxt.obj;

import com.sxt.GameWin;

import java.awt.*;

public class LittleBoss2 extends GameObj{
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public LittleBoss2(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public LittleBoss2(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public LittleBoss2(int x, int y) {
        super(x, y);
    }

    public LittleBoss2() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        if (y<150){
            y+=2;
        }else{
            x+=speed;
            if (x>240||x<10){
                speed=-speed;
            }
        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
