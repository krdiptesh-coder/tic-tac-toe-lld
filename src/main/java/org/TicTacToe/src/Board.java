package org.TicTacToe.src;

public class Board {
    private final int size;
    private final Cell[][]cells;

    public Board(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        initialize();
    }

    public void printBoard(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                Symbol symbol = cells[i][j].getSymbol();
                if (symbol == Symbol.EMPTY) {
                    System.out.print("  | ");
                } else {
                    System.out.print(symbol + " | ");
                }
            }
            System.out.println();
        }
        System.out.println("-------------");

    }

    public void initialize(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                cells[i][j]=new Cell(i,j);
            }
        }
    }

    public boolean placeSymbol(int row,int col,Symbol symbol){
        if (row < 0 || row >= size || col < 0 || col >= size) {
            System.out.println("Invalid position. Row and column must be between 0 and " + (size-1));
            return false;
        }

        if(!(cells[row][col].isEmpty())){
            System.out.println("Cell already occupied. Try again.");
            return false;
        }
        cells[row][col].placeSymbol(symbol);
        return true;
    }

    public Symbol getSymbol(int row,int col){
       return cells[row][col].getSymbol();
    }

    public int getSize(){
        return size;
    }
}
