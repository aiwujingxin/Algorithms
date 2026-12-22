package leetcode.problems;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/6/14 18:10
 * @see LeetCode424
 */
public class LeetCode1156 {

    public int maxRepOpt1(String text) {
        int[] total = new int[26];
        for (char c : text.toCharArray()) {
            total[c - 'a']++;
        }
        int ans = 0;
        for (char target = 'a'; target <= 'z'; target++) {
            int left = 0;
            int count = 0;
            for (int right = 0; right < text.length(); right++) {
                if (text.charAt(right) == target) {
                    count++;
                }
                while (right - left + 1 - count > 1) {
                    if (text.charAt(left) == target) {
                        count--;
                    }
                    left++;
                }
                ans = Math.max(ans, Math.min(right - left + 1, total[target - 'a']));
            }
        }
        return ans;
    }
}
