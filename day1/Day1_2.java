package day1;

import java.time.Duration;
import java.time.Instant;
import java.util.LinkedList;

import library.FileOpener;

public class Day1_2 {

    private static LinkedList<String> data = new LinkedList<>();

    private static void run() {
        String dataArray[] = FileOpener.opener(1, true).nextLine().split(" ");

        for (String dat : dataArray) {
            data.add(dat);
        }

        IO.println(dataArray);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}