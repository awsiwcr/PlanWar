package com.sxt.obj;

import com.sxt.GameWin;
import com.sxt.Utils.GameUtils;

import java.awt.*;

public class Enemy1Obj extends GameObj{
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public Enemy1Obj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public Enemy1Obj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public Enemy1Obj() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        y+=speed;
        for (ShellObj shellObj:GameUtils.shellObjList) {
            if (this.getRec().intersects(shellObj.getRec())){
                ExplodeObj explodeObj = new ExplodeObj(x,y);
                GameUtils.explodeObjList.add(explodeObj);
                GameUtils.removeList.add(explodeObj);
                shellObj.setX(-100);
                shellObj.setY(-100);
                this.setX(-100);
                this.setY(-100);
                GameUtils.removeList.add(shellObj);
                GameUtils.removeList.add(this);
                GameWin.score+=1;
            }
            
        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
