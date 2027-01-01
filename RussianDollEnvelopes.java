import java.util.*;

public class Main {

    private static int processheights(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;

        int[] dp = new int[m];
        Arrays.fill(dp, 1);

        Arrays.sort(arr, (a,b) -> a[0] != b[0] ? a[1] - b[1] : a[0] - b[0]);

        for (int i=0;i<m;i++){
            for(int j=0;j<n;j++) {
                if (arr[i][1] > arr[j][1] && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                }
            }
        }

        int max = -1;
        for (int i=0;i<m;i++){
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    private static int process(int[][] arr) {
        int m = arr.length;
        int n = arr[0].length;

        int[] dp = new int[m];
        Arrays.fill(dp, 1);

        Arrays.sort(arr, (a,b) -> a[0] != b[0] ? a[1] - b[1] : a[0] - b[0]);

        for (int i=0;i<m;i++){
            for(int j=0;j<n;j++) {
                if (arr[i][0] > arr[j][0] && arr[i][1] > arr[j][1] && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                }
            }
        }

        int max = -1;
        for (int i=0;i<m;i++){
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    public static void main(String[] args) {
        int[][] arr = {
            {5, 4},
            {6, 4},
            {6, 7}, 
            {2, 3}
        };
        System.out.println(processheights(arr));
        System.out.println(process(arr));
    }
    
}
