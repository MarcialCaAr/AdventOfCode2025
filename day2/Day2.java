package day2;

import java.time.Duration;
import java.time.Instant;
import java.util.LinkedList;

import library.FileOpener;

public class Day2 {

    private static LinkedList<String> data = new LinkedList<>();
    public static long total = 0;

    private static void run() {
        String dataArray[] = FileOpener.opener(2, false).nextLine().split(",");

        for (String dat : dataArray) {
            data.add(dat);
            long firstId = Long.parseLong(dat.split("-")[0]);
            long finalId = Long.parseLong(dat.split("-")[1]);


            for (long i = firstId; i <= finalId; i++) {
                String currentId = Long.toString(i);

                if(currentId.substring(0,currentId.length()/2).equals(currentId.substring(currentId.length()/2))) {
                    //System.out.println(currentId);
                    total += i;
                }
            }
        }

        //System.out.println(dataArray);
        System.out.println(total);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
