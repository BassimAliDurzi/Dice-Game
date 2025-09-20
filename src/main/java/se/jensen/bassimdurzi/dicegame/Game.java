package se.jensen.bassimdurzi.dicegame;

import javax.swing.*;
import java.util.Objects;

public class Game {

    private final Dice dice = new Dice();
    private int round = 0;

    // Creat 2 players
    public void run() {
        Player player1 = addNewPlayer(1);
        Player player2 = addNewPlayer(2);

        // Ask players if they want to play or not
        askToPlay();

        boolean isContinue = true;
        while (isContinue) {

            // Here start ROUND 1
            round++;
            JOptionPane.showMessageDialog(null, "Round " + round);
            playRound(player1, player2);

            // Ask players if they will continue playing or not
            int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Will you play again?",
                    "Dice Game",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Goodbye!");
                isContinue = false;
            }
        }
    }

    // Method to add a new player
    private Player addNewPlayer(int playerNumber) {
        Player player = new Player();

        //Ask player to type First Name
        while (true) {
            String firstName = JOptionPane.showInputDialog(null, "Type FIRST NAME for Player " + playerNumber);
            if (firstName == null) exitGame();
            try {
                player.setFirstName(firstName);
                break;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }

        //Ask player to type Last Name
        while (true) {
            String lastName = JOptionPane.showInputDialog(null, "Type LAST NAME for Player " + playerNumber);
            if (lastName == null) exitGame();
            try {
                player.setLastName(lastName);
                break;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        }

        // Display success message if player was created successfully
        JOptionPane.showMessageDialog(null, "Player " + playerNumber + "\n" + player.getFullName().toUpperCase() + "\n" + "was created successfully.");
        player.resetScore();
        return player;
    }

    // Method to ask players if they want to play or not
    private static void askToPlay() {
        while (true) {
            String input = JOptionPane.showInputDialog(null, "Type 'play' to PLAY\nOr 'quit' to QUIT");
            if (input == null) {
                exitGame();
            }

            input = Objects.requireNonNull(input).trim().toLowerCase();

            if (input.equals("quit")) {
                exitGame();

            } else if (input.equals("play")) {
                return;
            }

            JOptionPane.showMessageDialog(null,
                    "Invalid Input.\nPlease enter 'play' to PLAY\nOr 'quit' to QUIT");
        }
    }

    // Method to exit the game
    private static void exitGame() {
        JOptionPane.showMessageDialog(null, "Goodbye!");
        System.exit(0);
    }

    // Method to play round and display result after every round
    private void playRound(Player player1, Player player2) {

        // Reset the scores of players before every round
        player1.resetScore();
        player2.resetScore();

        // Rolls of the player 1
        int p1r1 = dice.roll();
        player1.addScore(p1r1);
        int p1r2 = dice.roll();
        player1.addScore(p1r2);

        // Rolls of the player 2
        int p2r1 = dice.roll();
        player2.addScore(p2r1);
        int p2r2 = dice.roll();
        player2.addScore(p2r2);

        // Display result
        JOptionPane.showMessageDialog(null, "*** Result ***");
        JOptionPane.showMessageDialog(null,
                player1.getFullName() + ": " + p1r1 + " + " + p1r2 + " = " + player1.getScore() + "\n" +
                        player2.getFullName() + ": " + p2r1 + " + " + p2r2 + " = " + player2.getScore());

        // Display Winner's name
        if (player1.getScore() > player2.getScore()) {
            JOptionPane.showMessageDialog(null, "The Winner is \n" + player1.getFullName().toUpperCase());
        } else if (player1.getScore() < player2.getScore()) {
            JOptionPane.showMessageDialog(null, "The Winner is \n" + player2.getFullName().toUpperCase());
        } else {
            JOptionPane.showMessageDialog(null, "Draw!");
        }
    }

}
