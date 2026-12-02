package day7;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;

import library.FileOpener;
import library.Tuple;

public class Day7 {

    private static ArrayList<Tuple<Integer, Integer>> beams = new ArrayList<>();
    private static char[][] board;
    private static HashSet<String> visited = new HashSet<>();

    private static void run() {
        board = FileOpener.streamOpener(7, false).stream().map(String::toCharArray).toArray(char[][]::new);

        getFirstBeam();

        while (!beams.isEmpty()) {
            moveBeam(beams.remove(0));
        }
        System.out.println(visited.size());
    }

    private static void moveBeam(Tuple<Integer, Integer> beam) {
        int x = beam.getFirst();
        int y = beam.getSecond();

        

        for (int i = x+1; i < board.length; i++) {
            if (board[i][y] == '^') {
                beams.remove(beam);
                visited.add(i + "-" + (y));
                visited.add(i + "-" + (y));
                beams.add(new Tuple<>(i, y-1));
                beams.add(new Tuple<>(i, y+1));
                return;
            }
        }
    }

    private static void getFirstBeam() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 'S') {
                    beams.add(new Tuple<>(i, j));
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}


// 47138 too high