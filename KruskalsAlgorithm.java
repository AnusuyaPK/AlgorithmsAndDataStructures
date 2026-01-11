import java.util.ArrayList;
import java.util.Collections;

public class KruskalsAlgorithm {
    public static void main(String[] args) {
        int verticesCount= 4;

        ArrayList<Edge> edgeList = new ArrayList<>();
        edgeList.add(new Edge(0,1,2));
        edgeList.add(new Edge(0,2,5));
        edgeList.add(new Edge(1,2,1));
        edgeList.add(new Edge(1,3,4));
        edgeList.add(new Edge(2,3,3));

        Collections.sort(edgeList);
        
        int[] parent = new int[verticesCount];
        for(int i=0; i<verticesCount; i++) {
            parent[i] = i;
        }

        for(Edge edge : edgeList) {
            int vertex1 = edge.source;
            int vertex2 = edge.destination;
            int root1 = find(parent, vertex1);
            int root2 = find(parent, vertex2);
            if(root1 != root2) { // cycle not formed
                union(parent, root1, root2);
                System.out.println(vertex1 + " " + vertex2 + "\t" + edge.weight);
            }
        }
    }

    // find its root
    public static int find(int[] parent, int vertex) {
        if(parent[vertex] != vertex) {
            return find(parent, parent[vertex]);
        }
        return vertex;
    }

    // merge two trees 
    public static void union(int[] parent, int root1, int root2) {
        parent[root1] = root2;
    }

}

class Edge implements Comparable<Edge>{
    int source;
    int destination;
    int weight;

    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge newEdge) {
        return this.weight - newEdge.weight;
    }
    
}
