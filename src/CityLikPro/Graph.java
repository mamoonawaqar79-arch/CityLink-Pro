
package CityLikPro;
import java.util.ArrayList;
public class Graph {
    int vertices;
    ArrayList<Location> locations;
    ArrayList<Edge>[] adjacencyList;
    double[][] adjacencyMatrix;
    // Edge Class
    public class Edge {
        int source;
        int destination;
        double weight;
        Edge(int source, int destination, double weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }
    @SuppressWarnings("unchecked")
    public Graph(int vertices) {
        this.vertices = vertices;
        locations = new ArrayList<>();
        adjacencyList = new ArrayList[vertices];
        adjacencyMatrix = new double[vertices][vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new ArrayList<>();
            for (int j = 0; j < vertices; j++) {
                if (i == j) {
                    adjacencyMatrix[i][j] = 0;
                } else {
                    adjacencyMatrix[i][j] =
                            Double.POSITIVE_INFINITY;
                }
            }
        }
    }
    public void addLocation(Location location) {

        locations.add(location);
    }

    // Add Road
    public void addRoad(int source, int destination,
                        double weight) {

        adjacencyList[source].add(
                new Edge(source, destination, weight));

        adjacencyList[destination].add(
                new Edge(destination, source, weight));

        adjacencyMatrix[source][destination] = weight;
        adjacencyMatrix[destination][source] = weight;
    }

    // Remove Road
    public void removeRoad(int source, int destination) {

        adjacencyList[source].removeIf(
                e -> e.destination == destination);

        adjacencyList[destination].removeIf(
                e -> e.destination == source);

        adjacencyMatrix[source][destination] =
                Double.POSITIVE_INFINITY;

        adjacencyMatrix[destination][source] =
                Double.POSITIVE_INFINITY;
    }

    // Display Adjacency List
    public void displayAdjacencyList() {

        System.out.println("\n--- ADJACENCY LIST ---");

        for (int i = 0; i < vertices; i++) {

            System.out.print(locations.get(i).name + " -> ");

            for (Edge edge : adjacencyList[i]) {

                System.out.print(
                        locations.get(edge.destination).name
                        + "(" + edge.weight + " km) -> ");
            }

            System.out.println("NULL");
        }
    }

    // Display Adjacency Matrix
    public void displayAdjacencyMatrix() {

        System.out.println("\n--- ADJACENCY MATRIX ---");

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (adjacencyMatrix[i][j] ==
                        Double.POSITIVE_INFINITY) {

                    System.out.printf("%8s", "INF");

                } else {

                    System.out.printf("%8.1f",
                            adjacencyMatrix[i][j]);
                }
            }

            System.out.println();
        }
    }

    // Count Roads
    public int countRoads() {

        int count = 0;

        for (int i = 0; i < vertices; i++) {
            count += adjacencyList[i].size();
        }

        return count / 2;
    }

    // Find Busiest Junction
    public void busiestJunction() {

        int max = -1;
        int busiest = -1;

        for (int i = 0; i < vertices; i++) {

            int roads = adjacencyList[i].size();

            if (roads > max) {
                max = roads;
                busiest = i;
            }
        }

        if (busiest != -1) {

            System.out.println(
                    "Busiest Junction: "
                    + locations.get(busiest).name);

            System.out.println(
                    "Connected Roads: " + max);
        }
    }

    // Get Vertices
    public int getVertices() {
        return vertices;
    }
}
