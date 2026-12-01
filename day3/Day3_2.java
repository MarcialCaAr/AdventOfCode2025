package day3;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day3_2 {

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(3, false);

        long sum = 0;
        int position;
        for (String line : input) {
            position = -1;
            String batteryBank = "";
            for (int i = 11; i >= 0; i--) {
                position = getHighernumberPosition(line, position+1, line.length()-i);
                batteryBank += line.charAt(position);
            }
            // System.out.println(batteryBank);
            sum += Long.parseLong(batteryBank);
        }
        System.out.println(sum);
    }

    private static int getHighernumberPosition(String line, int initialPosition, int finalPosition) {
        int higherNumber = 0;
        int position = initialPosition;
        for (int i = initialPosition; i < finalPosition; i++) {
             int currentNumber = Integer.parseInt(String.valueOf(line.charAt(i)));
            if (currentNumber > higherNumber) {
                higherNumber = currentNumber;
                position = i;
            }
        }
        return position;
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
