import java.io.*;
import java.util.Scanner;

public class Day1_2 {
    public static void main(String[] args) throws FileNotFoundException{
        int curPointer = 50;
        File file = new File("input_day1_1.txt");
        Scanner sc = new Scanner(file);
        int result = 0;
        // int test = 20;

        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            int dist = Integer.parseInt(line.substring(1));
            if(line.charAt(0) == 'L') {
                if(dist >= curPointer && curPointer != 0) {
                    result += 1;
                }
                curPointer -= dist;
                result += Math.abs(curPointer/100);
            }
            else {
                curPointer += dist;
                result += (curPointer/100);
            }
            curPointer = Math.floorMod(curPointer, 100);
            // System.out.println(line + " " + curPointer + " " + result);
;        }
        sc.close();
        System.out.println(result);
    }
    
}
