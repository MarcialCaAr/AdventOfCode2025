package day4;

import java.time.Duration;
import java.time.Instant;

import library.FileOpener;

public class Day4 {

    private static char[][] board;

    private static void run() {
        board = FileOpener.streamOpener(4, true).stream().map(String::toCharArray).toArray(char[][]::new);


        int sum = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if(board[i][j] == '@' && isValid(board, i, j)){
                    sum++;
                }
            }
        }
        System.out.println(sum);
    }

    
    private static boolean isValid(char[][] currentBoard, int row, int col) {
        int nearRolls = 0;
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if(i < 0 || i >= currentBoard.length || j < 0 || j >= currentBoard[i].length) {
                    continue;
                }
                if(i == row && j == col) {
                    continue;
                }
                if(currentBoard[i][j] == '@') {
                    nearRolls++;
                }
            }
        }
        if(nearRolls < 4) {
            return true;
        }
        return false;
    }



    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
