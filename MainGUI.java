import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MainGUI extends JFrame {
    private JLabel timeLabel;
    private JPanel trafficPanel;
    private JPanel carsPanel;
    private JButton startButton, pauseButton, stopButton, continueButton, addCarButton, addIntersectionButton;

    private SimulationManager simManager;

    public MainGUI() {
        super("Traffic Congestion Simulation");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        timeLabel = new JLabel("Time: 00:00:00");
        timeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(timeLabel, BorderLayout.NORTH);

        trafficPanel = new JPanel();
        trafficPanel.setBorder(BorderFactory.createTitledBorder("Traffic Lights"));
        trafficPanel.setLayout(new FlowLayout());
        add(trafficPanel, BorderLayout.CENTER);

        carsPanel = new JPanel();
        carsPanel.setBorder(BorderFactory.createTitledBorder("Cars"));
        carsPanel.setLayout(new FlowLayout());
        add(carsPanel, BorderLayout.SOUTH);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        startButton = new JButton("Start");
        pauseButton = new JButton("Pause");
        stopButton = new JButton("Stop");
        continueButton = new JButton("Continue");
        addCarButton = new JButton("Add Car");
        addIntersectionButton = new JButton("Add Intersection");

        controlPanel.add(startButton);
        controlPanel.add(pauseButton);
        controlPanel.add(stopButton);
        controlPanel.add(continueButton);
        controlPanel.add(addCarButton);
        controlPanel.add(addIntersectionButton);

        add(controlPanel, BorderLayout.EAST);

        simManager = new SimulationManager(timeLabel, trafficPanel, carsPanel);

        // Button actions
        startButton.addActionListener(e -> simManager.startSimulation());
        pauseButton.addActionListener(e -> simManager.pauseSimulation());
        stopButton.addActionListener(e -> simManager.stopSimulation());
        continueButton.addActionListener(e -> simManager.continueSimulation());
        addCarButton.addActionListener(e -> simManager.addCar());
        addIntersectionButton.addActionListener(e -> simManager.addIntersection());

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}