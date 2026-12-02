package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Game game = new Game(new TickTacToeBoard(), new Player("O"), new Player("X"));
        Scanner scanner = new Scanner(System.in);
        while (game.getResult().status() == GameResult.Status.IN_PROGRESS) {
            System.out.println(game.currentPlayer().getSymbol() + ", enter row and column (0-2):");
            if (!scanner.hasNextLine()) return;
            String[] coordinates = scanner.nextLine().trim().split("\\s+");
            if (coordinates.length != 2) {
                System.out.println("Enter two integers on one line.");
                continue;
            }
            try {
                game.play(new Move(Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1])));
            } catch (NumberFormatException e) {
                System.out.println("Enter two integers on one line.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        GameResult result = game.getResult();
        System.out.println(result.status() == GameResult.Status.DRAW
                ? "Match is a draw." : "Player " + result.winner().getSymbol() + " wins.");
    }
}
