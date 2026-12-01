
class Solution {
    public boolean dfs(int node, int col, int[][] graph, int[] color) {
        color[node] = col;

        for (int neighbor : graph[node]) {
            if (color[neighbor] == -1) {
                boolean ans = dfs(neighbor, 1-col, graph, color);
                if (ans == false) return false;
            }
            else if (color[neighbor] == color[node]) {
                return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int v = graph.length;

        int[] colors = new int[v];
        Arrays.fill(colors, -1);

        for (int i = 0; i < v; i++) {
            if (colors[i] == -1) {
                boolean ans = dfs(i, 0, graph, colors);
                if (ans == false) return false;
            }
        }

        return true;
    }
}
