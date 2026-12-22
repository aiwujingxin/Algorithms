package knowledge.algorithms.greedy.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 贪心的具体模型模板：每个方法对应独立的目标、约束和不变量。
 * 排序、堆和栈只是实现工具，不能据此把不同问题直接套入同一算法。
 * 相关分类和证明见同目录上级的 Greedy.md。
 *
 * @author wujingxinit@outlook.com
 * @date 7/19/26 16:29
 */
public class GreedyTemplates {

    /**
     * 不相交区间选择（435 / 活动选择）：按右端点升序，优先选择最早结束的区间。
     * 将最优解中的首个区间换成最早结束的区间，不会减少后续可选区间。
     *
     * <p>输入为非空半开区间 [start, end)，start &lt; end；端点相接允许共存。
     * 原地排序 intervals。452 的闭区间选点和 646 的严格数对链需另设端点规则，
     * 区间合并与最少覆盖也不使用这个状态更新。</p>
     *
     * @return 最多可以选择的互不重叠区间数
     * @see MaxActivity
     * @see MinCover
     */
    public int maxNonOverlappingIntervals(int[][] intervals) {
        return new MaxActivity().maxActivities(intervals);
    }

    /**
     * 撤销已选元素（630）：courses[i] = [duration, deadline]，两项均为正整数。
     * 原地按截止时间排序；先接纳当前课程，若总耗时超过它的截止时间，
     * 撤销已选课程中耗时最长的一门，以最小总耗时保留当前最多课程数。
     *
     * <p>约束是每门课程自己的 deadline，不是所有任务共用一个固定容量。
     * 按 deadline 非递减处理后，每次只需撤销一门：撤销的耗时至少为新课程的耗时，
     * 剩余总耗时不超过接纳新课程前的可行总耗时。</p>
     *
     * @return 能按时完成的最多课程数
     */
    public int maxCourses(int[][] courses) {
        Arrays.sort(courses, Comparator.comparingInt(course -> course[1]));
        PriorityQueue<Integer> selected = new PriorityQueue<>(Comparator.reverseOrder());
        long totalDuration = 0;
        for (int[] course : courses) {
            totalDuration += course[0];
            selected.offer(course[0]);
            if (totalDuration > course[1]) {
                totalDuration -= selected.poll();
            }
        }
        return selected.size();
    }

    /**
     * 历史候选延迟补选（871）：stations[i] = [position, fuel]，按 position 升序给出。
     * target、startFuel、position、fuel 均非负；油箱无容量限制，每单位油行驶一单位距离。
     * 不修改输入。
     *
     * <p>reach 表示已决定加油后能到达的最远位置；堆中保存经过但尚未选用的加油站。
     * 到不了终点时，从这些站里补选油量最大的一个，一次加油带来最大的延伸。
     * 这是延迟决定是否使用历史候选，并不是删除已选集合中的最差元素。</p>
     *
     * @return 最少加油次数；无法到达时返回 -1
     */
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        long reach = startFuel;
        int index = 0;
        int stops = 0;
        PriorityQueue<Integer> candidates = new PriorityQueue<>(Comparator.reverseOrder());
        while (reach < target) {
            while (index < stations.length && stations[index][0] <= reach) {
                candidates.offer(stations[index++][1]);
            }
            if (candidates.isEmpty()) {
                return -1;
            }
            reach += candidates.poll();
            stops++;
        }
        return stops;
    }

    /**
     * 边界多源泛洪（407）：输入为非负高度的矩形网格，不修改输入。
     * 所有外边界同时入最小堆，每次从当前最低的有效边界向内扩展。
     * 堆元素是 [有效边界高度, 行, 列]，邻居的新边界高度为 max(当前边界高度, 邻居地面高度)。
     *
     * <p>最低边界确定邻居的最低泄水高度，因此邻居首次入堆即可标记访问。
     * 此规则依赖本模型的地形高度和多源边界；1631 使用相邻高度差作为边权，
     * 需要独立的最小瓶颈路径松弛，不能直接套用本方法。</p>
     *
     * @return 总蓄水量；使用 long 避免多个格子的水量累加溢出
     */
    public long trapRainWater(int[][] heights) {
        int rows = heights.length;
        if (rows < 3) {
            return 0;
        }
        int columns = heights[0].length;
        if (columns < 3) {
            return 0;
        }
        PriorityQueue<int[]> boundary = new PriorityQueue<>(Comparator.comparingInt(cell -> cell[0]));
        boolean[][] visited = new boolean[rows][columns];
        for (int row = 0; row < rows; row++) {
            boundary.offer(new int[]{heights[row][0], row, 0});
            boundary.offer(new int[]{heights[row][columns - 1], row, columns - 1});
            visited[row][0] = true;
            visited[row][columns - 1] = true;
        }
        for (int column = 1; column < columns - 1; column++) {
            boundary.offer(new int[]{heights[0][column], 0, column});
            boundary.offer(new int[]{heights[rows - 1][column], rows - 1, column});
            visited[0][column] = true;
            visited[rows - 1][column] = true;
        }

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        long water = 0;
        while (!boundary.isEmpty()) {
            int[] cell = boundary.poll();
            int level = cell[0];
            for (int[] direction : directions) {
                int row = cell[1] + direction[0];
                int column = cell[2] + direction[1];
                if (row < 0 || row >= rows || column < 0 || column >= columns || visited[row][column]) {
                    continue;
                }
                visited[row][column] = true;
                int height = heights[row][column];
                if (height < level) {
                    water += (long) level - height;
                }
                boundary.offer(new int[]{Math.max(level, height), row, column});
            }
        }
        return water;
    }

    /**
     * 删除预算下的最小字典序子序列（402 / 1673 的选择步骤）：恰好删除 k 个字符，
     * 保持剩余字符的相对顺序。字典序按 Java char 比较；结果保留前导零，
     * 若用于 402，还需另做前导零清理和空串转 "0" 的数值规范化。
     *
     * <p>只要还有删除预算，就弹出比当前字符大的栈顶，使较小字符尽可能靠前。
     * 预算耗尽后栈不一定单调；若扫描结束仍有预算，栈才必然非递减，可删除尾部。
     * 316 的约束是每种字符恰好一次，需检查剩余频次和已选集合，不适用固定删除预算。</p>
     *
     * @throws IllegalArgumentException 当 k 不在 [0, s.length()] 中
     */
    public String smallestSubsequenceAfterDeleting(String s, int k) {
        if (k < 0 || k > s.length()) {
            throw new IllegalArgumentException("k must be between 0 and the string length");
        }
        char[] stack = new char[s.length()];
        int size = 0;
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            while (size > 0 && k > 0 && stack[size - 1] > current) {
                size--;
                k--;
            }
            stack[size++] = current;
        }
        return new String(stack, 0, size - k);
    }

    /**
     * 最远边界分层扩展（45）：nums[i] 为从 i 最多能向前跳的非负步数，不修改输入。
     * end 是当前跳数能覆盖的右边界，farthest 是扫描本层后下一跳能覆盖的最远位置。
     * 扫描到 end 时统一增加一次跳跃；边界不能继续增长则不可达。
     *
     * <p>下标与跳跃长度相加使用 long，避免大步长溢出。
     * 1024 / 1326 的区间输入需先转换为覆盖问题，可参见 MinCover；
     * 134 的环形起点排除和连续子集和覆盖使用不同的不变量。</p>
     *
     * @return 最少跳数；不可达返回 -1，空数组或单元素数组返回 0
     * @see MinCover
     */
    public int minJumps(int[] nums) {
        long end = 0;
        long farthest = 0;
        int jumps = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, (long) i + nums[i]);
            if (i == end) {
                if (farthest == end) {
                    return -1;
                }
                end = farthest;
                jumps++;
                if (end >= nums.length - 1) {
                    return jumps;
                }
            }
        }
        return jumps;
    }

    /**
     * 连续子集和覆盖（330 / 2952）：nums 只包含正整数，target 非负，原地排序 nums。
     * 每个已有元素或新增元素至多使用一次。始终可以构造 [0, missing) 中的所有整数，
     * missing 初始为 1，表示只能构造空集和 0。
     *
     * <p>若下一个数 x &lt;= missing，吸收后覆盖 [0, missing + x)；否则 missing 尚不可达，
     * 新增值至多为 missing。选 missing 能最大限度扩展覆盖为 [0, 2 * missing)。
     * missing 使用 long，越过 int 上限的 target 时也不会溢出。
     * 1798 无法新增硬币，遇到 x &gt; missing 时应停止，返回 missing（包含 0 的连续值数量）。</p>
     *
     * @return 使 [1, target] 全部可构造的最少新增元素数
     */
    public int minPatches(int[] nums, int target) {
        Arrays.sort(nums);
        long missing = 1;
        int index = 0;
        int patches = 0;
        while (missing <= target) {
            if (index < nums.length && nums[index] <= missing) {
                missing += nums[index++];
            } else {
                missing += missing;
                patches++;
            }
        }
        return patches;
    }
}
