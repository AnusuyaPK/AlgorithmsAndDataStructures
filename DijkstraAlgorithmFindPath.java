import java.util.*;

public class DijkstraAlgorithmFindPath{
    public static void dijkstra(int[][] graph, int src) {
        int n = graph.length;
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];  // NEW

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1); // NEW
        dist[src] = 0;

        for (int count = 0; count < n - 1; count++) {
            int u = -1, minDist = Integer.MAX_VALUE;

            for (int v = 0; v < n; v++) {
                if (!visited[v] && dist[v] < minDist) {
                    minDist = dist[v];
                    u = v;
                }
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (graph[u][v] != 0 && !visited[v] &&
                        dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;  // NEW
                } 
            }
        }

        printSolution(dist, parent, src);
    }

    public static void printSolution(int[] dist, int[] parent, int src) {
        System.out.println("Vertex\tDistance\tPath");
        for (int i = 0; i < dist.length; i++) {
            if (i != src) {
                System.out.print(src + " -> " + i + "\t" + dist[i] + "\t\t");
                printPath(parent, i);
                System.out.println();
            }
        }
    }

    // NEW
    public static void printPath(int[] parent, int j) {
        if (parent[j] == -1) // reaches src
            return;
        printPath(parent, parent[j]);
        System.out.print(j + " ");
    }

    public static void main(String[] args) {
        int[][] graph = {
                {0, 4, 0, 0, 0, 0, 0, 8, 0},
                {4, 0, 8, 0, 0, 0, 0, 11, 0},
                {0, 8, 0, 7, 0, 4, 0, 0, 2},
                {0, 0, 7, 0, 9, 14, 0, 0, 0},
                {0, 0, 0, 9, 0, 10, 0, 0, 0},
                {0, 0, 4, 14, 10, 0, 2, 0, 0},
                {0, 0, 0, 0, 0, 2, 0, 1, 6},
                {8, 11, 0, 0, 0, 0, 1, 0, 7},
                {0, 0, 2, 0, 0, 0, 6, 7, 0}
        };
        dijkstra(graph, 0);
    }
}
