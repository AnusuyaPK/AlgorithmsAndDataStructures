import java.util.*;

public class DijkstraAlgorithm {

    public static void dijkstra(int[][] graph, int startNode) {
        int n = graph.length;       
        // V.imp -> two arrays 1) distance 2) visited 
        int[] distance = new int[n];          
        boolean[] visited = new boolean[n];  

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[startNode] = 0;

       
        for (int i = 0; i < n - 1; i++) {

            // Visit     [the min dist node (from that's not yet circled)]
            int minNode = -1;
            int minDistance = Integer.MAX_VALUE;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && distance[j] < minDistance) {
                    minDistance = distance[j];
                    minNode = j;
                }
            }
            visited[minNode] = true;

            // Relaxation 
            for (int j = 0; j < n; j++) {
                // check the neighbour vertices that are not yet circled - relax them
                if (graph[minNode][j] != 0 && !visited[j]) {
                    int newDist = distance[minNode] + graph[minNode][j];
                    if (newDist < distance[j]) {
                        distance[j] = newDist;
                    }
                }
            }
        }

        System.out.println("Shortest distances from node " + startNode + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("To node " + i + " = " + distance[i]);
        }
    }

    public static void main(String[] args) {
        int[][] graph =  {
            {0,2,4,0,0,0},
            {0,0,1,7,0,0},
            {0,0,0,0,3,0},
            {0,0,0,0,0,1},
            {0,0,0,2,0,5},
            {0,0,0,0,0,0}
        };

        dijkstra(graph, 0);  
    }
}
