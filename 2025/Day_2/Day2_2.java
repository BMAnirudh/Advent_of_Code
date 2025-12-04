import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day2_2 {
    public static void main(String[] args) throws FileNotFoundException{
        File file = new File("input_day2_1.txt");
        Scanner sc = new Scanner(file);

        String input = sc.nextLine();
        String[] ranges = input.split(",");
        long result = 0;
        for (String r: ranges) {
            // System.out.println(r);
            String[] range = r.split("-");
            long first = Long.parseLong(range[0]);
            long last = Long.parseLong(range[1]);

            long cur = first;
            for (cur = first; cur <= last; cur++) {
                String scur = String.valueOf(cur);
                int size = 1;
                for (;size <= scur.length()/2; size++) {
                    if (scur.length() % size != 0) {
                        continue;
                    }
                    String rep = scur.substring(0, size);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < scur.length()/size; i++) {
                        sb.append(rep);
                    }
                    if (scur.equals(sb.toString())) {
                        result += cur;
                        // System.out.println(scur + " " + sb.toString());
                        break;
                    }
                }
            }

        }
        System.out.println(result);
        
    }
}
