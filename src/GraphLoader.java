import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class GraphLoader {
    public static Graph loadGraph(String filepath) {
        ArrayList<String> file = readFile(filepath);
        Graph graph = new Graph();
        for (int i = 0; i < file.size(); i++) {
            String line = file.get(i);
            String[] parts = line.split(" ");

            Node node1 = graph.getNode(parts[0]);
            if (node1 == null) {
                node1 = graph.createNode(parts[0]);
            }
            Node node2 = graph.getNode(parts[1]);
            if (node2 == null) {
                node2 = graph.createNode(parts[1]);
            }
            double length = Double.parseDouble(parts[2]);
            graph.createLink(node1, node2, length);
        }
        return graph;
    }

    private static ArrayList<String> readFile(String filepath) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            return lines;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return null;
    }
}
