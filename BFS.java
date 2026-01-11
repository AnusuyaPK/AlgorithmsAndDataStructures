import java.util.*;

public class BFS {
    public static void main(String[] args) {
        int verticesCount = 5;

        // adjacency matrix
        int[][] graph = {
            {0,1,1,0,0},
            {1,0,1,1,0},
            {1,1,0,0,1},
            {0,1,0,0,0},
            {0,0,1,0,0}
        };

        boolean[] isVisited = new boolean[verticesCount];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(0);
        isVisited[0] = true;

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            for (int i = 0; i < verticesCount; i++) {
                if (graph[vertex][i] == 1 && !isVisited[i]) {
                    isVisited[i] = true;
                    queue.add(i);
                }
            }
        }
    }
}

