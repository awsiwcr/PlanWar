package com.sxt;

import com.sxt.Utils.GameUtils;
import com.sxt.dao.DatebaseManager;
import com.sxt.obj.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import static com.sxt.Jframe.LoginRegisterFrame.username;


public class GameWin extends JFrame {
    public static int state = 0;
    BgObj bgObj = new BgObj(GameUtils.bd0Img,0,-50,2);

    Image offScreenImage = null;
    //我方飞机
    PlaneObj planeObj = new PlaneObj(GameUtils.heroImg,100,66,180,600,0,this);
    //我方子弹
    int count = 1;
    //boss1
    LittleBoss1 littleBoss1 = new LittleBoss1(GameUtils.bossImg,200,140,-100,350,3,this);
    //boss2
    LittleBoss2 littleBoss2 = new LittleBoss2(GameUtils.boss2Img,200,302,120,-302,2,this);

    public static int score = 0;
    public void launch(){
        this.setVisible(true);
        this.setResizable(false); // 禁止调整窗口大小
        this.setSize(480,854);
        this.setLocationRelativeTo(null);
        this.setTitle("飞机大战");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GameUtils.gameObjList.add(bgObj);
        GameUtils.gameObjList.add(planeObj);


        this.addMouseListener(new MouseAdapter() {
            @Override
            //开始进入游戏
            public void mouseClicked(MouseEvent e) {
                if(e.getButton() == 1 && state == 0){
                    state = 1;//游戏开始
                }
            }
        });
        //键盘监听事件
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode()==32){
                    if (state==1){
                        state = 2;
                    }else if (state==2){
                        state = 1;
                    }
                }
            }
        });

        while (true){
            createObj();
            repaint();
            try {
                Thread.sleep(25);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        if(offScreenImage == null){
            offScreenImage = createImage(480,854);
        }
        Graphics graphics = offScreenImage.getGraphics();
        graphics.fillRect(0,0,480,854);

        if(state == 0){

            graphics.drawImage(GameUtils.bdImg, 0, 0, getWidth(), getHeight(), this);

            // 绘制其他元素
            graphics.drawImage(GameUtils.boomImg, 120, 50, this);
            graphics.drawImage(GameUtils.bossImg, 140, 120, this);
            graphics.drawImage(GameUtils.heroImg, 180, 600, this);

            graphics.setColor(Color.BLUE);
            graphics.setFont(new Font("仿宋", Font.BOLD, 30));
            graphics.drawString("鼠标左键开始游戏", 110, 500);
        }
        else if (state == 1){
            //爆炸集合添加到所有集合
            GameUtils.gameObjList.addAll(GameUtils.explodeObjList);
            for (int i = 0; i < GameUtils.gameObjList.size()-1; i++) {
                GameUtils.gameObjList.get(i).paintSelf(graphics);
            }
            //将要移除的元素从集合中删去
            GameUtils.gameObjList.removeAll(GameUtils.removeList);
        }
        if (state == 2){
            graphics.drawImage(GameUtils.bd0Img,0,0,null);
            GameUtils.drawWord(graphics,"游戏暂停",Color.yellow,30,190,300);
        }
        if (state == 3){
            graphics.drawImage(GameUtils.bd0Img,0,0,null);
            GameUtils.drawWord(graphics,"游戏失败",Color.red,30,190,300);
            DatebaseManager datebaseManager = new DatebaseManager();
            datebaseManager.updateScore(username,score);
        }

        GameUtils.drawWord(graphics,score+"分",Color.green,30,30,50);

        g.drawImage(offScreenImage,0,0,null);
        count++;
    }

    //整个方法用来批量创建物体
    void  createObj(){
        if (count%4==0) {
            GameUtils.shellObjList.add(new ShellObj(GameUtils.bulletImg, 14, 29, planeObj.getX() + 40, planeObj.getY() - 30, 50, this));
            GameUtils.gameObjList.add(GameUtils.shellObjList.get(GameUtils.shellObjList.size() - 1));
        }
        //敌方飞机绘制
        if(count % 15 == 0){
            GameUtils.enemy1ObjList.add(new Enemy1Obj(GameUtils.enemy1Img,80,115,(int)(Math.random()*10)*48,0,5,this));
            GameUtils.gameObjList.add(GameUtils.enemy1ObjList.get(GameUtils.enemy1ObjList.size() - 1));
        }
        if (count % 20 == 0){
            if (count % 100 == 0) {
                GameUtils.enemy2ObjList.add(new Enemy2Obj(GameUtils.enemy2Img, 102, 79, (int) (Math.random() * 10) * 48, 0, 3, this));
                GameUtils.gameObjList.add(GameUtils.enemy2ObjList.get(GameUtils.enemy2ObjList.size() - 1));

            }
            if (!GameUtils.enemy2ObjList.isEmpty()) {
                int x = (GameUtils.enemy2ObjList.get(GameUtils.enemy2ObjList.size() - 1)).getX();
                int y = (GameUtils.enemy2ObjList.get(GameUtils.enemy2ObjList.size() - 1)).getY();
                GameUtils.enemy2BulletObjList.add(new Enemy2BulletObj(GameUtils.enemy2bulletImg, 5, 11, x+50, y+30, 6, this));
                GameUtils.gameObjList.add(GameUtils.enemy2BulletObjList.get(GameUtils.enemy2BulletObjList.size() - 1));
            }
        }
        if (count==600&&(!GameUtils.gameObjList.contains(littleBoss1))){
            GameUtils.gameObjList.add(littleBoss1);
        }
        if (count==800&&(!GameUtils.gameObjList.contains(littleBoss2))){
            GameUtils.gameObjList.add(littleBoss2);
        }

    }


}
