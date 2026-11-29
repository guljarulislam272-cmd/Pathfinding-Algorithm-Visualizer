
public class Node {

    int row;
    int col;

    boolean isStart;
    boolean isEnd;
    boolean isWall;
    boolean isVisited;

    Node parent;

    double distance;

    public Node(int row, int col) {

        this.row = row;
        this.col = col;

        this.isStart = false;
        this.isEnd = false;
        this.isWall = false;
        this.isVisited = false;

        this.parent = null;

        this.distance = Double.POSITIVE_INFINITY;
    }

    public void resetSearchData() {

        isVisited = false;
        parent = null;
        distance = Double.POSITIVE_INFINITY;
    }
}
