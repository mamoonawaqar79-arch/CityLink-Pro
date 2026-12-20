
package CityLikPro;
public class FireStationPlanner {
    private Graph graph;
    private double[][] distance;
    public FireStationPlanner(Graph graph) {
        this.graph = graph;
    }
    public void calculateAllPairsShortestPaths() {
        int n = graph.vertices;
        distance = new double[n][n];
        // Copy adjacency matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                distance[i][j] = graph.adjacencyMatrix[i][j];
            }
        }

        // Floyd-Warshall Algorithm
        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != Double.POSITIVE_INFINITY &&
                        distance[k][j] != Double.POSITIVE_INFINITY) {

                        double newDistance =
                                distance[i][k] + distance[k][j];

                        if (newDistance < distance[i][j]) {
                            distance[i][j] = newDistance;
                        }
                    }
                }
            }
        }

        System.out.println("All-Pairs Shortest Distances Calculated!");
    }

    public void displayDistances() {

        if (distance == null) {
            calculateAllPairsShortestPaths();
        }

        System.out.println("\n--- Shortest Distance Matrix ---");

        for (int i = 0; i < graph.vertices; i++) {

            for (int j = 0; j < graph.vertices; j++) {

                if (distance[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.print("INF\t");
                } else {
                    System.out.print(distance[i][j] + "\t");
                }
            }

            System.out.println();
        }
    }

    public void findBestFireStation() {

        if (distance == null) {
            calculateAllPairsShortestPaths();
        }

        int bestLocation = -1;
        double smallestMaximumDistance = Double.POSITIVE_INFINITY;

        for (int i = 0; i < graph.vertices; i++) {

            double maximumDistance = 0;

            for (int j = 0; j < graph.vertices; j++) {

                if (distance[i][j] == Double.POSITIVE_INFINITY) {
                    maximumDistance = Double.POSITIVE_INFINITY;
                    break;
                }

                if (distance[i][j] > maximumDistance) {
                    maximumDistance = distance[i][j];
                }
            }

            if (maximumDistance < smallestMaximumDistance) {
                smallestMaximumDistance = maximumDistance;
                bestLocation = i;
            }
        }

        System.out.println("\n--- Fire Station Recommendation ---");

        if (bestLocation == -1 ||
            smallestMaximumDistance == Double.POSITIVE_INFINITY) {

            System.out.println("No suitable location found!");
        } else {

            System.out.println("Best Fire Station Location: "
                    + graph.locations.get(bestLocation).name);

            System.out.println("Maximum Distance: "
                    + smallestMaximumDistance);
        }
    }

    public void showDistance(int source, int destination) {

        if (distance == null) {
            calculateAllPairsShortestPaths();
        }

        if (source < 0 || source >= graph.vertices ||
            destination < 0 || destination >= graph.vertices) {

            System.out.println("Invalid location index!");
            return;
        }

        System.out.println("\nDistance: "
                + graph.locations.get(source).name + " to "
                + graph.locations.get(destination).name);

        if (distance[source][destination] ==
                Double.POSITIVE_INFINITY) {

            System.out.println("No route available!");
        } else {

            System.out.println(distance[source][destination]);
        }
    }
}
