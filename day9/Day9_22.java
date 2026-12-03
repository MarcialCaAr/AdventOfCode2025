package day9;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import library.FileOpener;
import library.PrintingFormats;
import library.Tuple;

public class Day9_22 {

    private static ArrayList<Tuple<Integer, Integer>> redTiles = new ArrayList<>();
    private static ArrayList<Long> squareSizes = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(9, false);

        for (String line : input) {
            String coords[] = line.split(",");
            redTiles.add(new Tuple<Integer, Integer>(Integer.parseInt(coords[0]), Integer.parseInt(coords[1])));
        }

        for (int i = 0; i < redTiles.size(); i++) {
            for (int j = i; j < redTiles.size(); j++) {

                if(!isPerimeterValid(redTiles.get(i),redTiles.get(j))) continue;

                long x = (Math.abs(redTiles.get(i).getFirst() - redTiles.get(j).getFirst()) + 1);
                long y = (Math.abs(redTiles.get(i).getSecond() - redTiles.get(j).getSecond()) + 1);

                squareSizes.add(x * y);
            }
        }

        // PrintingFormats.printBoardVertical(board);
        squareSizes.sort(Comparator.reverseOrder());
        // System.out.println(squareSizes);
        // System.out.println(input);
        System.out.println(squareSizes.get(0));
    }

    private static boolean isPerimeterValid(Tuple<Integer, Integer> firstCorner, Tuple<Integer, Integer> secondCorner) {

        int top = Math.max(firstCorner.getSecond(), secondCorner.getSecond());
        int bottom = Math.min(firstCorner.getSecond(), secondCorner.getSecond());
        int right = Math.max(firstCorner.getFirst(), secondCorner.getFirst());
        int left = Math.min(firstCorner.getSecond(), secondCorner.getSecond());

        // Check top and bottom edges
        for (int x = left; x <= right; x++) {
            if (!isTileGreen(x, top)
                    || !isTileGreen(x, bottom)) {
                return false;
            }
        }

        // Check left and right edges
        for (int y = top; y <= bottom; y++) {
            if (!isTileGreen(left, y)
                    || !isTileGreen(right, y)) {
                return false;
            }
        }

        return true;
    }

    private static boolean isTileGreen(int x, int y) {
        boolean isInside = false;

        for (int i = 0; i < redTiles.size(); i++) {
            Tuple<Integer, Integer> currentTile = redTiles.get(i);
            Tuple<Integer, Integer> nextTile = redTiles.get((i + 1) % redTiles.size());

            if (currentTile.getFirst() == nextTile.getFirst() && x == currentTile.getFirst()) {
                if (y >= Math.min(currentTile.getSecond(), nextTile.getSecond())
                        && y <= Math.max(currentTile.getSecond(), nextTile.getSecond())) {
                    return true;
                }
            }

            if (currentTile.getSecond() == nextTile.getSecond() && y == currentTile.getSecond()) {
                if (x >= Math.min(currentTile.getFirst(), nextTile.getFirst())
                        && x <= Math.max(currentTile.getFirst(), nextTile.getFirst())) {
                    return true;
                }
            }

            if ((currentTile.getSecond() > y) != (nextTile.getSecond() > y) && x < currentTile.getFirst()) {
                isInside = !isInside;
            }
        }

        return isInside;
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}

// 4530222458 too high