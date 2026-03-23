package org.TicTacToe.src;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Player P1 = new Player("Dip",Symbol.X);
        Player P2 = new Player("Sat",Symbol.O);
        Player []players = new Player[]{P1,P2};

        Game game = new Game(players,3);
        Game game2= new Game(players,5);

        GameController gameController = new GameController(game);

        gameController.startGame();



    }
}