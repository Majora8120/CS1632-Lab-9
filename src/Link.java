import java.util.ArrayList;

public class Link implements Comparable<Link> {
    private Node node1;
    private Node node2;
    private double length;

    public Link(Node node1, Node node2, double length) {
        if (node1.equals(node2)) {
            throw new IllegalArgumentException("A link cannot connect a node to itself.");
        }
        if (length < 0.0) {
            throw new IllegalArgumentException("Length cannot be negative.");
        }
        this.node1 = node1;
        this.node2 = node2;
        this.length = length;
    }

    public Node getNode1() {
        return node1;
    }

    public Node getNode2() {
        return node2;
    }

    public double getLength() {
        return length;
    }

    @Override
    public int compareTo(Link link) {
        if (node1.equals(link.node1) && node2.equals(link.node2)) {
            return 0;
        }
        return 1;
    }
}
