package com.example.frogrps;

import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;

import java.io.IOException;
import java.util.Arrays;
import java.util.Random;
import javafx.fxml.FXML;



public class Controller {
    @FXML
    public StackPane main;
    @FXML
    public StackPane battlescreen;
    private final Random random = new Random();
    FrogRPS mainClass = FrogRPS.getInstance();


    public static Player player = new Player(100, 0.0,0.0);;
    Enemy enemyA = new Enemy( (random.nextInt(-10, 10) * 20.0), (random.nextInt(-10,10) * 20.0));
    Enemy enemyB = new Enemy( (random.nextInt(-10,10) * 20.0), (random.nextInt(-10,10) * 20.0));
    Enemy enemyC = new Enemy( (random.nextInt(-10,10) * 20.0), (random.nextInt(-10,10) * 20.0));
    Enemy[] enemyList = {enemyA, enemyB, enemyC}; //array to hold all enemies.


    int win;
    int[] rpsList;
    int currentEnemyArrayValue;



    @FXML
    public void initialize() {

        //this basically makes sure that the next switched scene isn't null
        if (main != null) {

            //main screen set up
        main.setStyle("-fx-background-color: green;");
        addAllCharacters(player, this.main);
        player.setScaleX(1.0);
        player.setScaleY(1.0);

            // CHATGPT created this cause I wanted a quick fix to adding an image to a button.
            player.setStyle(
                    "-fx-background-image: url('file:/C:/Users/coold/Downloads/frogimage-modified.png');" +
                            "-fx-background-size: cover;" +     // Adjust the size of the image
                            "-fx-background-position: center;" +  // Center the image
                            "-fx-background-repeat: no-repeat;"  // Avoid repeating the image
            );

            System.out.println("SET to main scene."); //print cue
        } else {

        battlescreen.setStyle("-fx-background-color: white;");
        battlescreen.getChildren().add(player);
        player.setScaleX(1.0);
        player.setScaleY(1.0);
            //CHATGPT created this cause I wanted a quick fix to adding an image to a button.
            player.setStyle(
                    "-fx-background-image: url('file:/C:/Users/coold/Downloads/frogimage-modified.png');" +
                            "-fx-background-size: cover;" +     // Adjust the size of the image
                            "-fx-background-position: center;" +  // Center the image
                            "-fx-background-repeat: no-repeat;"  // Avoid repeating the image
            );

            this.rpsList = player.currentEnemy.getRps();//ISSUE!?//when done delete current enemy, delete rpsList.
            createmenu(); //sets the entire menu up before loading.
            System.out.println(Arrays.toString(player.currentEnemy.getRps()));
            addMbattlemenu(); //loads all the items into the menu.
            System.out.println(Arrays.toString(player.currentEnemy.getRps()));
        System.out.println("SET to battlescreen."); // print cue.

            System.out.println(Arrays.toString(player.currentEnemy.getRps()));
        }
    }


    Button battleMenu; // just says battle mode
    Button visualPlayerChoice;
    Button rpsResults; //this tells you on screen that you lost or not
    Button playerHealth;
    Button enemyHealth;
    Button currentEnemyChoiceVisual;
    Button[] attackList = new Button[10]; // button visual to show the enemy's RPS choice list on screen/
    public void createmenu() {
        // title button
        battleMenu = new Button("Battle Mode");
        battleMenu.setTranslateX(-200.00);
        battleMenu.setTranslateY(-250.00);
        battleMenu.setScaleX(2.0);
        battleMenu.setScaleY(2.0);
        battleMenu.setStyle("-fx-background-color: black;");
        //battleMenu.setStyle("-fx-text-color: white;");
        battleMenu.setFocusTraversable(false);

        //player choice button
        visualPlayerChoice = new Button();
        visualPlayerChoice.setTranslateX(200.00);
        visualPlayerChoice.setTranslateY(-250.00);
        visualPlayerChoice.setScaleX(2.0);
        visualPlayerChoice.setScaleY(2.0);
        visualPlayerChoice.setStyle("-fx-background-color: grey;");
        visualPlayerChoice.setFocusTraversable(false);

        //prints who won button
        rpsResults = new Button();
        rpsResults.setTranslateX(200.00);
        rpsResults.setTranslateY(-200.00);
        rpsResults.setScaleX(2.0);
        rpsResults.setScaleY(2.0);
        rpsResults.setStyle("-fx-background-color: white;");
        rpsResults.setFocusTraversable(false);

        //player's health button
        playerHealth = new Button();
        playerHealth.setFocusTraversable(false);
        playerHealth.setTranslateX(-200.00);
        playerHealth.setTranslateY(-150.00);
        playerHealth.setScaleX(1.4);
        playerHealth.setScaleY(1.4);
        playerHealth.setStyle("-fx-background-color: turquoise;");
        playerHealth.setText( "HP: " + player.getHealth() );

        //enemy's health button
        enemyHealth = new Button();
        enemyHealth.setFocusTraversable(false);
        enemyHealth.setTranslateX(-200.00);
        enemyHealth.setTranslateY(-100.00);
        enemyHealth.setScaleX(1.4);
        enemyHealth.setScaleY(1.4);
        enemyHealth.setStyle("-fx-background-color: red;");
        enemyHealth.setText( "HP: " + player.currentEnemy.getHealth() );

        //prints enemy's choice on screen
        currentEnemyChoiceVisual = new Button();
        currentEnemyChoiceVisual.setTranslateX(200.00);
        currentEnemyChoiceVisual.setTranslateY(-150.00);
        currentEnemyChoiceVisual.setScaleX(2.0);
        currentEnemyChoiceVisual.setScaleY(2.0);
        currentEnemyChoiceVisual.setStyle("-fx-background-color: gray;");
        int[] tempCurrentEnemyRPSArray = player.currentEnemy.getRps(); //throwaway
        currentEnemyChoiceVisual.setText("enemy's current choice: " + returnRPSfromValue(tempCurrentEnemyRPSArray[0]) ); //initial enemy RPS value
        currentEnemyChoiceVisual.setFocusTraversable(false);

        //goes through the whole attack list to set them all up as buttons on screen.

        for (int a = 0; a < attackList.length; a++) {
            attackList[a] = new Button();
            attackList[a].setScaleX(.8);
            attackList[a].setScaleY(.8);
            attackList[a].setTranslateX((a * 60.0) - 260.0);
            attackList[a].setTranslateY(150.0);
            //attackList[a].setFocusTraversable(false);
        }


        setButtons();
    }
    public void addMbattlemenu() {

        battlescreen.getChildren().add(battleMenu);
        battlescreen.getChildren().add(visualPlayerChoice);
        battlescreen.getChildren().add(rpsResults);
        battlescreen.getChildren().add(playerHealth);
        battlescreen.getChildren().add(enemyHealth);
        battlescreen.getChildren().add(currentEnemyChoiceVisual);
        Arrays.toString( player.currentEnemy.getRps() );
        // go through enemy's RPS list to add all their attacks onto the screen.


        for (Button button : attackList) {

            battlescreen.getChildren().add(button);
        }


    }





        // moves character and also checks if they're overlapping enemy
    public void moveUp() {
    player.movePlayerUp();
        checkPos();
    }
    public void moveDown() {
    player.movePlayerDown();
        checkPos();
    }
    public void moveLeft() {
    player.movePlayerLeft();
        checkPos();

    }
    public void moveRight() {
    player.movePlayerRight();
        checkPos();
    }


        // goes through enemy list to check if overlap is true and if yes thats the current enemy.
    public void checkPos() {
        for (Enemy enemy : enemyList) {
            player.isOverlapTrue(enemy);
            //player.currentEnemy = enemy; im pretty sure this is redundant since the method already does this. but im leaving it here in case anything breaks...
        }
    }

        //adds all characters to the screen: player and 3 enemies
    public void addAllCharacters(Player player, StackPane input) {
        for (Enemy value : enemyList) {
            input.getChildren().add(value);
        }
        input.getChildren().add(player);
    }


    public String returnRPSfromValue(int input) {
        return switch (input) {
            case 0 -> "rock";
            case 1 -> "paper";
            case 2 -> "scissors";
            case 3 -> "attack";
            default -> "error";
        };
    }


    public void setButtons() {
        for (int a = 0; a < attackList.length; a++) {
            attackList[a].setText( returnRPSfromValue( player.currentEnemy.getRps()[a] ) );
        }
    }

            //indepth explaination due to complexity---
    public void currentPlayerChoice(int input) {
        //if (currentEnemyArrayValue <= player.currentEnemy.getRps().length) {
        setButtons();
        //turns input into current player choice then puts that choice into the player choice button visual
        player.rpsChoice = input;
        visualPlayerChoice.setText("player: " + returnRPSfromValue(input));

        //currentEnemyArrayValue is the int number representation of where we're at in the temp array.
        //if the value we're at right now is MORE than the length of the length of the array then do not continue. this is to avoid arrayoutofbounds issue.
        if (currentEnemyArrayValue < player.currentEnemy.getRps().length) {
            //this puts the player's choice and the enemy's choice into rpsComparison
            rpsComparison(player.rpsChoice, player.currentEnemy.getRps()[currentEnemyArrayValue]);
        }

        Button prevButton;
        //if the enemy's current array value exceeds the length of the array then fogetta bout it!
        if (currentEnemyArrayValue < player.currentEnemy.getRps().length - 1) {

            //this is to set up the button visual for the enemy
            currentEnemyChoiceVisual.setText("enemy's next choice: "
                    + returnRPSfromValue(player.currentEnemy.getRps()[currentEnemyArrayValue + 1]));
            changeButtonColor(win); //changes button color

        } else if (currentEnemyArrayValue < player.currentEnemy.getRps().length) {
            //this is to set up the button visual for the enemy
            currentEnemyChoiceVisual.setText("enemy's final choice: "
                    + returnRPSfromValue(player.currentEnemy.getRps()[currentEnemyArrayValue]));
            attackList[currentEnemyArrayValue].setStyle("-fx-background-color: orange;");
        }

        //as long as the value is below length keep adding value then print cue to make sure i know what array value we're at.
        if (currentEnemyArrayValue <= player.currentEnemy.getRps().length) {
            currentEnemyArrayValue++;
            System.out.println(currentEnemyArrayValue + " array value units");
        } else {
            currentEnemyArrayValue = 0;
        }
        checkEnemyHealth();
        playerHealth.setText("HP: " + player.getHealth());
        enemyHealth.setText("HP: " + player.currentEnemy.getHealth());
    }


    // this will check all possibilities, of the player's choice of RPS and the enemies and it'll set the results button to whatever the outcome is.
    public void rpsComparison(int pInput, int eInput) {
        if (pInput == eInput) { //both players chose the same item.
         rpsResults.setText("TIE");
         this.win = 2;
        } else if ((pInput == 0 ) && (eInput == 1)) { // player chose rock, enemy chose paper
            rpsResults.setText("OOF, ROCK < PAPER");
            player.setHealth(player.getHealth() - player.currentEnemy.getDmg());
            System.out.println("player chose rock, enemy chose paper");
            this.win = 0;

        } else if ((pInput == 0 ) && (eInput == 2)) { // player chose rock, enemy chose scissors
            rpsResults.setText("YUS, ROCK > SCISSORS");
            player.currentEnemy.setHealth(player.currentEnemy.getHealth() - player.getDmg());
            System.out.println("player chose rock, enemy chose scissors");
            this.win = 1;

        } else if ((pInput == 1 ) && (eInput == 0)) { // player chose paper, enemy chose rock
            rpsResults.setText("YUS, PAPER > ROCK");
            player.currentEnemy.setHealth(player.currentEnemy.getHealth() - player.getDmg());
            System.out.println("player chose paper, enemy chose rock");
            this.win = 1;

        } else if ((pInput == 1 ) && (eInput == 2)) { // player chose paper, enemy chose scissors
            rpsResults.setText("OOF, PAPER < SCISSORS");
            player.setHealth(player.getHealth() - player.currentEnemy.getDmg());
            System.out.println("player chose paper, enemy chose scissors");
            this.win = 0;

        } else if ((pInput == 2 ) && (eInput == 0)) { // player chose scissors, enemy chose rock
            rpsResults.setText("OOF, SCISSORS < ROCK");
            player.setHealth(player.getHealth() - player.currentEnemy.getDmg());
            System.out.println("player chose scissors, enemy chose rock");
            this.win = 0;

        } else if ((pInput == 2 ) && (eInput == 1)) { // player chose scissors, enemy chose paper
            rpsResults.setText("YUS, SCISSORS > PAPER");
            player.currentEnemy.setHealth(player.currentEnemy.getHealth() - player.getDmg());
            System.out.println("player chose scissors, enemy chose paper");
            this.win = 1;

        }
    }

    public void changeButtonColor(int input) {
        switch (win) {
            case 0:
                attackList[currentEnemyArrayValue].setStyle("-fx-background-color: red;"); //you lost
                break;
            case 1:
                attackList[currentEnemyArrayValue].setStyle("-fx-background-color: green;"); // you won
                break;
            case 2:
                attackList[currentEnemyArrayValue].setStyle("-fx-background-color: yellow;"); // you won
                break;

        }

        attackList[currentEnemyArrayValue + 1].setStyle("-fx-background-color: orange;"); // next attack
    }

    public void exitMenu(){
        try {
                this.mainClass.switchMainScene();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("exitMenu error");
        }
    }

    public void checkEnemyHealth() {
        if (player.currentEnemy.getHealth() < 0) {
            exitMenu();
            initialize();
        }
    }

}
