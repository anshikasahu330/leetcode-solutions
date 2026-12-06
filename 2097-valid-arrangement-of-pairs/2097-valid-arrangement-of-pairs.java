
class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : out.keySet()) {
            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        List<Integer> path = new ArrayList<>();
        dfs(start, graph, path);

        // Reverse path
        Collections.reverse(path);

        // Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node,
                     Map<Integer, List<Integer>> graph,
                     List<Integer> path) {

        List<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.remove(edges.size() - 1);
            dfs(next, graph, path);
        }

        path.add(node);
    }
}
