package day7;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;

import library.FileOpener;
import library.Tuple;

public class Day7_2 {

    private static char[][] board;
    private static HashMap<String, Long> visited = new HashMap<>();
    private static long solution1 = 0;

    private static void run() {
        board = FileOpener.streamOpener(7, false).stream().map(String::toCharArray).toArray(char[][]::new);


        System.out.println(moveBeam(getFirstBeam()));
        System.out.println(solution1);
    }

    private static long moveBeam(Tuple<Integer, Integer> beam) {
        int x = beam.getFirst();
        int y = beam.getSecond();

        for (int i = x + 1; i < board.length; i++) {
            if (board[i][y] == '^') {
                if (visited.containsKey(i + "-" + y)) {
                    return visited.get(i + "-" + y);
                }

                solution1++;
                visited.put(i + "-" + y, (moveBeam(new Tuple<>(i, y - 1)) + moveBeam(new Tuple<>(i, y + 1))));
                return visited.get(i + "-" + y);
            }
        }
        return 1;
    }

    private static Tuple<Integer, Integer> getFirstBeam() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 'S') {
                    //beams.add();
                    return new Tuple<>(i, j);
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}


// 1870027164 too low