package leetcode.problems;

public class LeetCode1563 {

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        // 前缀和，用于快速求区间和
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stoneValue[i];
        }

        int[][] dp = new int[n][n];

        // i 倒序（从下往上）
        for (int i = n - 1; i >= 0; i--) {
            // j 正序（从左往右），且 i < j 才有效
            for (int j = i + 1; j < n; j++) {
                int total = prefix[j + 1] - prefix[i];
                int best = 0;

                // 枚举分割点
                for (int k = i; k < j; k++) {
                    int leftSum = prefix[k + 1] - prefix[i];
                    int rightSum = total - leftSum;
                    int cur;

                    if (leftSum < rightSum) {
                        cur = leftSum + dp[i][k];
                    } else if (leftSum > rightSum) {
                        cur = rightSum + dp[k + 1][j];
                    } else {
                        cur = leftSum + Math.max(dp[i][k], dp[k + 1][j]);
                    }

                    best = Math.max(best, cur);
                }
                dp[i][j] = best;
            }
        }

        return dp[0][n - 1];
    }
}
