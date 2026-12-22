package leetcode.problems;

import java.util.*;

public class LeetCode3387 {

    public double maxAmount(String initialCurrency, List<List<String>> pairs1, double[] rates1, List<List<String>> pairs2, double[] rates2) {

        Map<String, Map<String, Double>> graph1 = buildGraph(pairs1, rates1);
        Map<String, Map<String, Double>> graph2 = buildGraph(pairs2, rates2);

        Map<String, Double> day1 = new HashMap<>();
        Map<String, Double> day2 = new HashMap<>();


        dfs(initialCurrency, 1.0, graph1, day1, new HashSet<>());
        dfs(initialCurrency, 1.0, graph2, day2, new HashSet<>());

        System.out.println(day1);
        System.out.println(day2);
        double ans = 1.0;

        for (String currency : day1.keySet()) {
            if (day2.containsKey(currency)) {
                ans = Math.max(ans, day1.get(currency) / day2.get(currency));
            }
        }

        return ans;
    }

    private Map<String, Map<String, Double>> buildGraph(List<List<String>> pairs, double[] rates) {

        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < pairs.size(); i++) {
            String from = pairs.get(i).get(0);
            String to = pairs.get(i).get(1);
            double rate = rates[i];

            graph.computeIfAbsent(from, k -> new HashMap<>()).put(to, rate);

            graph.computeIfAbsent(to, k -> new HashMap<>()).put(from, 1.0 / rate);
        }

        return graph;
    }

    private void dfs(String cur, double amount, Map<String, Map<String, Double>> graph, Map<String, Double> result, Set<String> visited) {

        result.put(cur, amount);
        visited.add(cur);

        for (Map.Entry<String, Double> entry : graph.getOrDefault(cur, Collections.emptyMap()).entrySet()) {

            String next = entry.getKey();

            if (visited.contains(next)) {
                continue;
            }

            dfs(next, amount * entry.getValue(), graph, result, visited);
        }

        visited.remove(cur);
    }
}

