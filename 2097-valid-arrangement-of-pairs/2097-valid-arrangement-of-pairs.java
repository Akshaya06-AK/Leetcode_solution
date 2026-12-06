
import java.util.*;

class Solution {

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {

            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start, graph);

        // Reverse path
        Collections.reverse(path);

        // Convert path into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {

            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    void dfs(int node, Map<Integer, Deque<Integer>> graph) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pollFirst();

            dfs(next, graph);
        }

        path.add(node);
    }
}
