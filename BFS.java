
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS extends Pathfinding {

    private ArrayList<Node> finalPath;

    public BFS(Node[][] grid) {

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

        Queue<Node> queue = new LinkedList<>();

        start.isVisited = true;

        queue.add(start);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            visitedOrder.add(current);

            if (current == end) {

                finalPath = getPath(end);

                return true;
            }

            ArrayList<Node> neighbors = getNeighbors(current);

            for (Node neighbor : neighbors) {

                if (!neighbor.isVisited) {

                    neighbor.isVisited = true;

                    neighbor.parent = current;

                    queue.add(neighbor);
                }
            }
        }

        return false;
    }

    public ArrayList<Node> getFinalPath() {

        return finalPath;
    }
}
