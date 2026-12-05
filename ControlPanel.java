
import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    JComboBox<String> algorithmBox;

    JButton runButton;
    JButton resetButton;
    JButton clearButton;

    JLabel statsLabel;

    public ControlPanel(GridPanel gridPanel) {

        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER)
        );

        algorithmBox = new JComboBox<>(new String[]{
                "BFS",
                "DFS",
                "Dijkstra",
                "A*"
        });

        runButton = new JButton("Run");
        resetButton = new JButton("Reset");
        clearButton = new JButton("Clear Walls");

        buttonPanel.add(new JLabel("Algorithm:"));
        buttonPanel.add(algorithmBox);
        buttonPanel.add(runButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(clearButton);

        statsLabel = new JLabel(
                "Visited: 0 | Path Length: 0",
                SwingConstants.CENTER
        );

        add(buttonPanel, BorderLayout.CENTER);
        add(statsLabel, BorderLayout.SOUTH);

        runButton.addActionListener(e -> {

            String algorithm =
                    (String) algorithmBox.getSelectedItem();

            gridPanel.runAlgorithm(algorithm);

            statsLabel.setText(
                    "Visited: " + gridPanel.getVisitedCount()
                            + " | Path Length: " + gridPanel.getPathLength()
            );
        });

        resetButton.addActionListener(e -> {

            gridPanel.resetGrid();

            statsLabel.setText(
                    "Visited: 0 | Path Length: 0"
            );
        });

        clearButton.addActionListener(e -> {

            gridPanel.clearWalls();

            statsLabel.setText(
                    "Visited: 0 | Path Length: 0"
            );
        });
    }
}
