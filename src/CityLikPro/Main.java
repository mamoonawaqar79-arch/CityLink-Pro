
package CityLikPro;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Graph graph;

        // Load city data
        try {

            graph = CityDataLoader.loadGraph("data/city.txt");

        } catch (IOException e) {

            System.out.println("Error loading city.txt: " + e.getMessage());
            input.close();
            return;
        }

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("          CITYLINK PRO");
            System.out.println("   Smart City Network Planner");
            System.out.println("================================");

            System.out.println("Total Locations: " + graph.vertices);
            System.out.println("Total Roads: " + graph.countRoads());

            System.out.println("\n1. Location Directory");
            System.out.println("2. City Map");
            System.out.println("3. Network Check");
            System.out.println("4. Fibre Network Planner");
            System.out.println("5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                // LOCATION DIRECTORY
                case 1: {

                    HashTable directory = new HashTable(20);

                    for (Location location : graph.locations) {
                        directory.insert(location);
                    }

                    System.out.println("\n--- LOCATION DIRECTORY ---");
                    System.out.println("1. Display All Locations");
                    System.out.println("2. Search Location");
                    System.out.println("3. Delete Location");

                    System.out.print("Enter choice: ");
                    int directoryChoice = input.nextInt();
                    input.nextLine();

                    if (directoryChoice == 1) {

                        directory.display();

                    } else if (directoryChoice == 2) {

                        System.out.print("Enter location name: ");
                        String name = input.nextLine();

                        Location found = directory.search(name);

                        if (found != null) {
                            found.display();
                        } else {
                            System.out.println("Location not found!");
                        }

                    } else if (directoryChoice == 3) {

                        System.out.print("Enter location name: ");
                        String name = input.nextLine();

                        if (directory.delete(name)) {
                            System.out.println("Location deleted successfully!");
                        } else {
                            System.out.println("Location not found!");
                        }

                    } else {
                        System.out.println("Invalid choice!");
                    }

                    break;
                }

                // CITY MAP
                case 2: {

                    System.out.println("\n--- CITY MAP ---");
                    graph.displayAdjacencyList();
                    graph.displayAdjacencyMatrix();

                    break;
                }

                // NETWORK CHECK
                case 3: {

                    NetworkAlgorithms network =
                            new NetworkAlgorithms(graph);

                    System.out.println("\n--- NETWORK CHECK ---");
                    System.out.println("1. BFS Traversal");
                    System.out.println("2. DFS Traversal");
                    System.out.println("3. Check Connectivity");
                    System.out.println("4. Fewest Roads");

                    System.out.print("Enter choice: ");
                    int networkChoice = input.nextInt();

                    if (networkChoice == 1) {

                        System.out.print("Enter starting index: ");
                        int start = input.nextInt();

                        network.BFS(start);

                    } else if (networkChoice == 2) {

                        System.out.print("Enter starting index: ");
                        int start = input.nextInt();

                        network.DFS(start);

                    } else if (networkChoice == 3) {

                        network.checkConnectivity();

                    } else if (networkChoice == 4) {

                        System.out.print("Enter source index: ");
                        int source = input.nextInt();

                        System.out.print("Enter destination index: ");
                        int destination = input.nextInt();

                        network.fewestRoads(source, destination);

                    } else {

                        System.out.println("Invalid choice!");
                    }

                    break;
                }

                // FIBRE NETWORK PLANNER
                case 4: {

                    FibreNetworkPlanner fibre =
                            new FibreNetworkPlanner(graph);

                    System.out.println("\n--- FIBRE NETWORK PLANNER ---");
                    System.out.println("1. Kruskal Algorithm");
                    System.out.println("2. Prim Algorithm");

                    System.out.print("Enter choice: ");
                    int fibreChoice = input.nextInt();

                    if (fibreChoice == 1) {

                        fibre.kruskal();

                    } else if (fibreChoice == 2) {

                        System.out.println("\nAvailable Locations:");

                        for (Location location : graph.locations) {
                            System.out.println(
                                    location.index + " - " + location.name);
                        }

                        System.out.print("Enter starting index: ");
                        int start = input.nextInt();

                        fibre.prim(start);

                    } else {

                        System.out.println("Invalid choice!");
                    }

                    break;
                }

                // EMERGENCY DISPATCH
                case 5: {

                    EmergencyDispatch emergency =
                            new EmergencyDispatch(graph);

                    System.out.println("\n--- EMERGENCY DISPATCH ---");

                    for (Location location : graph.locations) {

                        System.out.println(
                                location.index + " - " + location.name
                                + " (" + (location.isHospital()
                                ? "Hospital" : "Normal") + ")");
                    }

                    System.out.print(
                            "\nEnter emergency location index: ");

                    int emergencyIndex = input.nextInt();

                    emergency.findNearestHospital(emergencyIndex);

                    break;
                }

                // FIRE STATION PLANNER
                case 6: {

                    FireStationPlanner fire =
                            new FireStationPlanner(graph);

                    System.out.println("\n--- FIRE STATION PLANNER ---");
                    System.out.println("1. Calculate All-Pairs Distances");
                    System.out.println("2. Display Distance Matrix");
                    System.out.println("3. Recommend Best Fire Station");
                    System.out.println("4. Find Distance Between Locations");

                    System.out.print("Enter choice: ");
                    int fireChoice = input.nextInt();

                    if (fireChoice == 1) {

                        fire.calculateAllPairsShortestPaths();

                    } else if (fireChoice == 2) {

                        fire.calculateAllPairsShortestPaths();
                        fire.displayDistances();

                    } else if (fireChoice == 3) {

                        fire.calculateAllPairsShortestPaths();
                        fire.findBestFireStation();

                    } else if (fireChoice == 4) {

                        System.out.print("Enter source index: ");
                        int source = input.nextInt();

                        System.out.print("Enter destination index: ");
                        int destination = input.nextInt();

                        fire.calculateAllPairsShortestPaths();
                        fire.showDistance(source, destination);

                    } else {

                        System.out.println("Invalid choice!");
                    }

                    break;
                }

                case 0:

                    System.out.println(
                            "Thank you for using CityLink Pro!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }
}
