package org.example;

public class Game {
    private final Board board;
    private final Player first;
    private final Player second;
    private Player current;

    public Game(Board board, Player first, Player second) {
        if (first.getSymbol().equals(second.getSymbol())) {
            throw new IllegalArgumentException("Players need different symbols.");
        }
        this.board = board;
        this.first = first;
        this.second = second;
        current = first;
    }

    public Player currentPlayer() {
        return current;
    }

    public GameResult getResult() {
        return board.getResult();
    }

    public void play(Move move) {
        if (getResult().status() != GameResult.Status.IN_PROGRESS) {
            throw new IllegalStateException("Game is over.");
        }
        board.setCell(move, current);
        if (getResult().status() == GameResult.Status.IN_PROGRESS) {
            current = current == first ? second : first;
        }
    }
}
