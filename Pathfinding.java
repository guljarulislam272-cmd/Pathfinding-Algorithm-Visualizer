
import java.util.ArrayList;
import java.util.Collections;

public abstract class Pathfinding {

    protected Node[][] grid;

    protected int rows;
    protected int cols;

    protected ArrayList<Node> visitedOrder;

    public Pathfinding(Node[][] grid) {

        this.grid = grid;

        rows = grid.length;
        cols = grid[0].length;

        visitedOrder = new ArrayList<>();
    }

    public abstract boolean findPath(Node start, Node end);

    public ArrayList<Node> getVisitedOrder() {
        return visitedOrder;
    }

    protected void resetGridData() {

        visitedOrder.clear();

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                grid[row][col].resetSearchData();
            }
        }
    }

    protected ArrayList<Node> getNeighbors(Node current) {

        ArrayList<Node> neighbors = new ArrayList<>();

        int[][] directions = {
                {-1, 0},
                {1, 0},
                {0, -1},
                {0, 1}
        };

        for (int[] direction : directions) {

            int newRow = current.row + direction[0];
            int newCol = current.col + direction[1];

            if (newRow >= 0 && newRow < rows &&
                    newCol >= 0 && newCol < cols) {

                Node neighbor = grid[newRow][newCol];

                if (!neighbor.isWall) {
                    neighbors.add(neighbor);
                }
            }
        }

        return neighbors;
    }

    protected ArrayList<Node> getPath(Node end) {

        ArrayList<Node> path = new ArrayList<>();

        Node current = end;

        while (current != null) {

            path.add(current);

            current = current.parent;
        }

        Collections.reverse(path);

        return path;
    }
}
