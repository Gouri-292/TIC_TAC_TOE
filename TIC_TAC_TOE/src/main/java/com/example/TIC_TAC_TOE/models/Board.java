package com.example.TIC_TAC_TOE.models;

public class Board {

    private Symbol[][] grid;
    private int size;

    public Board() {
    }

    public Board(int size) {
        this.size = size;
        grid = new Symbol[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = Symbol.EMPTY;
            }
        }
    }

    public Symbol[][] getGrid() {
        return grid;
    }

    public void setGrid(Symbol[][] grid) {
        this.grid = grid;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public boolean placeMark(int row, int col, Symbol symbol) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return false;
        }
        if (grid[row][col] != Symbol.EMPTY) {
            return false;
        }
        grid[row][col] = symbol;
        return true;
    }

    public Symbol getCell(int row, int col) {
        return grid[row][col];
    }

    public boolean isFull() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == Symbol.EMPTY) {
                    return false; //
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "Board{size=" + size + "}";
    }
}
