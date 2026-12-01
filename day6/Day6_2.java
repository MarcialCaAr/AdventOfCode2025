package day6;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;

public class Day6_2 {

    private static char[][] board;

    private static void run() {
        board = FileOpener.streamOpener(6, false).stream().map(String::toCharArray).toArray(char[][]::new);

        ArrayList<ArrayList<Integer>> columnNumbers = new ArrayList<>();

        long res = 0;
        ArrayList<Integer> currentColumn = new ArrayList<>();
        for (int i = 0; i < board[0].length; i++) {
            // boolean isSum = "+".equals(board[board.length - 1][i]);
            boolean isEmptyColumn = true;
            for (int j = 0; j < board.length - 1; j++) {
                if (board[j][i] == ' ') {
                    continue;
                } else {
                    isEmptyColumn = false;
                    break;
                }
            }
            if (isEmptyColumn) {
                columnNumbers.add(currentColumn);
                currentColumn = new ArrayList<>();
                continue;
            }
            String currentNum = "";
            for (int j = 0; j < board.length - 1; j++) {
                if (board[j][i] == ' ') {
                    continue;
                } else {
                    currentNum += board[j][i];
                }
                //System.out.print(board[j][i] + " ");
            }
            //res += columnSum;
            if(!currentNum.isEmpty())
                currentColumn.add(Integer.parseInt(currentNum));
            //System.out.println();
        }
        columnNumbers.add(currentColumn);

        String operations = new String(board[board.length - 1]).replaceAll(" ", "");
        int currentColumnIndex = 0;
        for (ArrayList<Integer> column : columnNumbers) {
            boolean isSum = operations.charAt(currentColumnIndex++) == '+';
            Long columnSum = (long) (isSum ? 0 : 1);
            for (Integer num : column) {
                if(isSum) {
                    columnSum += num;
                } else {
                    columnSum *= num;
                }
            }
            // System.out.println("Column " + currentColumnIndex + ": " + columnSum);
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