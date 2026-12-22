package leetcode.problems;

import java.util.Arrays;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/11/9 16:26
 * @see LeetCode516 最少插入次数 = 字符串长度 - 最长回文子序列长度
 */
public class LeetCode1312 {

    public int minInsertions(String s) {
        return s.length() - new LeetCode516().longestPalindromeSubseq(s);
    }


    class Solution_DP {
        public int minInsertions(String s) {
            int n = s.length();
            int[][] dp = new int[n][n];
            // i 从后往前遍历，j 从 i+1 开始往后遍历
            for (int i = n - 2; i >= 0; i--) {
                for (int j = i + 1; j < n; j++) {
                    // 如果区间长度为 2 且不相等，需要插入 1 个
                    if (j == i + 1) {
                        dp[i][j] = (s.charAt(i) == s.charAt(j)) ? 0 : 1;
                    } else {
                        // 两端相等，直接取内部结果
                        if (s.charAt(i) == s.charAt(j)) {
                            dp[i][j] = dp[i + 1][j - 1];
                        } else {
                            // 否则去掉左端点或右端点，取最小值 + 1
                            dp[i][j] = Math.min(dp[i + 1][j], dp[i][j - 1]) + 1;
                        }
                    }
                }
            }

            return dp[0][n - 1];
        }
    }

    class Solution_DFS {
        private int[][] memo;

        public int minInsertions(String s) {
            int n = s.length();
            memo = new int[n][n];
            for (int i = 0; i < n; i++) {
                Arrays.fill(memo[i], -1);
            }
            return dfs(s, 0, n - 1);
        }

        private int dfs(String s, int left, int right) {
            // 1. 退出条件
            // (a) 如果区间长度为 1，结果是 0
            if (left >= right) {
                return 0;
            }
            // (b) 如果区间长度为 2 且不相等，就需要插入 1 个
            if (right - left == 1) {
                return (s.charAt(left) == s.charAt(right)) ? 0 : 1;
            }
            // 记忆化检查
            if (memo[left][right] != -1) {
                return memo[left][right];
            }
            // 2. 递归逻辑
            int result;
            // 如果两端字符相等，直接缩小范围
            if (s.charAt(left) == s.charAt(right)) {
                result = dfs(s, left + 1, right - 1);
            } else {
                // 否则，去掉左端点或右端点，取最小值，然后 +1（插入一个字符）
                result = Math.min(dfs(s, left + 1, right), dfs(s, left, right - 1)) + 1;
            }
            memo[left][right] = result;
            return result;
        }
    }
}
