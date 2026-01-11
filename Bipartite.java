import java.util.*;

public class Bipartite {
    public static void main(String[] args) {
        int verticesCount = 5;

        // adjacency matrix (connected graph)
        int[][] graph = {
            {0,1,1,0,0},
            {1,0,1,1,0},
            {1,1,0,0,1},
            {0,1,0,0,0},
            {0,0,1,0,0}
        };

        int[] color = new int[verticesCount]; // 0 = uncolored, 1 = color A, -1 = color B
        boolean isBipartite = true;

        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        color[0] = 1;

        while (!queue.isEmpty() && isBipartite) {
            int vertex = queue.poll();

            for (int i = 0; i < verticesCount; i++) {
                if (graph[vertex][i] == 1) {
                    if (color[i] == 0) {
                        color[i] = -color[vertex];
                        queue.add(i);
                    } else if (color[i] == color[vertex]) {
                        isBipartite = false;
                        break;
                    }
                }
            }
        }

        System.out.println(isBipartite ? "Graph is Bipartite" : "Graph is NOT Bipartite");
    }
}
