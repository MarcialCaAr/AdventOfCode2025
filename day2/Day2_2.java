package day2;

import java.time.Duration;
import java.time.Instant;
import java.util.HashSet;
import java.util.LinkedList;

import library.FileOpener;

public class Day2_2 {

    private static LinkedList<String> data = new LinkedList<>();
    public static long total = 0;
    static HashSet<Long> patternSet = new HashSet<>();

    private static void run() throws NumberFormatException {
        String dataArray[] = FileOpener.opener(2, false).nextLine().split(",");

        for (String dat : dataArray) {
            data.add(dat);
            long firstId = Long.parseLong(dat.split("-")[0]);
            long finalId = Long.parseLong(dat.split("-")[1]);


            for (long i = firstId; i <= finalId; i++) {
                String currentId = Long.toString(i);

                for(int j = 1; j <= currentId.length()/2; j++){
                    if(currentId.length() % j != 0){
                        continue;
                    }
                    String patternCheck = currentId.substring(0, j);
                    for(int k = j; k <= currentId.length(); k+=j){
                        if(k+j > currentId.length()){
                            patternSet.add(Long.parseLong(currentId));
                            // System.out.println(currentId);
                            break;
                        }
                        if(patternCheck.equals(currentId.substring(k, k+j))){
                            continue;
                        } else {
                            break;
                        }
                        //total += i;
                    }
                }
            }
        }

        for(Long l : patternSet){
            total += l;
        }
        // System.out.println(patternSet);
        System.out.println(total);
    }

    public static void main(String[] args) {
        Instant start = Instant.now();
        run();
        Instant end = Instant.now();
        System.out.println("Runtime: " + Duration.between(start, end).toMillis() + " ms.");
    }
}
