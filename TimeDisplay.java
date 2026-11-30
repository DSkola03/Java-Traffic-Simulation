import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeDisplay implements Runnable {
    private JLabel timeLabel;
    private volatile boolean running = true;
    private volatile boolean paused = false;

    public TimeDisplay(JLabel timeLabel) {
        this.timeLabel = timeLabel;
    }

    public void run() {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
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
            String time = formatter.format(new Date());
            SwingUtilities.invokeLater(() -> timeLabel.setText("Time: " + time));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                running = false;
            }
        }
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