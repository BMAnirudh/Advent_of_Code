import java.io.*;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.*;
import java.util.Scanner;

public class Day5_1 {
    public static void main (String[] args) throws Exception {
        File file = new File("input_day5_1.txt");
        Scanner sc = new Scanner(file);
        List<List<Long>> fresh = new ArrayList<>();
        List<List<Long>> newFresh = new ArrayList<>();
        List<Long> ids = new ArrayList<>();

        while (sc.hasNextLine()) {
            String input = sc.nextLine();
            if (input == "") {
                break;
            }
            String[] range = input.split("-");
            long start = Long.parseLong(range[0]);
            long end = Long.parseLong(range[1]);
            fresh.add(new ArrayList<Long>(Arrays.asList(start, end)));

        }

        while (sc.hasNextLine()) {
            ids.add(Long.parseLong(sc.nextLine()));
        }
        sc.close();

        fresh.sort((a, b) -> Long.compare(a.get(0), b.get(0)));
        newFresh.add(fresh.get(0));

        for (int i = 1; i < fresh.size(); i++) {
            Long a = fresh.get(i-1).get(0);
            Long b = fresh.get(i-1).get(1);
            Long c = fresh.get(i).get(0);
            Long d = fresh.get(i).get(1);
            if (b>=c) {
                if (b<d) {
                    newFresh.get(newFresh.size() - 1).set(1, d);
                }
                else {
                    newFresh.get(newFresh.size() - 1).set(1, b);
                }
            }
            else {
                newFresh.add(fresh.get(i));
            }
        }


        int result = 0;

        for (Long id: ids) {
            for (List<Long> range: newFresh) {
                if (range.get(0) <= id && range.get(1) >= id) {
                    result += 1;
                    break;
                }
            }
        }
        System.out.println(result);
    }
}