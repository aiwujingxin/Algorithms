package leetcode.problems;

/**
 * @author wujingxinit@outlook.com
 * @date 2025/8/11 18:17
 * @description 寻找最多个互不冲突的有序边界
 */
public class LeetCode768 {
    public int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        // 1. 计算前缀最大值
        int[] leftMax = new int[n];
        leftMax[0] = arr[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], arr[i]);
        }
        // 2. 计算后缀最小值
        int[] rightMin = new int[n];
        rightMin[n - 1] = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMin[i] = Math.min(rightMin[i + 1], arr[i]);
        }
        // 3. 统计切分数
        int chunks = 1; // 至少有一块
        for (int i = 0; i < n - 1; i++) {
            // 在 i 和 i+1 之间切分
            if (leftMax[i] <= rightMin[i + 1]) {
                chunks++;
            }
        }
        return chunks;
    }
}
