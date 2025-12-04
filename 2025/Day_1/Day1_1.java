import java.io.BufferedReader;
import java.io.FileReader;

public class Day1_1 {
    public static void main(String[] args) throws Exception {
        int curPointer = 50;
        BufferedReader br = new BufferedReader(new FileReader("input_day1_1.txt"));
        String rotation;
        int result = 0;

        while (true) {
            rotation = br.readLine();
            if (rotation == null) {
                break;
            }
            int dist = Integer.parseInt(rotation.substring(1));
            if(rotation.charAt(0) == 'L') {
                curPointer -= dist;
            }
            else{
                curPointer += dist;
            }
            curPointer %= 100;
            if(curPointer == 0) {
                result += 1;
            }
        }
        System.out.println(result);

        br.close();
        
    }
}

