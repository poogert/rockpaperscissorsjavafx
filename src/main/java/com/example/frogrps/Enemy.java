package com.example.frogrps;
import javafx.scene.control.Button;
import java.util.Random;

public class Enemy extends Button {
    private Button enemy;
    private double xPosition;
    private double yPosition;
    private int health;
    private int dmg;
    //private boolean isOverlapping;
    private static int[] rps;
    private Random random = new Random();


    public Enemy(double x, double y) {
        this.setText(String.valueOf('\u27C1'));
        this.health = 40;
        this.dmg = 10;
        this.xPosition = x;
        this.yPosition = y;
        this.setTranslateX(xPosition);
        this.setTranslateY(yPosition);
        createRPSPattern();
        this.setFocusTraversable(false);
    }

    public void setPlayerPosition(double x, double y) {
        this.xPosition = x;
        this.yPosition = y;
        this.setTranslateX(xPosition);
        this.setTranslateY(yPosition);
    }
    public String getEnemyPosition() {
        return "X = " + xPosition + " Y = " + yPosition;
    }
    public void setEnemyX(double pos) {
        this.xPosition = pos;
        this.setTranslateX(xPosition);
    }
    public void setEnemyY(double pos) {
        this.yPosition = pos;
        this.setTranslateY(yPosition);
    }
    public double getXPosition() {
        return this.xPosition;
    }
    public double getYPosition() {
        return this.yPosition;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getHealth() {
        return this.health;
    }
    public void setDmg(int dmg) {
        this.dmg = dmg;
    }
    public int getDmg() {
        return this.dmg;
    }
    public void createRPSPattern() {
        int[] rps = new int[10];
        for (int a = 0; a < rps.length; a++) {
            rps[a] = random.nextInt(3);
        }

        this.rps = rps;
    }
    public int[] getRps() {
        return this.rps;
    }
}
