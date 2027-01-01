import java.util.*;

public class Main {
    static Map<String, int[]> DIRECTIONS = Map.of(
      "R", new int[]{0,  1},
      "D", new int[]{1,  0},
      "L", new int[]{0, -1},
      "U", new int[]{-1, 0}
    );
    
    private static void process(String[][] arr, boolean[][] visited, int row, int col, int m, int n, boolean[] result) {
        if (row < 0 || row >= m || col < 0 || col >= n || visited[row][col]) {
            return;
        }
        String direction = arr[row][col];
        if (row == m -1 && col == n -1){
            result[0] = true;
            return;
        }
        visited[row][col] = true;
        int[] next = DIRECTIONS.get(direction);
        int nextRow = row + next[0];
        int nextCol = col + next[1];
        
        if (nextRow < 0 || nextRow >= m || nextCol < 0 || nextCol >= n || visited[nextRow][nextCol]) {
            return;
        }
        process(arr, visited, nextRow, nextCol, m, n, result);
    }
    
    public static void main(String[] args) {
        String[][] arr = {
           {
               "R", "R", "R", "D"
           },
           {
               "R", "R", "L", "D"
           },
           {
               "D", "R", "R", "D"
           },
           {
               "L", "L", "R", "D"
           }
        };    
        
        int m = arr.length;
        int n = arr[0].length;
        boolean[] result = new boolean[1];
        boolean[][] visited = new boolean[m][n];
        process(arr, visited, 0, 0, m, n, result);
        System.out.println(result[0]);
    }
    
}
