package leetcode.problems;

import java.util.*;

/**
 * @author wujingxinit@outlook.com
 * @date 2023/8/31 18:05
 */
public class LeetCode2192 {

    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            res.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph[edge[1]].add(edge[0]);
        }
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            visited[i] = true;
            while (!queue.isEmpty()) {
                int cur = queue.poll();
                for (int parent : graph[cur]) {
                    if (!visited[parent]) {
                        visited[parent] = true;
                        res.get(i).add(parent);
                        queue.offer(parent);
                    }
                }
            }
            Collections.sort(res.get(i));
        }
        return res;
    }
}


