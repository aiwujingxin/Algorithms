package knowledge.algorithms.greedy.problems;

import java.util.Arrays;

/**
 * 0/1 背包按价值密度贪心的失败示例，不是精确的 0/1 背包求解器。
 * 按价值 / 成本降序选择能放下的整件物品，仅在物品可任意切分的分数背包中
 * 才能由价值密度顺序保证最优；此处仍按整件选取，故特意保留反例算法。
 *
 * <p>反例：成本 C = [10, 20, 30]，价值 W = [60, 100, 120]，容量 V = 50。
 * 本方法依次选前两件，返回 160；选择后两件才是最优解 220。
 * 因此不实现 ZeroOnePack 接口，避免被当作正确解法参与对拍。</p>
 */
public class Backpack {

    /**
     * 按密度选择整件物品，返回该启发式方案的价值，不保证最大价值。
     * C、W 等长，成本为正整数、价值与容量非负；不修改输入数组。
     */
    public int backPack(int[] C, int[] W, int V) {
        int sum = 0;
        int N = W.length;
        double[][] goods = new double[N][];
        for (int i = 0; i < N; i++) {
            goods[i] = new double[]{(double) C[i], (double) W[i], (double) W[i] / (double) C[i]};
        }
        Arrays.sort(goods, ((o1, o2) -> Double.compare(o2[2], o1[2])));
        for (int i = 0; i < N; i++) {
            if (V >= goods[i][0]) {
                sum += (int) goods[i][1];
                V -= (int) goods[i][0];
            }
        }
        return sum;
    }
}
