package com.dojo.tictactoe;

import java.util.Optional;

public class TicTacToeGame {
    private final static String X = "X";
    private final static String O = "O";

    public static class TicTacToeGameException extends RuntimeException {
        public TicTacToeGameException(String message) {
            super(message);
        }
    }

    private final String[][] board;
    private String turn;
    private int turnCount;

    public TicTacToeGame() {
        this.board = new String[3][3];
        this.turn = X;
        this.turnCount = 0;
    }

    public Optional<String> getCoordinate(int x, int y) {
        return Optional.ofNullable(board[y][x]);
    }

    public void addO(int x, int y) {
        validate(x, y, O);
        placeItem(x, y, O);
        turn = X;
    }

    public void addX(int x, int y) {
        validate(x, y, X);
        placeItem(x, y,  X);
        turn = O;
    }

    public boolean isActive() {
        return this.turnCount <= 8 && !gameOver();
    }

    private boolean gameOver() {
        return isThreeInARowVertical() || isThreeInARowHorizontal() || isThreeInARowDiagonal();
    }

    private boolean isThreeInARowVertical() {
        for(int i = 0; i < 3; i++)
            if(board[0][i] != null && board[0][i].equals(board[1][i]) && board[0][i].equals(board[2][i]))
                return true;
        return false;
    }

    private boolean isThreeInARowHorizontal() {
        for(int i = 0; i < 3; i++)
            if(board[i][0] != null && board[i][0].equals(board[i][1]) && board[i][0].equals(board[i][2]))
                return true;
        return false;
    }

    private boolean isThreeInARowDiagonal() {
        return board[2][0] != null && board[2][0].equals(board[1][1]) && board[2][0].equals(board[0][2])
                || board[0][0] != null && board[0][0].equals(board[1][1]) && board[0][0].equals(board[2][2]);
    }

    public String printBoard() {
        StringBuilder display = new StringBuilder();
        for(int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                if((X).equals(board[y][x])) display.append("x");
                else if(O.equals(board[y][x])) display.append("o");
                else display.append("*");
            }
            display.append("\n");
        }

        return display.toString();
    }

    private void placeItem(int x, int y, String value) {
        board[y][x] = value;
        turnCount++;
    }


    private void validate(int x, int y, String value) {
        validateGameActive();
        validatePlayersTurn(value);
        validateCoordinates(x, y);
        validateSquareEmpty(x, y);
    }

    private void validateGameActive() {
        if(!isActive()) throw new TicTacToeGameException("Game is already over!");
    }

    private void validateSquareEmpty(int x, int y) {
        if(getCoordinate(x, y).isPresent()) throw new TicTacToeGameException("Square already occupied!");
    }

    private void validatePlayersTurn(String value) {
        if(!value.equals(turn)) throw new TicTacToeGameException("Not your turn!");
    }

    private void validateCoordinates(int x, int y) {
        if(x > 2 || x < 0 || y > 2 || y < 0) throw new TicTacToeGameException("Invalid Coordinates!");
    }
}
