package com.example.frogrps;
import javafx.scene.control.Button;
import java.util.Random;

public class Player extends Button {
    private Random random = new Random();
    private Button player;
    private String symbol = String.valueOf('\u25A0');
    private double xPosition;
    private double yPosition;
    private int health;
    private int dmg;
    private boolean critShot; //getCritShot() will be boolean function that'll return yes or no,
    // the possibility of yes is 1/10
    //private boolean isOverlapping = false;
    public int rpsChoice;
    Enemy currentEnemy;


    public Player(double x, double y) {
        System.out.println("NEW PLAYER CREATED");
        this.setText("  ");
        this.health = 100;
        this.dmg = 10;
        this.xPosition = x;
        this.yPosition = y;
        this.setTranslateX(xPosition);
        this.setTranslateY(yPosition);
        this.setFocusTraversable(false);
    }
    public Player(int health, double x, double y) {
        System.out.println("NEW PLAYER CREATED");
        this.setText("  ");
        this.health = health;
        this.dmg = 10;
        this.xPosition = x;
        this.yPosition = y;
        this.setTranslateX(xPosition);
        this.setTranslateY(yPosition);
        this.setFocusTraversable(false);
    }
//--------------------------------------------------------------------------
    public void setPlayerPosition(double x, double y) {
        this.xPosition = x;
        this.yPosition = y;
        this.setTranslateX(xPosition);
        this.setTranslateY(yPosition);
    }
    public String getPlayerPosition() {
        return "X = " + xPosition + " Y = " + yPosition;
    }
    public double getPlayerX() {
        return this.xPosition;
    }
    public double getPlayerY() {
        return this.yPosition;
    }
    public void setPlayerX(double pos) {
        this.xPosition = pos;
        this.setTranslateX(xPosition);
    }
    public void setPlayerY(double pos) {
        this.yPosition = pos;
        this.setTranslateY(yPosition);
    }

    public void movePlayerUp() {
        this.yPosition = getPlayerY() - 20;
        this.setTranslateY(yPosition);
    }
    public void movePlayerDown() {
        this.yPosition = getPlayerY() + 20;
        this.setTranslateY(yPosition);
    }
    public void movePlayerLeft() {
        this.xPosition = getPlayerX() - 20;
        this.setTranslateX(xPosition);
    }
    public void movePlayerRight() {
        this.xPosition = getPlayerX() + 20;
        this.setTranslateX(xPosition);
    }
//-------------------------------------------------------------------------------------------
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
        boolean now = getCritShot();
        if (now) {
            return this.dmg * 3;
        } else {
            return this.dmg;
        }
    }

    public boolean isOverlappingEnemy(Enemy enemy) {
        this.currentEnemy = enemy;
        return (enemy.getXPosition() == this.xPosition) &&
                (enemy.getYPosition() == this.yPosition);
    }

    public void isOverlapTrue(Enemy enemy) {

        if ((enemy.getXPosition() == this.xPosition) &&
        (enemy.getYPosition() == this.yPosition)) {
            System.out.println("yes overlap");
        this.currentEnemy = enemy;
        }

    }

    public boolean getCritShot() {
        int value = random.nextInt(10);
        return value == 0;
    }

}
