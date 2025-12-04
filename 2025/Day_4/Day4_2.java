import java.io.FileNotFoundException;
import java.util.*;
import java.util.Scanner;
import java.io.File;

public class Day4_2 {
    public static void main (String[] args) throws FileNotFoundException {
        File file = new File("input_day4_1.txt");
        Scanner sc = new Scanner(file);
        char[][] grid = new char[1000][1000];
        int row = 0;
        int column = 0;
        while (sc.hasNextLine()) {
            String layer = sc.nextLine();
            column = layer.length();
            for (int col = 0; col < layer.length(); col++) {
                grid[row][col] = layer.charAt(col);
            }
            row++;
        }
        row += 1;
        int result = 0;
        int[][] dr = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {-1, 1}, {-1, -1}, {1, -1}};
        int rollRemoved = 1;
        while (rollRemoved != 0) {
            rollRemoved = 0;
            List<List<Integer>> removedPos = new ArrayList<>();
            for (int i = 0; i < row; i++) {
                for (int j = 0; j < column; j++) {
                    if (grid[i][j] != '@') {
                        continue;
                    }
                    int nei = 0;
                    for (int[] d : dr) { 
                        int ni = i + d[0];
                        int nj = j + d[1];

                        if (ni>=0 && ni<row && nj>=0 && nj<column && (grid[ni][nj] == '@')) {
                            nei += 1;
                        }
                    }
                    if (nei < 4) {
                        result += 1;
                        removedPos.add(new ArrayList<>(Arrays.asList(i, j)));
                        rollRemoved += 1;
                    }
                }
            }
            for (List<Integer> pos : removedPos) {
                grid[pos.get(0)][pos.get(1)] = '.';
            }
        }
        System.out.println(result);

    }
    
}
