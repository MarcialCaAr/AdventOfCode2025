package day9;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import library.FileOpener;
import library.PrintingFormats;
import library.Tuple;

public class Day9_2 {

    private static ArrayList<Tuple<Integer, Integer>> redTiles = new ArrayList<>();
    private static ArrayList<Long> squareSizes = new ArrayList<>();
    private static char[][] board = new char[100000][100000];

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(9, false);

        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        for (String line : input) {
            String coords[] = line.split(",");
            board[Integer.parseInt(coords[0])][Integer.parseInt(coords[1])] = '#';
            redTiles.add(new Tuple<Integer, Integer>(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
        }

        getGreenTiles();

        for (int i = 0; i < redTiles.size(); i++) {
            for (int j = i; j < redTiles.size(); j++) {
                long x = (Math.abs(redTiles.get(i).getFirst() - redTiles.get(j).getFirst()) + 1);
                long y = (Math.abs(redTiles.get(i).getSecond() - redTiles.get(j).getSecond()) + 1);

                squareSizes.add(x * y);
            }
        }

        //PrintingFormats.printBoardVertical(board);
        squareSizes.sort(Comparator.reverseOrder());
        // System.out.println(squareSizes);
        // System.out.println(input);
        System.out.println(squareSizes.get(0));
    }

    private static void getGreenTiles() {
        for (int i = 0; i < redTiles.size(); i++) {
            Tuple<Integer, Integer> currentTile = redTiles.get(i);
            Tuple<Integer, Integer> nextTile = redTiles.get((i + 1) % redTiles.size());
            if (currentTile.getFirst().equals(nextTile.getFirst())) {
                for (int j = Math.min(currentTile.getSecond(), nextTile.getSecond())+1; j < Math.max(currentTile.getSecond(), nextTile.getSecond()); j++) {
                    board[currentTile.getFirst()][j] = 'X';
                }
            } else {
                for (int j = Math.min(currentTile.getFirst(), nextTile.getFirst())+1; j < Math.max(currentTile.getFirst(), nextTile.getFirst()); j++) {
                    board[j][currentTile.getSecond()] = 'X';
                }
            }
        }
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
