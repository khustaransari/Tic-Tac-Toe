package org.example;

public abstract class Board {
    public abstract void setCell(Move move, Player player);
    public abstract GameResult getResult();
}
