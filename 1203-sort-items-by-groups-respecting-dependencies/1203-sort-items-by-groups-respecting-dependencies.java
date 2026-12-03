
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign a separate group to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++)
            itemGraph.add(new ArrayList<>());

        for (int i = 0; i < m; i++)
            groupGraph.add(new ArrayList<>());

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemDegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        // Topological sorting
        List<Integer> itemOrder =
            topoSort(itemGraph, itemDegree);

        List<Integer> groupOrder =
            topoSort(groupGraph, groupDegree);

        if (itemOrder.size() != n ||
            groupOrder.size() != m) {
            return new int[0];
        }

        // Group items according to their order
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupedItems.add(new ArrayList<>());

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // Build final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return result;
    }
}
