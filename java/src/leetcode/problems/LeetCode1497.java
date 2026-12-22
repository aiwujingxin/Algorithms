package leetcode.problems;

public class LeetCode1497 {

    public boolean canArrange(int[] arr, int k) {
        int[] remainderCount = new int[k];
        for (int num : arr) {
            int remainder = ((num % k) + k) % k;
            remainderCount[remainder]++;
        }
        for (int i = 0; i < k; i++) {
            if (i == 0) {
                if (remainderCount[i] % 2 != 0) {
                    return false;
                }
            } else {
                if (remainderCount[i] != remainderCount[k - i]) {
                    return false;
                }
            }
        }
        return true;
    }
}
