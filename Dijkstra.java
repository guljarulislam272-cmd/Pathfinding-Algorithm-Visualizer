
import java.util.ArrayList;
import java.util.PriorityQueue;

public class Dijkstra extends Pathfinding {

    private ArrayList<Node> finalPath;

    private static class NodeEntry {

        Node node;
        double distance;

        NodeEntry(Node node, double distance) {

            this.node = node;
            this.distance = distance;
        }
    }

    public Dijkstra(Node[][] grid) {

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

        PriorityQueue<NodeEntry> queue =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(a.distance, b.distance)
                );

        start.distance = 0;

        queue.add(new NodeEntry(start, 0));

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

                        queue.add(
                                new NodeEntry(neighbor, newDistance)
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
