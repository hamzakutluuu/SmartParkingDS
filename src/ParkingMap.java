import edu.princeton.cs.algs4.Graph;
import java.util.ArrayDeque;
import java.util.Arrays;

public class ParkingMap {
    private final Graph graph;

    public ParkingMap(int vertexCount) {
        if (vertexCount <= 0) {
            throw new IllegalArgumentException("Haritada en az bir nokta olmalı.");
        }

        graph = new Graph(vertexCount);
    }

    public int getVertexCount() {
        return graph.V();
    }

    public void addRoad(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        graph.addEdge(from, to);
    }

    public int[] distancesFrom(int start) {
        checkVertex(start);

        int[] distance = new int[graph.V()];
        boolean[] visited = new boolean[graph.V()];
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        Arrays.fill(distance, -1);

        visited[start] = true;
        distance[start] = 0;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.remove();

            for (int neighbor : graph.adj(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    distance[neighbor] = distance[current] + 1;
                    queue.add(neighbor);
                }
            }
        }

        return distance;
    }

    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= graph.V()) {
            throw new IllegalArgumentException(
                    "Harita noktası 0 ile " + (graph.V() - 1) + " arasında olmalı."
            );
        }
    }
}
