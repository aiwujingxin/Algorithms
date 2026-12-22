package leetcode.problems;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/12/20 20:24
 * @see LeetCode1143 一个字符串的最长回文子序列 = 该字符串与它的反转字符串的最长公共子序列
 */
public class LeetCode516 {

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }

    public int longestPalindromeSubseq_lcs(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return new LeetCode1143().longestCommonSubsequence(rev, s);
    }
}
