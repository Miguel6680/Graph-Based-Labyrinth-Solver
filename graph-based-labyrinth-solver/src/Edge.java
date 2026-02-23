
public class Edge {
    private Node firstEndpoint;
    private Node secondEndpoint;
    private int type;

    //creates edge of the given type to connect nodes u and v
    public Edge(Node u, Node v, int edgeType) {
        firstEndpoint = u;
        secondEndpoint = v;
        type = edgeType;
    }

    //returns first endpoint of edge
    public Node firstEndpoint() {
        return firstEndpoint;
    }

    //returns second endpoint of edge
    public Node secondEndpoint() {
        return secondEndpoint;
    }

    //returns type of edge
    public int getType() {
        return type;
    }

    //sets type of edge
    public void setType(int newType) {
        type = newType;
    }

    //returns true if this edge connects the same two nodes as the other edge
    public boolean equals(Edge otherEdge) {
        if (otherEdge == null) {
            return false;
        }

        Node u1 = this.firstEndpoint;
        Node v1 = this.secondEndpoint;
        Node u2 = otherEdge.firstEndpoint();
        Node v2 = otherEdge.secondEndpoint();

        return (u1.equals(u2) && v1.equals(v2)) ||
               (u1.equals(v2) && v1.equals(u2));
    }
}
