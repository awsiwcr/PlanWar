package com.sxt.obj;

import com.sxt.GameWin;
import com.sxt.Utils.GameUtils;

import java.awt.*;

public class Enemy2Obj extends GameObj{
    int health = 3;
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public Enemy2Obj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
    }

    public Enemy2Obj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public Enemy2Obj() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        y += speed;
        super.paintSelf(g);
        //打中三下爆炸
        for (ShellObj shellObj : GameUtils.shellObjList) {
            if (this.getRec().intersects(shellObj.getRec()) && health > 0) {
                shellObj.setX(-100);
                shellObj.setY(-100);
                GameUtils.removeList.add(shellObj);
                health--;
            } else if (this.getRec().intersects(shellObj.getRec()) && health <= 0) {
                ExplodeObj explodeObj = new ExplodeObj(x,y);
                GameUtils.explodeObjList.add(explodeObj);
                GameUtils.removeList.add(explodeObj);
                shellObj.setX(-100);
                shellObj.setY(-100);
                GameUtils.removeList.add(shellObj);
                this.x = -200;
                this.y = -200;
                GameUtils.removeList.add(this);
                GameWin.score+=3;
            }
        }
    }
    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
