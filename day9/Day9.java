package day9;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;

import library.FileOpener;
import library.Tuple;

public class Day9 {

    private static ArrayList<Tuple<Long, Long>> redTiles = new ArrayList<>();
    private static ArrayList<Long> squareSizes = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(9, true);


        for (String line : input) {
            String coords[] = line.split(",");
            redTiles.add(new Tuple<Long, Long>(Long.parseLong(coords[0]), Long.parseLong(coords[1])));
        }

        for (int i = 0; i < redTiles.size(); i++) {
            for (int j = i; j < redTiles.size(); j++) {
                long x = (Math.abs(redTiles.get(i).getFirst() - redTiles.get(j).getFirst()) + 1);
                long y = (Math.abs(redTiles.get(i).getSecond() - redTiles.get(j).getSecond()) + 1);
                
                squareSizes.add(x * y);
            }
        }

        squareSizes.sort(Comparator.reverseOrder());
        // System.out.println(squareSizes);
        // System.out.println(input);
        System.out.println(squareSizes.get(0));
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
