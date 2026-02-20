package com.sxt.Utils;

import com.sxt.obj.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameUtils {
    public static Image bdImg = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/bg/主界面.jpg");
    //获取爆炸图片
    public static Image boomImg = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/boom/boom.gif");
    //获取我方飞机图片
    public static Image heroImg = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/hero/hero.png");
    public static Image bd0Img = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/bg/bg0.jpg");
    public static Image bulletImg = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/bullet/3.png");
    public static Image enemy1Img = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/enemy/enemy33.png");
    public static Image enemy2Img = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/enemy/enemy1.png");
    public static Image enemy2bulletImg = Toolkit.getDefaultToolkit().getImage("imgs/images/bullet1.png");
    //获取boss图片
    public static Image bossImg = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/enemy/super_boss.png");
    public static Image boss2Img = Toolkit.getDefaultToolkit().getImage("imgs/ColorImages/enemy/boss.png");


    //创建子弹集合
    public static List<ShellObj> shellObjList = new ArrayList<>();
    //所有元素的集合
    public static List<GameObj> gameObjList = new ArrayList<>();
    //敌方飞机
    public static List<Enemy1Obj> enemy1ObjList = new ArrayList<>();
    public static List<Enemy2Obj> enemy2ObjList = new ArrayList<>();
    public static List<Enemy2BulletObj> enemy2BulletObjList = new ArrayList<>();
    public static List<GameObj> removeList = new ArrayList<>();
    public static List<ExplodeObj> explodeObjList = new ArrayList<>();

    //绘制文字
    public static void drawWord(Graphics graphics,String str,Color color,int size,int x,int y){
        graphics.setColor(color);
        graphics.setFont(new Font("仿宋",Font.BOLD,size));
        graphics.drawString(str,x,y);
    }
}
