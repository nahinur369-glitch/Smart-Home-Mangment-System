import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class BatchController {
    private SmartHome smartHome;
    private ExecutorService executor;

    public BatchController(SmartHome smartHome) {
        this.smartHome = smartHome;
        executor = Executors.newFixedThreadPool(3);
    }

    public void turnAllOn() {
        List<Future<?>> tasks = new ArrayList<Future<?>>();
        for (final SmartDevice device : smartHome.getDevices()) {
            tasks.add(executor.submit(new Runnable() {
                public void run() {
                    device.turnOn();
                }
            }));
        }
        waitForTasks(tasks);
    }

    public void turnAllOff() {
        List<Future<?>> tasks = new ArrayList<Future<?>>();
        for (final SmartDevice device : smartHome.getDevices()) {
            tasks.add(executor.submit(new Runnable() {
                public void run() {
                    device.turnOff();
                }
            }));
        }
        waitForTasks(tasks);
    }

    private void waitForTasks(List<Future<?>> tasks) {
        for (Future<?> task : tasks) {
            try {
                task.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Operation interrupted.");
            } catch (ExecutionException e) {
                System.out.println("Operation failed.");
            }
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}
