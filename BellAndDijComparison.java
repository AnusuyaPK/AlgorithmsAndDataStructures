import java.util.*;

class Edge {
    int src, dest, weight;
    Edge(int s, int d, int w) {
        src = s; dest = d; weight = w;
    }
}

public class BellAndDijComparison {
    public static void dijkstra(int[][] graph, int src) {
        int V = graph.length;
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = -1, minDist = Integer.MAX_VALUE;

            for (int v = 0; v < V; v++) {
                if (!visited[v] && dist[v] < minDist) {
                    minDist = dist[v];
                    u = v;
                }
            }

            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && !visited[v] &&
                        dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }
    }

    public static void bellmanFord(List<Edge> edges, int V, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 1; i < V; i++) {
            for (Edge e : edges) {
                if (dist[e.src] != Integer.MAX_VALUE &&
                        dist[e.src] + e.weight < dist[e.dest]) {
                    dist[e.dest] = dist[e.src] + e.weight;
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 6;
        int[][] graph = {
                {0, 4, 0, 0, 0, 0},
                {4, 0, 8, 0, 0, 0},
                {0, 8, 0, 7, 0, 4},
                {0, 0, 7, 0, 9, 14},
                {0, 0, 0, 9, 0, 10},
                {0, 0, 4, 14, 10, 0}
        };

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (graph[i][j] != 0) {
                    edges.add(new Edge(i, j, graph[i][j]));
                }
            }
        }

        int src = 0;

        long startDijkstra = System.nanoTime();
        dijkstra(graph, src);
        long endDijkstra = System.nanoTime();
        long dijkstraTime = endDijkstra - startDijkstra;

        long startBellman = System.nanoTime();
        bellmanFord(edges, V, src);
        long endBellman = System.nanoTime();
        long bellmanTime = endBellman - startBellman;

        System.out.println("Runtime Comparison:");
        System.out.println("--------------------");
        System.out.println("Dijkstra Algorithm Time: " + dijkstraTime + " ns");
        System.out.println("Bellman–Ford Algorithm Time: " + bellmanTime + " ns");

        if (dijkstraTime < bellmanTime)
            System.out.println("\n Dijkstra is faster for this graph.");
        else
            System.out.println("\n Bellman–Ford performed faster (rare case).");
    }
}
