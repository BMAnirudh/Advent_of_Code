import java.io.*;
import java.util.Scanner;

public class Day3_2 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input_day3_1.txt");
        Scanner sc = new Scanner(file);
        long result = 0;
        while (sc.hasNextLine()) {
            String bank = sc.nextLine();
            StringBuilder sb = new StringBuilder(bank.substring(0, 12));
            for (int i=12; i<bank.length(); i++) {
                char cur = bank.charAt(i);
                // System.out.println(cur);
                for (int j=0; j<12; j++) {
                    if (j<11 && sb.charAt(j) < sb.charAt(j+1)) {
                        sb.deleteCharAt(j);
                        sb.append(cur);
                        break;
                    }
                    else if (j == 11 && sb.charAt(j) < cur) {
                        sb.deleteCharAt(j);
                        sb.append(cur);
                        break;
                    }
                }
                
            }
            // System.out.println(l2 + " " + l1);
            result += Long.parseLong(sb.toString());
        }
        System.out.println(result);
    }
    
}
