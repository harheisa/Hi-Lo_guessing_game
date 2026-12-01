package com.example.hilogame;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
import java.util.Scanner;

public class HiLoGame extends Application {
    private final Deck deck = new Deck();
    // the two cards that get compared
    private Card firstCard;
    private Card secondCard;

    // data fields for the scores
    private int currentStreak = 0;
    private int sessionBest = 0;
    private int highestScore = 0;

    // UI elements
    private StackPane cardPane = new StackPane();
    private final Label currentStreakLabel = new Label("Current Streak: 0");
    private final Label sessionBestLabel = new Label("Session Best: 0");
    private final Label recordLabel = new Label("All-Time Record: 0");
    private final String recordFile = "highscore.txt";

    @Override
    public void start(Stage stage) {
        loadRecord();

        firstCard = deck.draw();
        updateUI();

        Button btnHigher = new Button("Higher");
        Button btnLower = new Button("Lower");
        Button btnExit = new Button("Save and Close");

        btnHigher.setOnAction(e -> handleGuess(true));
        btnLower.setOnAction(e -> handleGuess(false));
        btnExit.setOnAction(e -> {
            saveIfNewRecord();
            stage.close();
        });

        HBox guessButtons = new HBox(10, btnHigher, btnLower);
        guessButtons.setAlignment(Pos.CENTER);

        VBox root = new VBox(15,
                new Label("Is the next card higher or lower?"),
                cardPane,
                currentStreakLabel,
                sessionBestLabel,
                guessButtons,
                recordLabel,
                btnExit
        );
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 20;");

        updateUI();
        stage.setScene(new Scene(root, 300, 450));
        stage.setTitle("Hi-Lo Card Game");
        stage.show();
    }

    private void handleGuess(boolean guessHigher) {
        // do-while to avoid the second card being the exact same as the first
        do {
            secondCard = deck.draw();
        } while (secondCard.equals(firstCard));
        // boolean to validate the guess
        boolean isHigher = secondCard.getVal() > firstCard.getVal();

        // increase the current streak if the guess is correct
        if (guessHigher == isHigher && secondCard.getVal() != firstCard.getVal()) {
            currentStreak++;
            // increase session best score, if current score > previous session best
            if (currentStreak > sessionBest) {
                sessionBest = currentStreak;
            }
        } else {
            currentStreak = 0;
        }

        firstCard = secondCard;
        updateUI();
    }

    private void updateUI() {
        // make the UI show the number/rank of the card and the suite of it
        cardPane.getChildren().clear();

        cardPane.setPrefSize(100, 150);
        cardPane.setMaxSize(100, 150);
        cardPane.setStyle("-fx-background-color: white; -fx-border-color: black; -fx-border-width: 1;");

        String color = firstCard.isRed() ? "red" : "black";
        String style = "-fx-font-size: 15; -fx-text-fill: " + color + "; -fx-padding: 5;";

        Label topRank = new Label(firstCard.getRank());
        topRank.setStyle(style);
        StackPane.setAlignment(topRank, Pos.TOP_LEFT);

        Label bottomRank = new Label(firstCard.getRank());
        bottomRank.setStyle(style);
        StackPane.setAlignment(bottomRank, Pos.BOTTOM_RIGHT);

        Label topSuit = new Label(firstCard.getSuit());
        topSuit.setStyle(style);
        StackPane.setAlignment(topSuit, Pos.TOP_RIGHT);

        Label bottomSuit = new Label(firstCard.getSuit());
        bottomSuit.setStyle(style);
        StackPane.setAlignment(bottomSuit, Pos.BOTTOM_LEFT);

        Label center = new Label(firstCard.getRank() + firstCard.getSuit());
        center.setStyle("-fx-font-size: 24; -fx-text-fill: " + color + ";");

        cardPane.getChildren().addAll(topRank, bottomRank, topSuit, bottomSuit, center);

        currentStreakLabel.setText("Current Streak: " + currentStreak);
        sessionBestLabel.setText("Session Best: " + sessionBest);
        recordLabel.setText("All-Time Record: " + highestScore);
    }

    private void loadRecord() {
        // finds the file containing the high score
        File file = new File(recordFile);
        if (file.exists()) {
            try (Scanner scanner = new Scanner(file)) {
                if (scanner.hasNextInt()) {
                    highestScore = scanner.nextInt();
                }
            } catch (FileNotFoundException e) {
                System.err.println("File not found.");
            }
        }
    }

    private void saveIfNewRecord() {
        // if-else for saving session best score to file if it is a new record
        if (sessionBest > highestScore) {
            try (PrintWriter out = new PrintWriter(new FileWriter(recordFile))) {
                out.print(sessionBest);
                System.out.println("New record saved to " + recordFile);
            } catch (IOException e) {
                System.err.println("Error saving score: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) { launch(args); }
}
