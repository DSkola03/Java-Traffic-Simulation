import javax.swing.*;
import java.awt.*;

public class Car implements Runnable {
    private JLabel carLabel;
    private int xPos;
    private int speed; // meters per second
    private volatile boolean running = true;
    private volatile boolean paused = false;

    private TrafficLight.LightState currentLightState = TrafficLight.LightState.RED;
    private TrafficLight trafficLight;
    private int intersectionStartX; // position of intersection on X axis
    private int intersectionEndX;   // position of next intersection or end
    private final int carWidth = 30;

    public Car(JLabel carLabel, TrafficLight trafficLight, int intersectionStartX, int intersectionEndX, int speed) {
        this.carLabel = carLabel;
        this.trafficLight = trafficLight;
        this.intersectionStartX = intersectionStartX;
        this.intersectionEndX = intersectionEndX;
        this.speed = speed;
        this.xPos = 0;
    }

    public void run() {
        while (running) {
            synchronized (this) {
                while (paused) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
            currentLightState = trafficLight.getState();
            if (xPos >= intersectionStartX && xPos < intersectionEndX) {
                if (currentLightState == TrafficLight.LightState.RED) {
                    // Stop on a dime
                    // Do not advance position
                } else {
                    xPos += speed; // speed in meters per second, assume 1 iteration per second
                }
            } else {
                xPos += speed;
            }
            updateCarPosition();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                running = false;
            }
        }
    }

    private void updateCarPosition() {
        SwingUtilities.invokeLater(() -> {
            carLabel.setLocation(xPos, carLabel.getY());
            carLabel.setText("Car @ " + xPos + " m");
        });
    }

    public synchronized void pause() {
        paused = true;
    }

    public synchronized void resume() {
        paused = false;
        notify();
    }

    public void stop() {
        running = false;
    }
}