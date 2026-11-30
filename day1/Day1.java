package day1;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day1 {

    private static int dial = 50;
    private static int password = 0;

    private static void run() throws NumberFormatException {
        ArrayList<String> dataArray = (ArrayList<String>) FileOpener.streamOpener(1, false);

        for (String dat : dataArray) {
            char direction = dat.charAt(0);
            int steps = Integer.parseInt(dat.substring(1));
            steps = steps % 100;
            if (direction == 'L') {
                if (dial - steps < 0) {
                    dial = 100 + (dial - steps);
                } else {
                    dial -= steps;
                }
            } else {
                if (dial + steps > 100) {
                    dial = (dial + steps) - 100;
                } else {
                    dial += steps;
                }
            }
            //IO.println(dial);
            if (dial == 0 || dial == 100) {
                password++;
            }
        }

        //IO.println(dial);
        IO.println(password);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}