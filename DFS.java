import java.util.ArrayList;
import java.util.Stack;

public class DFS extends Pathfinding {

    private ArrayList<Node> finalPath;

    public DFS(Node[][] grid) {

        super(grid);

        finalPath = new ArrayList<>();
    }

    public boolean findPath(Node start, Node end) {

        if (start == null || end == null) {
            return false;
        }

        finalPath.clear();

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                grid[row][col].resetSearchData();
            }
        }

        Stack<Node> stack = new Stack<>();

        start.isVisited = true;

        stack.push(start);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            if (current == end) {

                finalPath = getPath(end);

                return true;
            }

            ArrayList<Node> neighbors = getNeighbors(current);

            for (Node neighbor : neighbors) {

                if (!neighbor.isVisited) {

                    neighbor.isVisited = true;

                    neighbor.parent = current;

                    stack.push(neighbor);
                }
            }
        }

        return false;
    }

    public ArrayList<Node> getFinalPath() {

        return finalPath;
    }
}
