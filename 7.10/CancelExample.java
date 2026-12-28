import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

class CancelExample {
    
    private static final ExecutorService taskExec = Executors.newFixedThreadPool(2);

    public static void timedRun(final Runnable r, long timeout, TimeUnit unit) throws InterruptedException {
        Future<?> task = taskExec.submit(r);
        try {
            task.get(timeout, unit);
        } catch (TimeoutException e) {
            // Finally will handle this
        } catch (ExecutionException e) {
            throw launderThrowable(e);
        } finally {
            task.cancel(true); // timeout or finished ok
        }
    }

}
