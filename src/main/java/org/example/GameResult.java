package org.example;

import java.util.Objects;

public record GameResult(Status status, Player winner) {
    public enum Status { IN_PROGRESS, DRAW, WIN }

    public GameResult {
        Objects.requireNonNull(status);
        if ((status == Status.WIN) != (winner != null)) {
            throw new IllegalArgumentException("Only a win has a winner.");
        }
    }
}
