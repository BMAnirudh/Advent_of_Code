import java.io.*;
import java.util.Scanner;

public class Day3_1 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input_day3_1.txt");
        Scanner sc = new Scanner(file);
        int result = 0;
        while (sc.hasNextLine()) {
            String bank = sc.nextLine();
            int l2 = 0;
            int l1 = 0;
            for (int i=0; i<bank.length(); i++) {
                int cur = (int)bank.charAt(i) - (int)'0';
                // System.out.println(cur);
                if (l2 < l1) {
                    l2 = l1;
                    l1 = cur;
                }
                else if (cur > l1) {
                    l1 = cur;
                }
            }
            // System.out.println(l2 + " " + l1);
            result += (10*l2 + l1);
        }
        System.out.println(result);
    }
    
}
