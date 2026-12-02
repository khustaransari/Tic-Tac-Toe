package org.example;

public class TickTacToeBoard extends Board {
    private final Player[][] cells = new Player[3][3];

    @Override
    public void setCell(Move move, Player player) {
        int row = move.getRow();
        int col = move.getCol();
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            throw new IllegalArgumentException("Coordinates must be between 0 and 2.");
        }
        if (cells[row][col] != null) {
            throw new IllegalArgumentException("That square is occupied.");
        }
        cells[row][col] = java.util.Objects.requireNonNull(player);
    }

    @Override
    public GameResult getResult() {
        for (int i = 0; i < 3; i++) {
            if (matches(cells[i][0], cells[i][1], cells[i][2])) {
                return new GameResult(GameResult.Status.WIN, cells[i][0]);
            }
            if (matches(cells[0][i], cells[1][i], cells[2][i])) {
                return new GameResult(GameResult.Status.WIN, cells[0][i]);
            }
        }
        if (matches(cells[0][0], cells[1][1], cells[2][2])
                || matches(cells[0][2], cells[1][1], cells[2][0])) {
            return new GameResult(GameResult.Status.WIN, cells[1][1]);
        }
        for (Player[] row : cells) {
            for (Player cell : row) {
                if (cell == null) {
                    return new GameResult(GameResult.Status.IN_PROGRESS, null);
                }
            }
        }
        return new GameResult(GameResult.Status.DRAW, null);
    }

    private boolean matches(Player first, Player second, Player third) {
        return first != null && first == second && first == third;
    }
}
