
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

public class Solve {

    private UndirectedGraph graph;
    private int width;      // W
    private int length;     // L
    private int blastBombs; // K1
    private int meltBombs;  // K2
    private Node entrance;
    private Node exit;

    //builds a labyrinth from the input file
    public Solve(String inputFile) throws LabyrinthException {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(inputFile));

            String line;

            //first five lines: S, W, L, K1, K2
            line = br.readLine(); // S (scale) - not used
            if (line == null) throw new LabyrinthException("Invalid file: missing S");

            line = br.readLine(); // W
            if (line == null) throw new LabyrinthException("Invalid file: missing W");
            width = Integer.parseInt(line.trim());

            line = br.readLine(); // L
            if (line == null) throw new LabyrinthException("Invalid file: missing L");
            length = Integer.parseInt(line.trim());

            line = br.readLine(); // K1
            if (line == null) throw new LabyrinthException("Invalid file: missing K1");
            blastBombs = Integer.parseInt(line.trim());

            line = br.readLine(); // K2
            if (line == null) throw new LabyrinthException("Invalid file: missing K2");
            meltBombs = Integer.parseInt(line.trim());

            int numNodes = width * length;
            graph = new UndirectedGraph(numNodes);

            //parse the ASCII labyrinth: (2*L - 1) 
            for (int row = 0; row < length; row++) {
                //room row
                String roomLine = br.readLine();
                if (roomLine == null) {
                    throw new LabyrinthException("Unexpected end of file while reading rooms.");
                }

                //rooms at even indices
                for (int col = 0; col < width; col++) {
                    char p = roomLine.charAt(2 * col);
                    int idx = index(row, col);

                    if (p == 'e') {
                        entrance = graph.getNode(idx);
                    } else if (p == 'x') {
                        exit = graph.getNode(idx);
                    } else if (p == 'o') {
                        graph.getNode(idx); 
                    } else {
                        throw new LabyrinthException("Invalid room character: " + p);
                    }
                }

                //horizontal connections in this row 
                for (int col = 0; col < width - 1; col++) {
                    char h = roomLine.charAt(2 * col + 1);
                    connectCells(row, col, row, col + 1, h);
                }

                //vertical connections to the row below except after last row
                if (row < length - 1) {
                    String vertLine = br.readLine();
                    if (vertLine == null) {
                        throw new LabyrinthException("Unexpected end of file while reading vertical walls.");
                    }

                    for (int col = 0; col < width; col++) {
                        char vChar = vertLine.charAt(2 * col);
                        connectCells(row, col, row + 1, col, vChar);
                    }
                }
            }

            if (entrance == null || exit == null) {
                throw new LabyrinthException("Entrance or exit not specified in labyrinth file.");
            }

        } catch (IOException e) {
            throw new LabyrinthException("Error reading file: " + e.getMessage());
        } catch (GraphException ge) {
            throw new LabyrinthException("Graph construction error: " + ge.getMessage());
        } catch (NumberFormatException nfe) {
            throw new LabyrinthException("Invalid number format in labyrinth file.");
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                }
            }
        }
    }

    //returns a reference to the graph representing the lab
    public UndirectedGraph getGraph() {
        return graph;
    }

    //returns an iterator containing the nodes along a path from entrance to exit
    public Iterator findExit() {
        if (entrance == null || exit == null) {
            return null;
        }

        int numNodes = width * length;

        boolean[][][] visited = new boolean[numNodes][blastBombs + 1][meltBombs + 1];

        Stack<Node> path = new Stack<Node>();

        boolean found = dfsState(entrance.getName(), blastBombs, meltBombs, path, visited);
        if (!found) {
            return null;
        }

        //stack is in order entrance to exit
        return path.iterator();
    }

    //DFS over states (node, blastLeft, meltLeft).
    private boolean dfsState(int nodeIndex, int blastLeft, int meltLeft,
                             Stack<Node> path, boolean[][][] visited) {
        //already explored this state
        if (visited[nodeIndex][blastLeft][meltLeft]) {
            return false;
        }
        visited[nodeIndex][blastLeft][meltLeft] = true;

        Node current;
        try {
            current = graph.getNode(nodeIndex);
        } catch (GraphException e) {
            return false;
        }

        path.push(current);

        if (current.equals(exit)) {
            return true;
        }

        ArrayList<Edge> incident;
        try {
            incident = graph.incidentEdges(current);
        } catch (GraphException e) {
            path.pop();
            return false;
        }

        if (incident != null) {
            for (Edge e : incident) {
                Node u = e.firstEndpoint();
                Node v = e.secondEndpoint();
                Node next = (u.getName() == nodeIndex) ? v : u;
                int nextIndex = next.getName();

                int edgeType = e.getType();
                int blastNeeded = 0;
                int meltNeeded = 0;

                if (edgeType == 2) {          // brick wall
                    blastNeeded = 1;
                } else if (edgeType == 3) {   // rock wall
                    blastNeeded = 2;
                } else if (edgeType == 4) {   // metal wall
                    meltNeeded = 1;
                }

                if (blastLeft >= blastNeeded && meltLeft >= meltNeeded) {
                    int newBlast = blastLeft - blastNeeded;
                    int newMelt = meltLeft - meltNeeded;

                    if (dfsState(nextIndex, newBlast, newMelt, path, visited)) {
                        return true;
                    }
                }
            }
        }

        //backtrack
        path.pop();
        return false;
    }

    //connects two cells (r1,c1) and (r2,c2) for symbol
    //'-' or '|' : corridor (1)
    //'b' or 'B' : brick wall (2)
    //'r' or 'R' : rock wall  (3)
    //'m' or 'M' : metal wall (4)
    //'*'        : solid stone (no edge)
    private void connectCells(int r1, int c1, int r2, int c2, char symbol)
            throws GraphException, LabyrinthException {

        if (symbol == '*') {
            //solid stone, no edge at all
            return;
        }

        int type;

        if (symbol == '-' || symbol == '|') {
            type = 1; // corridor
        } else if (symbol == 'b' || symbol == 'B') {
            type = 2; // brick wall
        } else if (symbol == 'r' || symbol == 'R') {
            type = 3; // rock wall
        } else if (symbol == 'm' || symbol == 'M') {
            type = 4; // metal wall
        } else {
            throw new LabyrinthException("Invalid connection symbol: " + symbol);
        }

        Node u = graph.getNode(index(r1, c1));
        Node v = graph.getNode(index(r2, c2));

        graph.insertEdge(u, v, type);
    }

    //converts (row, col) to node index
    private int index(int row, int col) {
        return row * width + col;
    }
}
