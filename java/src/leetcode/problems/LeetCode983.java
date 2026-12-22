package leetcode.problems;

import java.util.Arrays;

public class LeetCode983 {

    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[366];
        boolean[] t = new boolean[366];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        int[] K = new int[]{1, 7, 30};
        dp[0] = 0;
        for (int d : days) {
            t[d] = true;
        }
        for (int i = 1; i < 366; i++) {
            if (!t[i]) {
                dp[i] = dp[i - 1];
                continue;
            }
            for (int k = 0; k < 3; k++) {
                dp[i] = Math.min(dp[i], dp[Math.max(i - K[k], 0)] + costs[k]);
            }
        }
        return dp[365];
    }
}
