import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

public class LogService {
    private final ExecutorService exec = newSingleThreadExecutor();

    public void start() { }

    public void stop() throws InterruptedException {
        try {
            exec.shutdown();
            exec.awaitTermination(TIMEOUT, UNIT); // don't have here these consts
        } finally {
            writer.close();
        }
    }

    public void log(String msg) {
        try {
            exec.execute(new WriterTask(msg)); // don't have this class here
        } catch (RejectedExecutionException ignored) { }
    }
}
