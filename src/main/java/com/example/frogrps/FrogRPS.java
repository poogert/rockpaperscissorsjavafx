package com.example.frogrps;

import javafx.event.ActionEvent;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import java.io.IOException;
import javafx.scene.layout.StackPane;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import java.util.Random;
import java.util.Scanner;
import java.io.IOException;

//implements EventHandler<ActionEvent>
public class FrogRPS extends Application {
    Stage stage;
    Scene scene;
    Parent root;
    Controller controllerReference;
    private static FrogRPS instance;
    Stage stageholder;

    //launches the game
    public static void main(String[] args) { //starts game do not touch.
        launch(args);
    }


    //when the game first starts it sets all this up as the intial scene.
    @Override
    public void start(Stage primaryStage) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("scene.fxml"));
        this.root = loader.load();
        Scene scene = new Scene(this.root, 800, 600);
        this.scene = scene;
        this.controllerReference = loader.getController();
         // makes a reference link from controller class to frogRPS class.

        // this points the inputs from player to another class to make it more clear.
        scene.setOnKeyPressed( new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                handleKeyPress(event);
            } });

        //stageholder = primaryStage;
        stage = primaryStage;
        primaryStage.setTitle("level");
        primaryStage.setScene(scene);
        primaryStage.show();

    }


    //singleton method of referencing this class
    public static FrogRPS getInstance() {
        if (instance == null) {
            instance = new FrogRPS();
        }
        return instance;
    }



    //this uses a for loop to go through an array of all the existing enemies on the screen by referencing the Controller class that holds the enemyList array.
    //  it'll ask through the controller first, which has the player's reference, then the player class has it's own variable called current enemy.
    //      that current enemy is checked to see if it matches with the current enemy in the list.
    //          lastly if the case is yes that the player is overlapping, that enemy becomes the current enemy and "battle mode" is activated.
    public void checkOverlap() throws IOException {

        for (Enemy enemy : controllerReference.enemyList) {
            if (Controller.player.isOverlappingEnemy(enemy)) {
                switchBattleScene();
                Controller.player.currentEnemy = enemy;
            }
        }

    }


    //this switches to scene.fxml by loading creating a new scene and replacing the scene previous with this scene
    //  then it makes sure that the player's input isnt ruined by switching scenes
    public void switchMainScene() throws IOException {
        FXMLLoader loader = new FXMLLoader( getClass().getResource("scene.fxml") );
        this.root = loader.load();
        this.scene = new Scene(this.root, 800, 600);
        //this.stage = stageholder;
        this.stage.setScene(this.scene);

        this.controllerReference = loader.getController();

        this.scene.setOnKeyPressed(this::handleKeyPress);

    }


    //this switches to battlescreen fxml by loading, creating a new scene and replacing the stage's scene with battle scene.
    //  the last line ensures that the player's input isn't ruined by switching scenes.
    public void switchBattleScene() throws IOException {
        FXMLLoader loadertwo = new FXMLLoader(getClass().getResource("battlescreen.fxml"));
        this.root = loadertwo.load();
        this.scene = new Scene(this.root, 800, 600);
        this.stage.setScene(this.scene);

        this.controllerReference = loadertwo.getController();

        this.scene.setOnKeyPressed(this::handleKeyPress);
    }


    // this both handles input from player and checks whether the player is overlapping an enemy character.
    public void handleKeyPress(KeyEvent event) {
        switch ( event.getCode() ) {
            case UP:
                        //System.out.println(event.getCode());
                        controllerReference.moveUp();
                        try {
                            checkOverlap();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        break;
            case LEFT:
                        //System.out.println(event.getCode());
                        controllerReference.moveLeft();
                        try {
                            checkOverlap();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        break;
            case DOWN:
                        //System.out.println(event.getCode());
                        controllerReference.moveDown();
                        try {
                            checkOverlap();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        break;
            case RIGHT:
                        //System.out.println(event.getCode());
                        controllerReference.moveRight();
                        try {
                            checkOverlap();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        break;
            case Q:
                controllerReference.currentPlayerChoice(0);
                break;
            case W:
                controllerReference.currentPlayerChoice(1);
                break;
            case E:
                controllerReference.currentPlayerChoice(2);
                break;
            case R:
                controllerReference.currentPlayerChoice(3);
                break;
            case Z:
                try {
                    switchMainScene();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                break;
                    default:
                        break;

                }
    }

}





    /*

    when the array goes out of bounds, stop cycling through
    when enemy health reaches ZERO exit menu.

    clean up code. make sure code does not run twice.

    create time class that moves button from A to B.
    create a method that judges the accuracy of player's timing.

    */