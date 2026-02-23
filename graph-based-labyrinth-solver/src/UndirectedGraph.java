
import java.util.ArrayList;

public class UndirectedGraph implements UndirectedGraphADT {

    //nodes[i] has name i
    private Node[] nodes;

    //adj[i] is the list of edges incident on node i
    private ArrayList<Edge>[] adj;

    //creates an undirected graph with n nodes and no edges
    public UndirectedGraph(int n) {
        nodes = new Node[n];
        adj = (ArrayList<Edge>[]) new ArrayList[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new Node(i);
            adj[i] = new ArrayList<Edge>();
        }
    }

    //check if node index is valid
    private void checkNodeIndex(int index) throws GraphException {
        if (index < 0 || index >= nodes.length) {
            throw new GraphException("Invalid node index: " + index);
        }
    }

    //adds to the graph an edge connecting u and v for given type
    public void insertEdge(Node nodeu, Node nodev, int type) throws GraphException {
        int u = nodeu.getName();
        int v = nodev.getName();

        checkNodeIndex(u);
        checkNodeIndex(v);

        //check if an edge already exists between u and v
        for (Edge e : adj[u]) {
            Node a = e.firstEndpoint();
            Node b = e.secondEndpoint();
            if ((a.getName() == u && b.getName() == v) ||
                (a.getName() == v && b.getName() == u)) {
                throw new GraphException("Edge already exists between " + u + " and " + v);
            }
        }

        Edge e = new Edge(nodes[u], nodes[v], type);
        adj[u].add(e);
        adj[v].add(e); 
    }

    //returns the node with the given name
    public Node getNode(int u) throws GraphException {
        checkNodeIndex(u);
        return nodes[u];
    }

    //returns a list storing all edges incident on node u
    public ArrayList<Edge> incidentEdges(Node u) throws GraphException {
        int idx = u.getName();
        checkNodeIndex(idx);

        if (adj[idx].isEmpty()) {
            return null;
        }

        return adj[idx];
    }

    //returns the edge connecting nodes u and v
    public Edge getEdge(Node u, Node v) throws GraphException {
        int ui = u.getName();
        int vi = v.getName();

        checkNodeIndex(ui);
        checkNodeIndex(vi);

        for (Edge e : adj[ui]) {
            Node a = e.firstEndpoint();
            Node b = e.secondEndpoint();
            if ((a.getName() == ui && b.getName() == vi) ||
                (a.getName() == vi && b.getName() == ui)) {
                return e;
            }
        }

        throw new GraphException("No edge between " + ui + " and " + vi);
    }

    //returns true iff nodes u and v are adjacent
    public boolean areAdjacent(Node u, Node v) throws GraphException {
        int ui = u.getName();
        int vi = v.getName();

        checkNodeIndex(ui);
        checkNodeIndex(vi);

        for (Edge e : adj[ui]) {
            Node a = e.firstEndpoint();
            Node b = e.secondEndpoint();
            if ((a.getName() == ui && b.getName() == vi) ||
                (a.getName() == vi && b.getName() == ui)) {
                return true;
            }
        }

        return false;
    }
}
