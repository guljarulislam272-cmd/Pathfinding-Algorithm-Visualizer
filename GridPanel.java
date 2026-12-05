
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GridPanel extends JPanel {

    final int ROWS = 20;
    final int COLS = 20;
    final int CELL_SIZE = 25;

    Node[][] grid;

    Node startNode = null;
    Node endNode = null;

    ArrayList<Node> finalPath = new ArrayList<>();
    ArrayList<Node> animatedPath = new ArrayList<>();

    Timer animationTimer;

    int visitedCount = 0;
    int pathLength = 0;

    public GridPanel() {

        grid = new Node[ROWS][COLS];

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                grid[row][col] = new Node(row, col);
            }
        }

        setPreferredSize(
                new Dimension(COLS * CELL_SIZE, ROWS * CELL_SIZE)
        );

        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;

                if (row < 0 || row >= ROWS ||
                        col < 0 || col >= COLS) {
                    return;
                }

                Node node = grid[row][col];

                if (startNode == null) {

                    startNode = node;
                    node.isStart = true;

                } else if (endNode == null) {

                    if (node == startNode) {
                        return;
                    }

                    endNode = node;
                    node.isEnd = true;

                } else {

                    if (node != startNode && node != endNode) {

                        node.isWall = !node.isWall;
                    }
                }

                resetSearchData();
                repaint();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {

                if (startNode == null || endNode == null) {
                    return;
                }

                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;

                if (row < 0 || row >= ROWS ||
                        col < 0 || col >= COLS) {
                    return;
                }

                Node node = grid[row][col];

                if (node != startNode && node != endNode) {

                    node.isWall = true;

                    resetSearchData();
                    repaint();
                }
            }
        });
    }

    private void resetSearchData() {

        if (animationTimer != null) {
            animationTimer.stop();
        }

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                grid[row][col].resetSearchData();
            }
        }

        finalPath.clear();
        animatedPath.clear();

        visitedCount = 0;
        pathLength = 0;
    }

    public void runAlgorithm(String algorithm) {

        if (startNode == null || endNode == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select Start and End nodes first."
            );

            return;
        }

        resetSearchData();

        Pathfinding pathfinding;

        if (algorithm.equals("BFS")) {

            pathfinding = new BFS(grid);

        } else if (algorithm.equals("DFS")) {

            pathfinding = new DFS(grid);

        } else if (algorithm.equals("Dijkstra")) {

            pathfinding = new Dijkstra(grid);

        } else {

            pathfinding = new AStar(grid);
        }

        boolean found = pathfinding.findPath(startNode, endNode);

        if (found) {

            if (algorithm.equals("BFS")) {

                finalPath.addAll(
                        ((BFS) pathfinding).getFinalPath()
                );

            } else if (algorithm.equals("DFS")) {

                finalPath.addAll(
                        ((DFS) pathfinding).getFinalPath()
                );

            } else if (algorithm.equals("Dijkstra")) {

                finalPath.addAll(
                        ((Dijkstra) pathfinding).getFinalPath()
                );

            } else {

                finalPath.addAll(
                        ((AStar) pathfinding).getFinalPath()
                );
            }
        }

        ArrayList<Node> visitedNodes =
                new ArrayList<>(pathfinding.getVisitedOrder());

        visitedCount = visitedNodes.size();

        pathLength = found ? finalPath.size() : 0;

        int[] visitedIndex = {0};
        int[] pathIndex = {0};

        animationTimer = new Timer(25, e -> {

            if (visitedIndex[0] < visitedNodes.size()) {

                Node node = visitedNodes.get(visitedIndex[0]);

                node.isVisited = true;

                visitedIndex[0]++;

            } else if (pathIndex[0] < finalPath.size()) {

                Node node = finalPath.get(pathIndex[0]);

                animatedPath.add(node);

                pathIndex[0]++;

            } else {

                animationTimer.stop();
            }

            repaint();
        });

        animationTimer.start();
    }

    public void resetGrid() {

        resetSearchData();
        repaint();
    }

    public void clearWalls() {

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                grid[row][col].isWall = false;
            }
        }

        resetSearchData();
        repaint();
    }

    public int getVisitedCount() {

        return visitedCount;
    }

    public int getPathLength() {

        return pathLength;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        for (int row = 0; row < ROWS; row++) {

            for (int col = 0; col < COLS; col++) {

                Node node = grid[row][col];

                int x = col * CELL_SIZE;
                int y = row * CELL_SIZE;

                if (node.isStart) {

                    g2.setColor(Color.GREEN);

                } else if (node.isEnd) {

                    g2.setColor(Color.RED);

                } else if (node.isWall) {

                    g2.setColor(Color.BLACK);

                } else if (animatedPath.contains(node)) {

                    g2.setColor(Color.YELLOW);

                } else if (node.isVisited) {

                    g2.setColor(Color.CYAN);

                } else {

                    g2.setColor(Color.WHITE);
                }

                g2.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                g2.setColor(Color.GRAY);

                g2.drawRect(x, y, CELL_SIZE, CELL_SIZE);
            }
        }
    }
}
