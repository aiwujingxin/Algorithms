package leetcode.problems;

public class LeetCode2029 {


    public boolean stoneGameIX(int[] stones) {
        int[] count = new int[3];
        for (int stone : stones) {
            count[stone % 3]++;
        }
        int zero = count[0];
        int one = count[1];
        int two = count[2];
        // 0 类石子的数量为偶数：
        // Alice 只需要保证 1、2 两类都存在。
        if (zero % 2 == 0) {
            return one > 0 && two > 0;
        }
        // 0 类石子的数量为奇数：
        // 1、2 两类数量必须相差至少 3。
        return Math.abs(one - two) > 2;
    }
}
