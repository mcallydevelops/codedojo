package com.dojo.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;


class TicTacToeGameTest {

    private TicTacToeGame game;

    @BeforeEach
    void setup() {
        this.game = new TicTacToeGame();
    }

    @Test
    void placeXInvalidCoordinatesXLessThan0() {
        assertInvalidXCoordinates(-1, 0);
    }

    @Test
    void placeXInvalidCoordinatesXGreaterThan2() {
        assertInvalidXCoordinates(3, 0);
    }

    @Test
    void placeXInvalidCoordinatesYLessThan0() {
        assertInvalidXCoordinates(0, -1);
    }

    @Test
    void placeOInvalidCoordinatesXLessThan0() {
        assertInvalidOCoordinates(-1, 0);
    }

    @Test
    void placeOInvalidCoordinatesXGreaterThan2() {
        assertInvalidOCoordinates(3, 0);
    }

    @Test
    void placeOInvalidCoordinatesYLessThan0() {
        assertInvalidOCoordinates(0, -1);
    }

    private void assertInvalidXCoordinates(int x, int y) {
        Executable executable = () -> game.addX(x, y);
        assertInvalidCoordinates(executable);
    }

    private void assertInvalidOCoordinates(int x, int y) {
        game.addX(0, 0);
        Executable executable = () -> game.addO(x, y);
        assertInvalidCoordinates(executable);
    }

    private static void assertInvalidCoordinates(Executable executable) {
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, executable);
        assertEquals("Invalid Coordinates!", exception.getMessage());
    }

    @Test
    void placeValidCoordinates() {
        game.addX(0, 0);
        game.addO(1, 0);
        game.addX(1, 1);
        game.addO(2, 2);
        game.addX(2, 1);
        game.addO(0, 1);
        game.addX(1, 2);
        game.addO(0, 2);
        game.addX(2, 0);
    }

    @Test
    void getValueAtCoordinateContainingX() {
        game.addX(0, 0);
        assertEquals("X", game.getCoordinate(0, 0).get());
    }

    @Test
    void getValueAtCoordinateContainingO() {
        game.addX(0, 0);
        game.addO(1, 1);
        assertEquals("O", game.getCoordinate(1, 1).get());
    }

    @Test
    void getValueAtCoordinateContainingNothing() {
        assertTrue(game.getCoordinate(0, 0).isEmpty());
    }

    @Test
    void shouldThrowIfTwoXsPlacedInARow() {
        game.addX(0, 0);
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, () -> game.addX(1, 1));
        assertEquals("Not your turn!", exception.getMessage());
    }

    @Test
    void shouldThrowIfTwoOsPlacedInARow() {
        game.addX(0, 0);
        game.addO(1, 1);
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, () -> game.addO(1, 1));
        assertEquals("Not your turn!", exception.getMessage());
    }

    @Test
    void shouldThrowIfPlacementIsAttemptedInAlreadyOccupiedSquare() {
        game.addX(0, 0);
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, () -> game.addO(0, 0));
        assertEquals("Square already occupied!", exception.getMessage());
    }

    @Test
    void printEmptyBoard() {
        assertEquals("***\n***\n***\n", game.printBoard());
    }

    @Test
    void printFullGameBoard() {
        game.addX(0, 0);
        game.addO(1, 0);
        game.addX(1, 1);
        game.addO(2, 2);
        game.addX(2, 1);
        game.addO(0, 1);
        game.addX(1, 2);
        game.addO(0, 2);
        game.addX(2, 0);
        assertEquals("xox\noxx\noxo\n", game.printBoard());
    }

    @Test
    void isGameActiveWhenStillActive() {
        assertTrue(game.isActive());
    }

    @Test
    void isGameActiveWhenTurnCountExceeded() {
        game.addX(0, 0);
        game.addO(1, 0);
        game.addX(1, 1);
        game.addO(2, 2);
        game.addX(2, 1);
        game.addO(0, 1);
        game.addX(1, 2);
        game.addO(0, 2);
        game.addX(2, 0);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInARowHorizontal0thRow() {
        game.addX(0, 0);
        game.addO(2, 2);
        game.addX(1, 0);
        game.addO(2, 1);
        game.addX(2, 0);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInARowHorizontal1stRow() {
        game.addX(0, 1);
        game.addO(2, 2);
        game.addX(1, 1);
        game.addO(0, 0);
        game.addX(2, 1);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInARowHorizontal2ndRow() {
        game.addX(0, 2);
        game.addO(1, 1);
        game.addX(1, 2);
        game.addO(0, 1);
        game.addX(2, 2);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInOthRowVertical() {
        game.addX(0, 0);
        game.addO(2, 2);
        game.addX(0, 1);
        game.addO(2, 1);
        game.addX(0, 2);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeIn1stRowVertical() {
        game.addX(1, 0);
        game.addO(2, 2);
        game.addX(1, 1);
        game.addO(2, 1);
        game.addX(1, 2);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeIn2ndRowVertical() {
        game.addX(2, 0);
        game.addO(1, 0);
        game.addX(2, 1);
        game.addO(1, 1);
        game.addX(2, 2);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInARowDiagonal() {
        game.addX(0, 0);
        game.addO(0, 1);
        game.addX(1, 1);
        game.addO(0, 2);
        game.addX(2, 2);
        assertFalse(game.isActive());
    }

    @Test
    void isGameActiveFalseWhenThreeInARowDiagonalOtherWay() {
        game.addX(2, 0);
        game.addO(0, 1);
        game.addX(1, 1);
        game.addO(1, 2);
        game.addX(0, 2);
        System.out.println(game.printBoard());
        assertFalse(game.isActive());
    }

    @Test
    void shouldThrowWhenTryingToPlaceAfterGameOver() {
        game.addX(0, 0);
        game.addO(0, 1);
        game.addX(1, 1);
        game.addO(0, 2);
        game.addX(2, 2);
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, () -> game.addO(2, 1));
        assertEquals("Game is already over!", exception.getMessage());
    }

    @Test
    void shouldThrowGameOverWhenBoardAlreadyFull() {
        game.addX(0, 0);
        game.addO(1, 0);
        game.addX(1, 1);
        game.addO(2, 2);
        game.addX(2, 1);
        game.addO(0, 1);
        game.addX(1, 2);
        game.addO(0, 2);
        game.addX(2, 0);
        var exception = assertThrows(TicTacToeGame.TicTacToeGameException.class, () -> game.addO(2, 1));
        assertEquals("Game is already over!", exception.getMessage());
    }
}