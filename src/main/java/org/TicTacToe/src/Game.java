package org.TicTacToe.src;

import java.util.List;

public class Game {
   private final Player[] players;
   private final Board board;
   private int currentPlayerIndex;
   private GameStatus gameStatus;

   public Game(Player[] players,int boardSize){
       this.players=players;
       this.board=new Board(boardSize);
       this.currentPlayerIndex=0;
       this.gameStatus=GameStatus.NOT_STARTED;
   }

   public void startGame(){
       gameStatus=GameStatus.IN_PROGRESS;
   }
   public GameStatus getGameStatus(){
       return gameStatus;
   }

   public void printBoard(){
       board.printBoard();
   }

   public String getCurrentPlayer(){
      return players[currentPlayerIndex].getName();
   }

   public boolean makeMove(int row,int col){
    if(gameStatus!=GameStatus.IN_PROGRESS) {
        System.out.println("Game in not in Progress State");
        return false;
    }

    Player currentPlayer=players[currentPlayerIndex];
    boolean placed =board.placeSymbol(row,col,currentPlayer.getplayerSymbol());

    if(!placed){
        System.out.println("Can't place ");
        return false;

    }
    if(checkWin(currentPlayer.getplayerSymbol())){
        gameStatus=GameStatus.ENDED;
        System.out.println(currentPlayer.getName()+" wins !!");
        return true;
    }
    if(checkDraw()){
        gameStatus=GameStatus.ENDED;
        System.out.println("Game Draws !!");
        return true;
    }
      switchTurn();
       return true;

   }

   public boolean checkWin(Symbol symbol){
       int size = board.getSize();
       for(int i =0;i<size;i++){
           if(checkRow(i,symbol)||checkCol(i,symbol)){
               return true;
           }
       }
       return checkDiagonals(symbol);
   }

   public boolean checkRow(int row,Symbol symbol){
       int size = board.getSize();
       for(int i =0;i<size;i++){
           if(board.getSymbol(row,i) != symbol){
               return false;
           }
       }
       return true;
   }

   public boolean checkCol(int col,Symbol symbol){
      int size = board.getSize();
      for(int i =0 ;i<size;i++){
          if(board.getSymbol(i,col) != symbol){
              return false;
          }
      }
      return true;
   }

   public boolean checkDiagonals(Symbol symbol){
       boolean leftDiagonal = true;
       boolean rightDiagonal = true;

       int size = board.getSize();

       for(int i = 0 ; i < size ; i++){
           if(board.getSymbol(i,i) != symbol){
               leftDiagonal = false;
           }
           if(board.getSymbol(i,size-1-i) != symbol) {
               rightDiagonal = false;
           }
       }
       return leftDiagonal || rightDiagonal;
   }

   public boolean checkDraw(){
       int size = board.getSize();
       for(int i =0 ;i<size;i++){
           for(int j = 0;j<size;j++){
               if(board.getSymbol(i,j) == Symbol.EMPTY){
                   return false;
               }
           }
       }
       return true;
   }
   public void switchTurn(){
       currentPlayerIndex = 1 - currentPlayerIndex;
   }

}
