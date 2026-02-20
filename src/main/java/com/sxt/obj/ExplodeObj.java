package com.sxt.obj;

import java.awt.*;

public class ExplodeObj extends GameObj {
    //爆炸图片
    static Image[] explodePic = new Image[6];
    //爆炸次数
    int explodeCount = 0;
    //定义一个静态代码块，来讲爆炸图片放到数组当中
    static {
        for (int i = 0;i < explodePic.length;i++){
            explodePic[i] = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/boom/boom0"+(i+1)+".png");

        }
    }
    @Override
    public void paintSelf(Graphics g) {
        if (explodeCount<6){
            super.image = explodePic[explodeCount];
            super.paintSelf(g);
            explodeCount++;
        }

    }

    public ExplodeObj(int x, int y) {
        super(x, y);
    }
}
