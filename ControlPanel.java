import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    JComboBox<String> algorithmBox;

    JButton runButton;
    JButton resetButton;
    JButton clearButton;

    public ControlPanel() {

        setLayout(new FlowLayout());

        algorithmBox = new JComboBox<>(new String[]{
                "BFS",
                "DFS",
                "Dijkstra",
                "A*"
        });

        runButton = new JButton("Run");
        resetButton = new JButton("Reset");
        clearButton = new JButton("Clear Walls");

        add(new JLabel("Algorithm:"));
        add(algorithmBox);

        add(runButton);
        add(resetButton);
        add(clearButton);
    }
}
