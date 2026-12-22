package knowledge.algorithms.greedy;

import knowledge.algorithms.greedy.problems.*;
import knowledge.datastructure.array.Interval;
import knowledge.datastructure.graph.mst.impl.Kruskal;
import knowledge.datastructure.graph.mst.impl.Prim;
import knowledge.datastructure.graph.shortestpath.impl.Dijkstra;
import knowledge.datastructure.stack.MonotonicStack;
import leetcode.problems.*;

/**
 * @author wujingxinit@outlook.com
 * @date 2025/12/21 22:55
 * @description 贪心算法模型导航；策略、不变量、证明与适用边界见同目录 Greedy.md。
 * 每题只设一个主归属；排序、堆、单调栈、双向扫描、逆向遍历作为技巧标签。
 * 解题顺序：明确目标与约束 → 提出选择规则 → 用交换论证、领先性质或下界证明正确性。
 * 模板按具体模型使用，不能仅凭“都用了堆”或“都维护右边界”直接迁移。
 * 题单包含待补实现的题目；题号表示学习索引，不保证同名本地题解已经存在。
 * @see GreedyTemplates 具体模型模板与输入约定
 * <h2>I. 排序、匹配与交换</h2>
 * <h3>资源匹配：优先满足较小需求，或将优势资源留给能战胜的目标</h3>
 * @see LeetCode455 分发饼干
 * @see LeetCode870 优势洗牌
 * @see GreedyLoading 最优装载：单位收益、最轻物品优先
 * <h3>交换顺序与收益选择：比较相邻交换前后的目标值</h3>
 * @see LeetCode179 最大数：比较 a+b 与 b+a
 * @see LeetCode1005 K 次取反后最大化的数组和：先消除负贡献，再处理剩余次数的奇偶性
 * @see LeetCode1402 做菜顺序：排序后逆向累加，仅在新增前缀带来正收益时扩展
 * <h2>II. 区间与调度</h2>
 * <h3>不相交选择：最早结束优先</h3>
 * @see MaxActivity 活动选择；半开区间允许端点衔接
 * @see LeetCode435 无重叠区间：删除数 = n - 最多不重叠数
 * @see LeetCode646 最长数对链：要求前一右端点严格小于后一左端点
 * <h3>区间选点：按右端点处理，复用已有点，缺少时尽量靠右补点</h3>
 * @see LeetCode452 用最少数量的箭引爆气球：每个闭区间至少 1 点
 * @see LeetCode757 设置交集大小至少为 2：每个整数区间至少 2 个不同点
 * @see LeetCode2589 完成所有任务的最少时间：每区间至少 duration 个运行时刻，可被任务共享
 * <h3>资源分组：最少组数等于最大重叠深度</h3>
 * @see LeetCode253 会议室 II：按开始时间扫描，复用最早结束的会议室
 * @see LeetCode2406 将区间分为最少组数：闭区间端点相等仍重叠
 * <h3>到期优先：单位时隙、单位收益下，优先处理最早失效的候选</h3>
 * @see LeetCode1353 最多可以参加的会议数目
 * @see LeetCode1705 吃苹果的最大数目
 * <h3>相关扫描基础：合并与包含关系，不等同于最少覆盖或选点</h3>
 * @see Interval 区间专题索引；最少区间覆盖见 III
 * @see LeetCode56 合并区间
 * @see LeetCode2580 统计将重叠区间合并成组的方案数：连通分量计数
 * @see LeetCode1288 删除被覆盖区间：左端点升序、同左端点时右端点降序
 * <h2>III. 覆盖与可达范围</h2>
 * <h3>最远边界扩展：在当前可达范围内选能延伸最远的下一步</h3>
 * @see LeetCode55 跳跃游戏：可达性判定
 * @see LeetCode45 跳跃游戏 II：按可达边界分层求最少跳数
 * @see MinCover 最少区间覆盖：无法延伸时返回 -1
 * @see LeetCode1024 视频拼接
 * @see LeetCode1326 灌溉花园的最少水龙头数目
 * <h3>连续子集和覆盖：维护所有整数 [0, missing) 可构造</h3>
 * @see LeetCode330 按要求补齐数组：遇缺口补 missing，覆盖上界翻倍
 * @see LeetCode1798 构造连续值的最大数目：遇缺口停止
 * @see LeetCode2952 需要添加的硬币的最小数目：先排序，再补缺口
 * <h2>IV. 动态资源选择与最优合并</h2>
 * <h3>边际收益选择：每次选择当前收益最大的操作</h3>
 * @see LeetCode1962 移除石子使总数最小：优先处理最大堆
 * @see LeetCode2233 K 次增加后的最大乘积：优先增加最小数
 * <h3>门槛解锁：按资本条件加入候选，再从候选中选最大利润</h3>
 * @see LeetCode502 IPO：非负利润使后续可选集合不会缩小
 * <h3>最优合并：每次合并两个最小权重，合并结果重新参与选择</h3>
 * @see LeetCode1167 连接棒材的最低费用
 * @see Huffman 哈夫曼编码
 * <h2>V. 序列扫描与局部约束</h2>
 * <h3>局部可行性与资源保留</h3>
 * @see LeetCode860 柠檬水找零：优先用大面额，保留更灵活的小面额
 * @see LeetCode605 种花问题：满足邻接约束时尽早放置
 * @see LeetCode1899 合并若干三元组以形成目标三元组：过滤超标元素，再逐维取最大值
 * <h3>前缀、双向约束与逆向合并</h3>
 * @see LeetCode134 加油站：累计亏损后排除整段候选起点
 * @see LeetCode135 分发糖果：分别满足左右约束，逐位置取 max
 * @see LeetCode2789 合并后数组最大元素：从右向左累积可合并段，使用 long
 * @see LeetCode121 买卖股票的最佳时机：维护历史最低价
 * @see LeetCode122 买卖股票的最佳时机 II：累加相邻正收益
 * <h3>括号平衡：可行余额区间或前缀缺口</h3>
 * @see LeetCode678 有效的括号字符串：维护可行未匹配左括号数的上下界
 * @see LeetCode921 使括号有效的最少添加：补足缺口并清算剩余左括号
 * @see LeetCode1963 使字符串平衡的最小交换次数：任意位置交换下的前缀失衡修复
 * <h2>VI. 字典序与受约束构造</h2>
 * <h3>高位优先、排列与前缀约束</h3>
 * @see LeetCode31 下一个排列：尽量保留前缀，最小化增大的后缀
 * @see LeetCode670 最大交换
 * @see LeetCode2375 根据模式串构造最小数字：递减段翻转
 * @see LeetCode3216 交换后字典序最小的字符串
 * @see LeetCode955 删列造序 II：按列维护相邻行是否已确定顺序
 * @see LeetCode2182 构造限制重复的字符串：在连续次数约束内选最大字符
 * @see LeetCode2384 最大回文数字：大数字优先安排数对，再选中位，处理前导零
 * <h3>保序子序列：在仍能完成约束的前提下弹出较差后缀</h3>
 * @see MonotonicStack 技巧索引；删除预算耗尽或字符不可再补时，结果不必整体单调
 * @see LeetCode402 移掉 K 位数字：删除预算约束，另需处理前导零
 * @see LeetCode316 去除重复字母：唯一性与后续出现次数约束，等价于 1081
 * @see LeetCode321 拼接最大数：枚举长度分配、选子序列、比较后缀合并
 * @see LeetCode1673 找到最具竞争力的子序列：固定保留长度
 * <h3>频次约束下的排列与消除</h3>
 * @see Arrangement 间隔排列专题：冷却、相邻不同、连续次数限制
 * @see LeetCode767 重构字符串：避免高频字符在末尾无法安置
 * @see LeetCode2856 删除数对后的最小数组长度：异值配对与最大频次约束
 * <h2>VII. 反悔与延迟决策</h2>
 * <h3>撤销或替换已选元素</h3>
 * @see LeetCode630 课程表 III：按截止时间排序，超时撤销耗时最长的已选课程
 * @see LeetCode2813 子序列最大优雅度：替换重复类别，比较不同类别数下的目标值
 * @see LeetCode3049 标记所有下标的最早秒数 II：二分答案与反悔选择
 * <h3>保留历史候选，必要时补选</h3>
 * @see LeetCode871 最低加油次数：堆中存已路过但尚未选择的加油站
 * <h2>VIII. 图与树上的贪心</h2>
 * <h3>路径定稿：维护每个点的最优路径标签，按对应松弛规则更新</h3>
 * @see Dijkstra 非负边权最短路；其他路径目标需相应的单调性条件
 * @see LeetCode778 水位上升的泳池中游泳：最小化路径上的最大高度
 * @see LeetCode1631 最小体力消耗路径：最小化路径上的最大高度差
 * @see LeetCode1102 得分最高的路径：最大化路径上的最小值
 * @see LeetCode1514 概率最大的路径：最大化路径概率乘积
 * <h3>边界泛洪：从外边界推进有效水位</h3>
 * @see LeetCode407 接雨水 II：多源小顶堆，传播 max(水位, 邻格高度)
 * <h3>最小生成树：用割性质选安全边，不等同于最短路</h3>
 * @see Prim 从已选点集扩展最小跨割边
 * @see Kruskal 按边权排序，连接不同连通分量
 * <h3>树上覆盖：后序处理子树留下的覆盖需求</h3>
 * @see LeetCode968 监控二叉树
 * <h2>相关题与贪心边界</h2>
 * 以下仅作辨析，不属于上述贪心模型的直接实例。
 * @see LeetCode266 回文排列：频次奇偶判定
 * @see LeetCode564 寻找最近的回文数：相邻回文候选与数位边界
 * @see LeetCode1306 跳跃游戏 III：BFS / DFS
 * @see LeetCode1696 跳跃游戏 VI：单调队列优化 DP
 * @see Backpack 0/1 背包按价值密度贪心的失败示例；可切分背包才适用密度策略
 */
public interface Greedy {
}
