package day1;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day1_2 {

    public static int dial = 50;
    public static int password = 0;

    private static void run() throws NumberFormatException {
        ArrayList<String> dataArray = (ArrayList<String>) FileOpener.streamOpener(1, false);

        for (String dat : dataArray) {
            char direction = dat.charAt(0);
            int steps = Integer.parseInt(dat.substring(1));

            // Each full turn reaches zero once, regardless of the starting position.
            password += steps / 100;
            steps %= 100;

            if (direction == 'L') {
                // Starting at zero does not count as reaching zero on a click.
                if (dial != 0 && steps >= dial) {
                    password++;
                }
                dial = Math.floorMod(dial - steps, 100);
            } else {
                dial += steps;
                password += dial / 100;
                dial = dial % 100;
            }
            //IO.println(dial);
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
