import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SimulationManager {
    private JLabel timeLabel;
    private JPanel trafficPanel;
    private JPanel carsPanel;

    private Thread timeThread;
    private TimeDisplay timeDisplay;

    private ArrayList<TrafficLight> trafficLights = new ArrayList<>();
    private ArrayList<Thread> trafficLightThreads = new ArrayList<>();
    private ArrayList<JPanel> trafficLightPanels = new ArrayList<>();

    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<Thread> carThreads = new ArrayList<>();
    private ArrayList<JLabel> carLabels = new ArrayList<>();

    private volatile boolean running = false;

    public SimulationManager(JLabel timeLabel, JPanel trafficPanel, JPanel carsPanel) {
        this.timeLabel = timeLabel;
        this.trafficPanel = trafficPanel;
        this.carsPanel = carsPanel;

        // Initialize with 3 intersections and 3 cars
        for (int i = 0; i < 3; i++) {
            addIntersection();
        }
        for (int i = 0; i < 3; i++) {
            addCar();
        }
    }

    public void startSimulation() {
        if (running) return;
        running = true;

        // Start Time thread
        timeDisplay = new TimeDisplay(timeLabel);
        timeThread = new Thread(timeDisplay);
        timeThread.start();

        // Start Traffic lights
        for (TrafficLight tl : trafficLights) {
            Thread t = new Thread(tl);
            t.start();
            trafficLightThreads.add(t);
        }

        // Start Cars
        for (Car c : cars) {
            Thread t = new Thread(c);
            t.start();
            carThreads.add(t);
        }
    }

    public void pauseSimulation() {
        if (!running) return;
        timeDisplay.pause();
        for (TrafficLight tl : trafficLights) tl.pause();
        for (Car c : cars) c.pause();
    }

    public void continueSimulation() {
        if (!running) return;
        timeDisplay.resume();
        for (TrafficLight tl : trafficLights) tl.resume();
        for (Car c : cars) c.resume();
    }

    public void stopSimulation() {
        if (!running) return;
        running = false;

        timeDisplay.stop();
        for (TrafficLight tl : trafficLights) tl.stop();
        for (Car c : cars) c.stop();

        // Interrupt all threads
        for (Thread t : trafficLightThreads) t.interrupt();
        for (Thread t : carThreads) t.interrupt();
        timeThread.interrupt();

        trafficLightThreads.clear();
        carThreads.clear();

        // Reset GUI components for traffic lights and cars
        SwingUtilities.invokeLater(() -> {
            trafficPanel.removeAll();
            carsPanel.removeAll();
            trafficPanel.revalidate();
            trafficPanel.repaint();
            carsPanel.revalidate();
            carsPanel.repaint();
        });

        trafficLights.clear();
        cars.clear();
        carLabels.clear();
        trafficLightPanels.clear();
    }

    public void addIntersection() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(50, 50));
        panel.setBackground(Color.RED);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        trafficPanel.add(panel);
        trafficPanel.revalidate();
        trafficPanel.repaint();

        TrafficLight tl = new TrafficLight(panel);
        trafficLights.add(tl);
        trafficLightPanels.add(panel);
    }

    public void addCar() {
        if (trafficLights.isEmpty()) return; // Need at least one intersection

        JLabel carLabel = new JLabel("Car");
        carLabel.setOpaque(true);
        carLabel.setBackground(Color.BLUE);
        carLabel.setForeground(Color.WHITE);
        carLabel.setBounds(0, carsPanel.getComponentCount() * 40, 60, 30);
        carsPanel.setLayout(null);
        carsPanel.add(carLabel);
        carsPanel.revalidate();
        carsPanel.repaint();

        // Simplified: assign car to first traffic light intersection 0 to 1000 meters
        TrafficLight tl = trafficLights.get(0);
        Car car = new Car(carLabel, tl, 0, 1000, 50); // 50 meters per second speed
        cars.add(car);
        carLabels.add(carLabel);
    }
}