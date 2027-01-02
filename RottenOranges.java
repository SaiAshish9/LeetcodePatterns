import java.util.*;

public class Main {

    private static int[][] DIRECTIONS = {
        {0, 1},
        {1, 0},
        {0, -1},
        {-1, 0}
    };

    private static int bfs(int[][] oranges) {
        int m = oranges.length;
        int n = oranges[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        int fresh = 0;
        int minutes = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (oranges[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
                else if (oranges[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                int row = curr[0];
                int col = curr[1];

                for (int[] direction : DIRECTIONS) {

                    int newRow = row + direction[0];
                    int newCol = col + direction[1];

                    if (newRow >= 0 && newRow < m &&
                        newCol >= 0 && newCol < n &&
                        oranges[newRow][newCol] == 1) {

                        oranges[newRow][newCol] = 2;
                        fresh--;
                        queue.add(new int[]{newRow, newCol});
                    }
                }
            }

            minutes++;
        }

        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {

        int[][] oranges = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };

        System.out.println(bfs(oranges));
    }
}
