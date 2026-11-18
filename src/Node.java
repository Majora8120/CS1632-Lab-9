import java.util.ArrayList;

public class Node {
    private String name;
    private ArrayList<Link> links;

    public Node(String name) {
        this.name = name;
        links = new ArrayList<>();
    }

    public String getName()
    {
        return name;
    }

    public ArrayList<Link> getLinks() {
        return links;
    }

    // Returns null if link is equivalent to an existing link
    public Link createLink(Node otherNode, double length) {
        Link link = new Link(this, otherNode, length);
        for (Link l : links) {
            if (l.compareTo(link) == 0) {
                return null;
            }
        }
        links.add(link);
        if (!otherNode.addLink(link)) {
            return null;
        }
        return link;
    }

    // Returns false if link is equivalent to an existing link
    private boolean addLink(Link link) {
        for (Link l : links) {
            if (l.compareTo(link) == 0) {
                return false;
            }
        }
        links.add(link);
        return true;
    }
}
