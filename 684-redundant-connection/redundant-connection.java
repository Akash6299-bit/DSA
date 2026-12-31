import java.util.*;

class Solution {

    // DFS to check whether a path already exists
    // between the current vertex and the target vertex
    public boolean find(boolean[] visited,
                        ArrayList<ArrayList<Integer>> adj,
                        int[][] edges, int[] res,
                        int cur, int target) {

        // If we reach the target, a path already exists
        if(cur == target) return true;

        // Mark the current vertex as visited
        visited[cur] = true;

        // Explore all neighbors of the current vertex
        for(int i = 0; i < adj.get(cur).size(); i++) {

            int neb = adj.get(cur).get(i);

            // Visit only those neighbors that are not visited
            if(!visited[neb]) {

                // Move to the neighbor while keeping the target unchanged
                if(find(visited, adj, edges, res, neb, target)) {
                    return true;
                }
            }
        }

        // No path exists between cur and target
        return false;
    }

    public int[] findRedundantConnection(int[][] edges) {

        int V = 0;

        // Find the maximum vertex number
        for(int[] edge : edges) {
            V = Math.max(V, Math.max(edge[0], edge[1]));
        }

        V++; // Extra space because vertices start from 1

        // Create an adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Process edges one by one
        for(int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            // Fresh visited array for every DFS traversal
            boolean[] visited = new boolean[V];

            // Check whether u and v are already connected
            if(find(visited, adj, edges, new int[0], u, v)) {

                // If a path already exists, adding this edge creates a cycle
                return edge;
            }

            // No path exists, so safely add this edge to the graph
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[0];
    }
}