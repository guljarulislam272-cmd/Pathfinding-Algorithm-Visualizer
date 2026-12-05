
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame(
                "Pathfinding Algorithm Visualizer"
        );

        GridPanel gridPanel = new GridPanel();

        ControlPanel controlPanel =
                new ControlPanel(gridPanel);

        frame.setLayout(new BorderLayout());

        frame.add(controlPanel, BorderLayout.NORTH);

        frame.add(gridPanel, BorderLayout.CENTER);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}
