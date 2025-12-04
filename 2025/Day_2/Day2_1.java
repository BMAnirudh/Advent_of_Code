import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day2_1 {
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
            while (cur <= last) {
                long num = cur;
                List<Integer> list = new ArrayList<>();
                while (num != 0) {
                    list.add((int)(num % 10));
                    num = num / 10;
                }
                if (list.size() % 2 == 0) {
                    int x = (list.size() / 2);
                    int i = 0;
                    while (i < x) {
                        if (list.get(i) != list.get(x+i)) {
                            break;
                        }
                        i += 1;
                    }
                    if (i == x) {
                        result += cur;
                    }
                }
                cur += 1;
            }

        }
        System.out.println(result);
        
    }
}
