package org.TicTacToe.src;

import java.util.Scanner;

public class GameController {
    private Game game;

    GameController(Game game){
        this.game=game;
    }

    Scanner scanner = new Scanner(System.in);

    public void startGame(){
        game.startGame();
        System.out.println("Tic Tac Toe Game Started");
        while (game.getGameStatus() == GameStatus.IN_PROGRESS){
            game.printBoard();

            System.out.println(game.getCurrentPlayer() + " :: Enter Row and Column for putting Symbol :: ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            boolean success = game.makeMove(row,col);

            if (!success) {
                System.out.println("Invalid move! Try again.");
            }
        }
        game.printBoard();
        System.out.println("Game Ended !!");
        System.out.println(" Thank you for playing !!");
        scanner.close();

    }
}
