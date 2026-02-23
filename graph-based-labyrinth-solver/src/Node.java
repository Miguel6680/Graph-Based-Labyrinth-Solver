

public class Node {
	private int name;
    private boolean marked;

    //unmarked node with given name
    public Node(int nodeName) {
        name = nodeName;
        marked = false;
    }

    //mark/unmark node
    public void setMark(boolean mark) {
        marked = mark;
    }

    //returns current mark
    public boolean getMark() {
        return marked;
    }

    //return name
    public int getName() {
        return name;
    }

    //true if this node has the same name as other node
    public boolean equals(Node otherNode) {
        if (otherNode == null) {
            return false;
        }
        return this.name == otherNode.getName();
    }

}
