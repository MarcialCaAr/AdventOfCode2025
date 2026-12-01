package day4;

import java.time.Duration;
import java.time.Instant;

import library.FileOpener;

public class Day4_2 {

    private static char[][] board;

    private static void run() {
        board = FileOpener.streamOpener(4, false).stream().map(String::toCharArray).toArray(char[][]::new);


        int sum = 0;
        int removedRolls = 1;
        while(true) {
            char[][] boardCopy = new char[board.length][];
            for (int i = 0; i < board.length; i++) {
                boardCopy[i] = board[i].clone();
            }
            removedRolls = countRemovableRolls(boardCopy);
            if(removedRolls <= 0) {
                break;
            }
            sum += removedRolls;
        }

        System.out.println(sum);
    }

    private static int countRemovableRolls(char[][] currentBoard){
        int sum = 0;
        for (int i = 0; i < currentBoard.length; i++) {
            for (int j = 0; j < currentBoard[i].length; j++) {
                if(currentBoard[i][j] == '@' && isValid(currentBoard, i, j)){
                    sum++;
                    board[i][j] = '.';
                }
            }
        }
        return sum;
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
