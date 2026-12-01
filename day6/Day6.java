package day6;

import java.time.Duration;
import java.time.Instant;

import library.FileOpener;

public class Day6 {

    private static void run() {
        String[][] board = FileOpener.streamOpener(6, false).stream().map(line -> line.trim().split("\\s+")).toArray(String[][]::new);

        long res = 0;
        for (int i = 0; i < board[0].length; i++) {
            boolean isSum = "+".equals(board[board.length - 1][i]);
            long columnSum = isSum ? 0 : 1;
            for (int j = 0; j < board.length - 1; j++) {
                if (isSum) {
                    columnSum += Integer.parseInt(board[j][i]);
                } else {
                    columnSum *= Integer.parseInt(board[j][i]);
                }
            }
            res += columnSum;
        }
        System.out.println(res);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
