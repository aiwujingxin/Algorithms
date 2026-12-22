package leetcode.problems;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/12/5 23:17
 */
public class LeetCode1510 {

    private Boolean[] memo;        // true: 必胜, false: 必败, null: 未计算

    public boolean winnerSquareGame(int n) {
        memo = new Boolean[n + 1];
        return canWin(n);
    }

    private boolean canWin(int n) {
        if (n == 0) {
            return false;          // 无子可取，当前玩家输
        }
        if (memo[n] != null) {
            return memo[n];
        }
        // 枚举所有可取的平方数
        for (int k = 1; k * k <= n; k++) {
            int remaining = n - k * k;
            // 如果存在一个后继让对手必败，则当前必胜
            if (!canWin(remaining)) {
                memo[n] = true;
                return true;
            }
        }
        memo[n] = false;           // 所有走法都让对手必胜，当前必败
        return false;
    }
}
