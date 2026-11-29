
import javax.swing.*;
import java.awt.*;

public class GridPanel extends JPanel {

    final int ROWS = 20;
    final int COLS = 20;
    final int CELL_SIZE = 25;

    Node[][] grid;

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
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {

                int x = col * CELL_SIZE;
                int y = row * CELL_SIZE;

                g2.setColor(Color.WHITE);
                g2.fillRect(x, y, CELL_SIZE, CELL_SIZE);

                g2.setColor(Color.GRAY);
                g2.drawRect(x, y, CELL_SIZE, CELL_SIZE);
            }
        }
    }
}
