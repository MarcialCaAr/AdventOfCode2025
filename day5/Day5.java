package day5;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;
import library.Tuple;

public class Day5 {

    private static ArrayList<Tuple<Long, Long>> freshRanges = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(5, false);

        int sum = 0;
        for (String line : input) {
            if(line.contains("-")){
                String[] parts = line.split("-");
                Long start = Long.parseLong(parts[0].split(",")[0]);
                Long end = Long.parseLong(parts[1].split(",")[0]);

                freshRanges.add(new Tuple<Long, Long>(start, end));

                //System.out.println("Start: " + start + ", End: " + end);

                continue;
            }
            if(line.isEmpty()){
                continue;
            }

            Long ingredient = Long.parseLong(line);
            for(Tuple<Long, Long> range : freshRanges){
                if(ingredient >= range.getFirst() && ingredient <= range.getSecond()){
                    //System.out.println("Ingredient " + ingredient + " is fresh.");
                    sum++;
                    // System.out.println("Ingredient " + ingredient + " is fresh.");
                    break;
                }
            }
        }

        System.out.println(sum);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
