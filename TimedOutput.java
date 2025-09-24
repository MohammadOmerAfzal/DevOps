import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TimedOutput {

    public static void main(String[] args) {
        // Create a ScheduledExecutorService with one thread
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        // Schedule a task to run every 30 seconds after an initial delay of 0 seconds
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("This message appears every 30 seconds!");
        }, 0, 30, TimeUnit.SECONDS);

    }
}