import java.util.ArrayList;
import java.util.PriorityQueue;

public class Dijkstra extends Pathfinding {

    private ArrayList<Node> finalPath;

    public Dijkstra(Node[][] grid) {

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

        PriorityQueue<Node> queue = new PriorityQueue<>(
                (a, b) -> Double.compare(a.distance, b.distance)
        );

        start.distance = 0;

        queue.add(start);

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.isVisited) {
                continue;
            }

            current.isVisited = true;

            if (current == end) {

                finalPath = getPath(end);

                return true;
            }

            ArrayList<Node> neighbors = getNeighbors(current);

            for (Node neighbor : neighbors) {

                if (!neighbor.isVisited) {

                    double newDistance = current.distance + 1;

                    if (newDistance < neighbor.distance) {

                        neighbor.distance = newDistance;

                        neighbor.parent = current;

                        queue.add(neighbor);
                    }
                }
            }
        }

        return false;
    }

    public ArrayList<Node> getFinalPath() {

        return finalPath;
    }
}
