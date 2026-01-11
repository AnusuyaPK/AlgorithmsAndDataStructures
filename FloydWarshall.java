public class FloydWarshall {
    static final int INF = 99999;

    public static void main(String[] args) {
        int n = 4; // number of vertices

        // adjacency matrix (use INF for no edge)
        int[][] graph = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0,   1},
            {INF, INF, INF, 0}
        };

        // compute shortest paths
        floydWarshall(graph, n);
    }

    static void floydWarshall(int[][] dist, int n) {
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        // print result
        System.out.println("All-Pairs Shortest Path Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF\t");
                else
                    System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
