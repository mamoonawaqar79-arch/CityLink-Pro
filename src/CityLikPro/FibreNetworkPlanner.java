
package CityLikPro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class FibreNetworkPlanner {

    private Graph graph;

    public FibreNetworkPlanner(Graph graph) {
        this.graph = graph;
    }

    // KRUSKAL ALGORITHM
    public void kruskal() {

        ArrayList<Graph.Edge> edges = new ArrayList<>();

        // Collect all unique roads
        for (int i = 0; i < graph.getVertices(); i++) {

            for (Graph.Edge edge : graph.adjacencyList[i]) {

                if (i < edge.destination) {
                    edges.add(edge);
                }
            }
        }

        // Sort roads by weight
        Collections.sort(edges,
                Comparator.comparingDouble(
                        (Graph.Edge e) -> e.weight));

        DisjointSet ds = new DisjointSet(graph.getVertices());

        double totalCost = 0;
        int selectedEdges = 0;

        System.out.println("\n===== KRUSKAL MST =====");

        for (Graph.Edge edge : edges) {

            if (ds.union(edge.source, edge.destination)) {

                System.out.println(
                        graph.locations.get(edge.source).name
                        + " - "
                        + graph.locations.get(edge.destination).name
                        + " : "
                        + edge.weight);

                totalCost += edge.weight;
                selectedEdges++;

            } else {

                System.out.println(
                        "Rejected: "
                        + graph.locations.get(edge.source).name
                        + " - "
                        + graph.locations.get(edge.destination).name
                        + " (Cycle)");
            }

            if (selectedEdges == graph.getVertices() - 1) {
                break;
            }
        }

        if (selectedEdges != graph.getVertices() - 1) {
            System.out.println("Graph is disconnected. Complete MST not possible.");
        }

        System.out.println("Total Kruskal Cost: " + totalCost);
    }

    // PRIM ALGORITHM
    public void prim(int startVertex) {

        if (startVertex < 0 || startVertex >= graph.getVertices()) {
            System.out.println("Invalid starting location!");
            return;
        }
        Minheap heap = new Minheap();

        boolean[] visited = new boolean[graph.getVertices()];

        double totalCost = 0;
        int selectedEdges = 0;

        heap.insert(0, startVertex);

        System.out.println("\n===== PRIM MST =====");

        while (!heap.isEmpty()) {
            Minheap.HeapNode current = heap.extractMin();

            if (current == null) {
                break;
            }

            int vertex = current.vertex;

            if (visited[vertex]) {
                continue;
            }

            visited[vertex] = true;
            totalCost += current.weight;

            if (current.weight > 0) {

                System.out.println(
                        "Added: "
                        + graph.locations.get(vertex).name
                        + " Cost: "
                        + current.weight);

                selectedEdges++;
            }

            for (Graph.Edge edge : graph.adjacencyList[vertex]) {

                if (!visited[edge.destination]) {

                    heap.insert(edge.weight, edge.destination);
                }
            }
        }

        if (selectedEdges != graph.getVertices() - 1) {
            System.out.println("Graph is disconnected. Complete MST not possible.");
        }

        System.out.println("Total Prim Cost: " + totalCost);
    }
}


