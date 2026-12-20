
package CityLikPro;
import java.util.Arrays;
public class EmergencyDispatch {
    private Graph graph;
    public EmergencyDispatch(Graph graph) {
        this.graph = graph;
    }
    public void findNearestHospital(int emergencyIndex) {
        int n = graph.vertices;
        if (emergencyIndex < 0 || emergencyIndex >= n) {
            System.out.println("Invalid emergency location!");
            return;
        }
        double shortestDistance = Double.POSITIVE_INFINITY;
        int nearestHospital = -1;
        int[] bestPrevious = null;
        for (int i = 0; i < n; i++) {
            if (graph.locations.get(i).isHospital()) {
                double[] distance = new double[n];
                int[] previous = new int[n];
                boolean[] visited = new boolean[n];
                Arrays.fill(distance, Double.POSITIVE_INFINITY);
                Arrays.fill(previous, -1);
                distance[i] = 0;
                for (int count = 0; count < n; count++) {
                    int current = -1;
                    double min = Double.POSITIVE_INFINITY;
                    for (int j = 0; j < n; j++) {
                        if (!visited[j] && distance[j] < min) {
                            min = distance[j];
                            current = j;
                        }
                    }

                    if (current == -1) {
                        break;
                    }

                    visited[current] = true;

                    for (Graph.Edge edge : graph.adjacencyList[current]) {

                        int next = edge.destination;
                        double newDistance = distance[current] + edge.weight;

                        if (newDistance < distance[next]) {
                            distance[next] = newDistance;
                            previous[next] = current;
                        }
                    }
                }

                if (distance[emergencyIndex] < shortestDistance) {
                    shortestDistance = distance[emergencyIndex];
                    nearestHospital = i;
                    bestPrevious = previous;
                }
            }
        }

        if (nearestHospital == -1 ||
            shortestDistance == Double.POSITIVE_INFINITY) {

            System.out.println("No hospital or route available!");
            return;
        }

        System.out.println("\n--- Emergency Dispatch ---");

        System.out.println("Nearest Hospital: " +
                graph.locations.get(nearestHospital).name);

        System.out.println("Emergency Location: " +
                graph.locations.get(emergencyIndex).name);

        System.out.print("Shortest Route: ");

        printRoute(bestPrevious, emergencyIndex);

        System.out.println("\nTotal Distance: " + shortestDistance);
    }

    private void printRoute(int[] previous, int current) {

        if (previous[current] != -1) {
            printRoute(previous, previous[current]);
        }

        System.out.print(graph.locations.get(current).name + " ");
    }
}
