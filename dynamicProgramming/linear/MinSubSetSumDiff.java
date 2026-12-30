public int minDifference(int[] arr) {
    int n = arr.length;
    int total = 0;

    for (int num : arr) {
        total += num;
    }

    int target = total / 2;

    boolean[][] dp = new boolean[n + 1][target + 1];

    for (int i = 0; i <= n; i++) {
        dp[i][0] = true;
    }

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= target; j++) {

            dp[i][j] = dp[i - 1][j];

            if (arr[i - 1] <= j) {
                dp[i][j] |= dp[i - 1][j - arr[i - 1]];
            }
        }
    }

    for (int j = target; j >= 0; j--) {
        if (dp[n][j]) {
            return total - 2 * j;
        }
    }

    return total;
}
