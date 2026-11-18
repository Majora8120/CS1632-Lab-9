import java.util.Scanner;

public class Program {
    public static void main() {
        System.out.println("Enter graph filepath:");
        Scanner s = new Scanner(System.in);
        String filepath = s.nextLine();
        Graph graph = GraphLoader.loadGraph(filepath);
        graph.printNodes();
        graph.printLinks();

        System.out.println("\nEnter starting node:");
        String startNode = s.nextLine();
        graph.dijkstra(graph.getNode(startNode));
        System.out.println("Done!");
    }
}
