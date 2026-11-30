import javax.swing.*;
import java.awt.*;

public class TrafficLight implements Runnable {
    public enum LightState { GREEN, YELLOW, RED }
    private volatile LightState state;
    private JPanel panel;
    private volatile boolean running = true;
    private volatile boolean paused = false;

    private final int greenTime = 5000;  // ms
    private final int yellowTime = 2000; // ms
    private final int redTime = 7000;    // ms

    public TrafficLight(JPanel panel) {
        this.panel = panel;
        this.state = LightState.RED;
        updatePanelColor();
    }

    public void run() {
        while (running) {
            cycleLights();
        }
    }

    private void cycleLights() {
        setState(LightState.GREEN);
        sleepWithPause(greenTime);

        setState(LightState.YELLOW);
        sleepWithPause(yellowTime);

        setState(LightState.RED);
        sleepWithPause(redTime);
    }

    private void sleepWithPause(int millis) {
        int waited = 0;
        while (running && waited < millis) {
            synchronized (this) {
                while (paused) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        running = false;
                        return;
                    }
                }
            }
            try {
                Thread.sleep(100);
                waited += 100;
            } catch (InterruptedException e) {
                running = false;
                return;
            }
        }
    }

    private void setState(LightState newState) {
        state = newState;
        updatePanelColor();
    }

    private void updatePanelColor() {
        SwingUtilities.invokeLater(() -> {
            switch(state) {
                case GREEN -> panel.setBackground(Color.GREEN);
                case YELLOW -> panel.setBackground(Color.YELLOW);
                case RED -> panel.setBackground(Color.RED);
            }
            panel.repaint();
        });
    }

    public LightState getState() {
        return state;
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