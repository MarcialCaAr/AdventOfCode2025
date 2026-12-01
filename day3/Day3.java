package day3;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day3 {

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(3, false);

        int sum = 0;
        for (String line : input) {
            int num1 = 0, num2 = 0;
            int position1 = getHighernumberPosition(line, 0);
            num1 = Integer.parseInt(String.valueOf(line.charAt(position1)));
            int position2 = getHighernumberPosition(line, position1 + 1);
            if (line.charAt(line.length()-1) > line.charAt(position2)) {
                position2 = line.length()-1;
            }
            num2 = Integer.parseInt(String.valueOf(line.charAt(position2)));
            //System.out.println(num1 + "" + num2);
            sum += Integer.parseInt(num1 + "" + num2);
        }
        System.out.println(sum);
    }

    private static int getHighernumberPosition(String line, int initialPosition) {
        int higherNumber = 0;
        int position = initialPosition;
        for (int i = initialPosition; i < line.length()-1; i++) {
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
