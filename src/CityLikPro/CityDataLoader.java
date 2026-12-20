

package CityLikPro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class CityDataLoader {

    public static Graph loadGraph(String filePath) throws IOException {

        BufferedReader reader = new BufferedReader(
                new FileReader(filePath));

        try {
            String firstLine = readNextLine(reader);
            String[] counts = firstLine.split("\\s+");

            int numberOfLocations = Integer.parseInt(counts[0]);
            int numberOfRoads = Integer.parseInt(counts[1]);

            Graph graph = new Graph(numberOfLocations);
            HashMap<String, Integer> indexes = new HashMap<>();

            for (int i = 0; i < numberOfLocations; i++) {

                String line = readNextLine(reader);
                String[] data = line.split("\\s+");

                String name = data[0];
                char type = data[1].charAt(0);

                Location location = new Location(name, type, i);

                graph.addLocation(location);
                indexes.put(name, i);
            }

            for (int i = 0; i < numberOfRoads; i++) {

                String line = readNextLine(reader);
                String[] data = line.split("\\s+");

                String sourceName = data[0];
                String destinationName = data[1];
                double weight = Double.parseDouble(data[2]);

                Integer source = indexes.get(sourceName);
                Integer destination = indexes.get(destinationName);

                if (source == null || destination == null) {
                    throw new IOException("Invalid road: " + line);
                }

                graph.addRoad(source, destination, weight);
            }

            System.out.println("City data loaded successfully!");
            return graph;

        } finally {
            reader.close();
        }
    }

    private static String readNextLine(BufferedReader reader)
            throws IOException {

        String line;

        while ((line = reader.readLine()) != null) {

            line = line.trim();

            if (!line.isEmpty()) {
                return line;
            }
        }

        throw new IOException("City data file is incomplete!");
    }
}
