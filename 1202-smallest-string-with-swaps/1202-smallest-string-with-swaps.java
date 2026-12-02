
import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        boolean[] visited = new boolean[n];

        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                List<Integer> indices = new ArrayList<>();
                List<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indices, chars, result);

                Collections.sort(indices);
                Collections.sort(chars);

                for (int j = 0; j < indices.size(); j++) {
                    result[indices.get(j)] = chars.get(j);
                }
            }
        }

        return new String(result);
    }

    void dfs(int node, List<List<Integer>> graph,
             boolean[] visited, List<Integer> indices,
             List<Character> chars, char[] s) {

        visited[node] = true;

        indices.add(node);
        chars.add(s[node]);

        for (int next : graph.get(node)) {
            if (!visited[next]) {
                dfs(next, graph, visited, indices, chars, s);
            }
        }
    }
}
