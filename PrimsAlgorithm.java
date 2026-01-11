import java.util.Arrays;

class PrimsAlgorithm {
    public static void main(String[] args) {
        int verticesCount = 5;

        int[][] graph = {
            {0, 2, 0, 6, 0},
            {2, 0, 3, 8, 5},
            {0, 3, 0, 0, 7},
            {6, 8, 0, 0, 9},
            {0, 5, 7, 9, 0}
        };

        int[] parent = new int[verticesCount];
        boolean[] isVisited = new boolean[verticesCount];
        int[] cost = new int[verticesCount];

        Arrays.fill(cost, Integer.MAX_VALUE);

        // start from vertex 0
        parent[0] = -1;
        cost[0] = 0;

        for (int count = 0; count < verticesCount; count++) {

            // pick minimum cost unvisited vertex
            int minVertex = -1;
            for (int i = 0; i < verticesCount; i++) {
                if (!isVisited[i] && (minVertex == -1 || cost[i] < cost[minVertex])) {
                    minVertex = i;
                }
            }

            isVisited[minVertex] = true;

            // update neighbors
            for (int v = 0; v < verticesCount; v++) {
                if (graph[minVertex][v] != 0 &&
                    !isVisited[v] &&
                    graph[minVertex][v] < cost[v]) {

                    cost[v] = graph[minVertex][v];
                    parent[v] = minVertex;
                }
            }
        }

        System.out.println("Edge  Cost");
        for (int i = 1; i < verticesCount; i++) {
            System.out.println(parent[i] + " - " + i + "\t" + cost[i]);
        }
    }
}
