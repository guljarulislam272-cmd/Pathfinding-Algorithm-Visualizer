
import java.util.ArrayList;
import java.util.Stack;

public class DFS extends Pathfinding {

    private ArrayList<Node> finalPath;

    public DFS(Node[][] grid) {

        super(grid);

        finalPath = new ArrayList<>();
    }

    @Override
    public boolean findPath(Node start, Node end) {

        resetGridData();
        finalPath.clear();

        if (start == null || end == null) {
            return false;
        }

        Stack<Node> stack = new Stack<>();

        start.isVisited = true;

        stack.push(start);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            visitedOrder.add(current);

            if (current == end) {

                finalPath = getPath(end);

                return true;
            }

            ArrayList<Node> neighbors = getNeighbors(current);

            for (int i = neighbors.size() - 1; i >= 0; i--) {

                Node neighbor = neighbors.get(i);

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
