package com.sxt.obj;

import com.sxt.GameWin;
import com.sxt.Utils.GameUtils;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PlaneObj extends GameObj{
    @Override
    public Image getImage() {
        return super.getImage();
    }

    public PlaneObj(Image image, int width, int height, int x, int y, double speed, GameWin frame) {
        super(image, width, height, x, y, speed, frame);
        //鼠标移动事件
        this.frame.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                PlaneObj.super.x=e.getX() - 50;
                PlaneObj.super.y=e.getY() - 33;
            }
        });
    }

    public PlaneObj(Image image, int x, int y, double speed) {
        super(image, x, y, speed);
    }

    public PlaneObj() {
        super();
    }

    @Override
    public void paintSelf(Graphics g) {
        super.paintSelf(g);
        //碰撞检测
        //我碰小飞机，都消失
        for (Enemy1Obj enemy1Obj: GameUtils.enemy1ObjList) {
            if (this.getRec().intersects(enemy1Obj.getRec())){
                ExplodeObj explodeObj = new ExplodeObj(x,y);
                GameUtils.explodeObjList.add(explodeObj);
                GameUtils.removeList.add(explodeObj);
                enemy1Obj.setX(-100);
                enemy1Obj.setY(-100);
                this.x = -200;
                this.y = -200;
                GameUtils.removeList.add(this);
                GameUtils.removeList.add(enemy1Obj);
                GameWin.state = 3;
            }
            
        }
        //我碰大飞机，都消失
        for (Enemy2Obj enemy2Obj: GameUtils.enemy2ObjList) {
            if (this.getRec().intersects(enemy2Obj.getRec())){
                ExplodeObj explodeObj = new ExplodeObj(x,y);
                GameUtils.explodeObjList.add(explodeObj);
                GameUtils.removeList.add(explodeObj);
                enemy2Obj.setX(-100);
                enemy2Obj.setY(-100);
                this.x = -200;
                this.y = -200;
                GameUtils.removeList.add(this);
                GameUtils.removeList.add(enemy2Obj);
                GameWin.state = 3;
            }

        }
        //我碰大飞机子弹，都消失
        for (Enemy2BulletObj enemy2BulletObj: GameUtils.enemy2BulletObjList) {
            if (this.getRec().intersects(enemy2BulletObj.getRec())){
                ExplodeObj explodeObj = new ExplodeObj(x,y);
                GameUtils.explodeObjList.add(explodeObj);
                GameUtils.removeList.add(explodeObj);
                enemy2BulletObj.setX(-100);
                enemy2BulletObj.setY(-100);
                this.x = -200;
                this.y = -200;
                GameUtils.removeList.add(this);
                GameUtils.removeList.add(enemy2BulletObj);
                GameWin.state = 3;
            }

        }
    }

    @Override
    public Rectangle getRec() {
        return super.getRec();
    }
}
