
import java.util.ArrayList;
import java.util.PriorityQueue;

public class AStar extends Pathfinding {

    private ArrayList<Node> finalPath;

    private static class NodeEntry {

        Node node;
        double priority;
        double distance;

        NodeEntry(Node node, double priority, double distance) {

            this.node = node;
            this.priority = priority;
            this.distance = distance;
        }
    }

    public AStar(Node[][] grid) {

        super(grid);

        finalPath = new ArrayList<>();
    }

    private double heuristic(Node a, Node b) {

        return Math.abs(a.row - b.row)
                + Math.abs(a.col - b.col);
    }

    @Override
    public boolean findPath(Node start, Node end) {

        resetGridData();
        finalPath.clear();

        if (start == null || end == null) {
            return false;
        }

        PriorityQueue<NodeEntry> queue =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(a.priority, b.priority)
                );

        start.distance = 0;

        queue.add(
                new NodeEntry(
                        start,
                        heuristic(start, end),
                        0
                )
        );

        while (!queue.isEmpty()) {

            NodeEntry entry = queue.poll();

            Node current = entry.node;

            if (current.isVisited) {
                continue;
            }

            current.isVisited = true;

            visitedOrder.add(current);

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

                        double priority =
                                newDistance + heuristic(neighbor, end);

                        queue.add(
                                new NodeEntry(
                                        neighbor,
                                        priority,
                                        newDistance
                                )
                        );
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
