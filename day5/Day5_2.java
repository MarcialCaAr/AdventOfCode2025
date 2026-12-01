package day5;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

import library.FileOpener;
import library.Tuple;

public class Day5_2 {

    private static ArrayList<Tuple<Long, Long>> freshRanges = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(5, false);

        long quantityFreshIngredients = 0;
        for (String line : input) {
            if (line.isEmpty()) {
                break;
            }

            String[] parts = line.split("-");
            Long start = Long.parseLong(parts[0]);
            Long end = Long.parseLong(parts[1]);

            freshRanges.add(new Tuple<Long, Long>(start, end));
        }

        freshRanges.sort((a, b) -> a.getFirst().compareTo(b.getFirst()));

        int rangeIndex = 0;
        while(rangeIndex < freshRanges.size() - 1) {
            Tuple<Long, Long> currentRange = freshRanges.get(rangeIndex);
            Tuple<Long, Long> nextRange = freshRanges.get(rangeIndex + 1);

            if (currentRange.getSecond() >= nextRange.getFirst() && currentRange.getFirst() <= nextRange.getSecond()) {
                // Merge the two ranges
                Long newStart = currentRange.getFirst();
                Long newEnd = Math.max(currentRange.getSecond(), nextRange.getSecond());
                Tuple<Long, Long> mergedRange = new Tuple<>(newStart, newEnd);

                // Replace the current range with the merged range and remove the next range
                freshRanges.set(rangeIndex, mergedRange);
                freshRanges.remove(rangeIndex + 1);
            } else {
                rangeIndex++;
            }
        }

        for (Tuple<Long, Long> range : freshRanges) {
            quantityFreshIngredients += (range.getSecond() - range.getFirst() + 1);
        }


        // System.out.println(freshRanges);
        System.out.println(quantityFreshIngredients);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}