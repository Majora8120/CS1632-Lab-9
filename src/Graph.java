import java.util.*;

public class Graph {
    private ArrayList<Node> nodes;

    public Graph() {
        this.nodes = new ArrayList<>();
    }

    public ArrayList<Node> getNodes() {
        return nodes;
    }

    public Node getNode(String name) {
        for (Node n : nodes) {
            if (n.getName().compareTo(name) == 0) {
                return n;
            }
        }
        return null;
    }

    public Node createNode(String name) {
        Node node = new Node(name);
        if (!addNode(node)) {
            return null;
        }
        return node;
    }

    public boolean addNode(Node node) {
        if (getNode(node.getName()) != null) {
            return false;
        }
        nodes.add(node);
        return true;
    }

    public Link createLink(Node node1, Node node2, double length) {
        return node1.createLink(node2, length);
    }

    public Link createLink(String name1, String name2, double length) {
        Node node1 = getNode(name1);
        Node node2 = getNode(name2);
        if (node1 == null || node2 == null) {
            return null;
        }
        return createLink(node1, node2, length);
    }

    public void printNodes() {
        ArrayList<String> names = new ArrayList<>();
        for (Node n : nodes) {
            names.add(n.getName());
        }
        System.out.println("Nodes:");
        System.out.println(names);
    }

    public void printLinks() {
        System.out.println("Links:");
        ArrayList<Link> printedLinks = new ArrayList<>();
        for (Node n : nodes) {
            for (Link l : n.getLinks()) {
                if (printedLinks.contains(l)) {
                    continue;
                }
                System.out.printf("%s <-> %s Dist: %f\n", l.getNode1().getName(), l.getNode2().getName(), l.getLength());
                printedLinks.add(l);
            }
        }
    }

    public void dijkstra(Node start) {
        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Node> previous = new HashMap<>();

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingDouble(distances::get));
        distances.put(start, 0.0);
        queue.add(start);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            double currentDistance = distances.get(current);

            for (Link l : current.getLinks()) {
                Node neighbor;
                if (l.getNode1() == current) {
                    neighbor = l.getNode2();
                }
                else {
                    neighbor = l.getNode1();
                }

                double newDistance = currentDistance + l.getLength();
                if (newDistance < distances.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);

                    queue.remove(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("Paths:");
        for (Node n : nodes)
        {
            printPath(start, n, previous, distances);
        }
    }

    public void printPath(Node start, Node destination,
                                 Map<Node, Node> previous, Map<Node, Double> distances) {
        ArrayList<Node> path = new ArrayList<>();
        Node current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }
        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).getName());
            if (i + 1 != path.size()) {
                System.out.print(" -> ");
            }
            else {
                System.out.print(" ");
            }
        }
        System.out.println("Distance: " + distances.get(destination));
    }
}
