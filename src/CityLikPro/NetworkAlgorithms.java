
package CityLikPro;

import java.util.LinkedList;
import java.util.Queue;

public class NetworkAlgorithms {

    private Graph graph;

    public NetworkAlgorithms(Graph graph) {
        this.graph = graph;
    }

    // BREADTH FIRST SEARCH
    public void BFS(int start) {

        boolean[] visited = new boolean[graph.getVertices()];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\n--- BFS TRAVERSAL ---");

        while (!queue.isEmpty()) {

            int vertex = queue.poll();

            System.out.print(
                    graph.locations.get(vertex).name + " ");

            for (Graph.Edge edge : graph.adjacencyList[vertex]) {

                int next = edge.destination;

                if (!visited[next]) {

                    visited[next] = true;
                    queue.add(next);
                }
            }
        }

        System.out.println();
    }

    // DEPTH FIRST SEARCH
    public void DFS(int start) {

        boolean[] visited = new boolean[graph.getVertices()];

        System.out.println("\n--- DFS TRAVERSAL ---");

        dfsRecursive(start, visited);

        System.out.println();
    }

    private void dfsRecursive(int vertex, boolean[] visited) {

        visited[vertex] = true;

        System.out.print(
                graph.locations.get(vertex).name + " ");

        for (Graph.Edge edge : graph.adjacencyList[vertex]) {

            int next = edge.destination;

            if (!visited[next]) {
                dfsRecursive(next, visited);
            }
        }
    }

    // CHECK CONNECTIVITY
    public void checkConnectivity() {

        boolean[] visited = new boolean[graph.getVertices()];

        dfsRecursive(0, visited);

        boolean connected = true;

        for (boolean value : visited) {

            if (!value) {
                connected = false;
                break;
            }
        }

        System.out.println();

        if (connected) {
            System.out.println("Graph is Connected.");
        } else {
            System.out.println("Graph is Disconnected.");
        }
    }

    // SHORTEST PATH BY NUMBER OF ROADS
    public void fewestRoads(int start, int destination) {

        int n = graph.getVertices();

        boolean[] visited = new boolean[n];

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = -1;
        }

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            if (current == destination) {
                break;
            }

            for (Graph.Edge edge : graph.adjacencyList[current]) {

                int next = edge.destination;

                if (!visited[next]) {

                    visited[next] = true;
                    parent[next] = current;
                    queue.add(next);
                }
            }
        }

        if (!visited[destination]) {

            System.out.println("No path found.");
            return;
        }

        System.out.println("\n--- FEWEST ROADS PATH ---");

        printPath(parent, destination);

        System.out.println();
    }

    private void printPath(int[] parent, int vertex) {

        if (vertex == -1) {
            return;
        }

        printPath(parent, parent[vertex]);

        System.out.print(
                graph.locations.get(vertex).name + " ");
    }
}
