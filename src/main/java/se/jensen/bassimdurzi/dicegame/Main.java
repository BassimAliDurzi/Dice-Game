package se.jensen.bassimdurzi.dicegame;


import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "****************************** \n   Welcome to Dice Game \n******************************");
        Game game = new Game();
        game.run();

    }
}
