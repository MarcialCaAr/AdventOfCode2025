package day8;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

import library.FileOpener;
import library.Triple;
import library.Tuple;

public class Day8 {

    private static final int CONNECTED_PAIRS = 1000;
    private static final int MULTIPLIED_GROUPS = 3;

    private static ArrayList<Triple<Long, Long, Long>> junctionBoxes = new ArrayList<>();
    private static ArrayList<Tuple<Double, Tuple<Long, Long>>> costs = new ArrayList<>();
    private static ArrayList<HashSet<Long>> junctionBoxGroups = new ArrayList<>();

    private static void run() {
        ArrayList<String> input = FileOpener.streamOpener(8, false);

        // costs = new double[input.size()][input.size()];

        for (String line : input) {
            String[] boxCoordinates = line.split(",");
            junctionBoxes.add(new Triple<>(Long.parseLong(boxCoordinates[0]), Long.parseLong(boxCoordinates[1]),
                    Long.parseLong(boxCoordinates[2])));
        }

        for (int i = 0; i < junctionBoxes.size(); i++) {
            for (int j = i; j < junctionBoxes.size(); j++) {
                if (j == i)
                    continue;
                // costs[i][j] = getDistance(junctionBoxes.get(i), junctionBoxes.get(j));
                Double distance = getDistance(junctionBoxes.get(i), junctionBoxes.get(j));
                costs.add(new Tuple<>(distance, new Tuple<>((long) i, (long) j)));
            }
        }

        costs.sort(Comparator.comparingDouble(cost -> cost.getFirst()));

        for (int i = 0; i < CONNECTED_PAIRS; i++) {
            getJuntionGroups(i);
        }

        junctionBoxGroups.sort(Comparator.comparingInt(HashSet<Long>::size).reversed());
        int res = 1;
        for(int i = 0; i < MULTIPLIED_GROUPS; i++){
            res *= junctionBoxGroups.get(i).size();
            // System.out.println(junctionBoxGroups.get(i).size());
        }

        // PrintingFormats.printBoardHorizontal(costs);
        // System.out.println(junctionBoxes);
        // System.out.println(costs);
        // System.out.println(junctionBoxGroups);
        System.out.println(res);
    }

    private static void getJuntionGroups(int costIndex) {
        long index1 = costs.get(costIndex).getSecond().getFirst();
        long index2 = costs.get(costIndex).getSecond().getSecond();

        int groupIndex1 = -1, groupIndex2 = -1;
         
        for (int i = 0; i < junctionBoxGroups.size(); i++) {
            if (junctionBoxGroups.get(i).contains(index1)) groupIndex1 = i;
            if (junctionBoxGroups.get(i).contains(index2)) groupIndex2 = i;
        }

        if(groupIndex1 != -1 && groupIndex1 == groupIndex2) return;

        if(groupIndex1 == -1 && groupIndex2 == -1){
            junctionBoxGroups.add(new HashSet<>(List.of(costs.get(costIndex).getSecond().getFirst(), costs.get(costIndex).getSecond().getSecond())));
            return;
        }
        if(groupIndex1 != -1 && groupIndex2 != -1) {
            junctionBoxGroups.get(groupIndex1).addAll(junctionBoxGroups.get(groupIndex2));
            junctionBoxGroups.remove(groupIndex2);
            return;
        }
        if(groupIndex1 == -1){
            junctionBoxGroups.get(groupIndex2).add(index1);
        } else {
            junctionBoxGroups.get(groupIndex1).add(index2);
        }
    }

    private static Double getDistance(Triple<Long, Long, Long> box1, Triple<Long, Long, Long> box2) {
        return Math.sqrt(
                Math.pow((box1.getFirst() - box2.getFirst()), 2)
                        + Math.pow((box1.getSecond() - box2.getSecond()), 2)
                        + Math.pow((box1.getThird() - box2.getThird()), 2));
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}

// 200 too low
// 250 too low
// 1600 too low