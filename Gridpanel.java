import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GridPanel extends JPanel {

    final int ROWS = 20;
    final int COLS = 20;
    final int CELL_SIZE = 25;

    Node[][] grid;

    Node startNode = null;
    Node endNode = null;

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

                    repaint();
                }
            }
        });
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
