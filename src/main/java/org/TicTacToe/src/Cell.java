package org.TicTacToe.src;

public class Cell {
    private int row;
    private int col;
    private Symbol symbol;

    public Cell(int row,int col){
        this.row = row;
        this.col = col;
        this.symbol = Symbol.EMPTY;
    }

    public int getRow(){
        return this.row;
    }

    public int getCol(){
        return this.col;
    }

    public void placeSymbol(Symbol symbol){
        this.symbol=symbol;
    }

    public Symbol getSymbol(){
        return this.symbol;
    }

    public boolean isEmpty(){
        return (symbol == Symbol.EMPTY);
    }
}
