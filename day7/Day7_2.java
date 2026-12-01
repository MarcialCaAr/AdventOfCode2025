package day7;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day7_2 {

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(7, true);

        for (String line : input) {
            System.out.println(line);
        }

        System.out.println(input);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
