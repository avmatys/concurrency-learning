// Just an example
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

import java.io.IOException;

import java.net.ServerSocket;
import java.net.Socket;

class LifecycleWebServer {
    private final ExecutorService exec = Executors.newFixedThreadPool(4);

    public void start() throws IOException {
        ServerSocket socket = new ServerSocket(80);
        while (!exec.isShutdown()) {
            try {
                final Socket conn = socket.accept();
                exec.execute(new Runnable() {
                    public void run() { handleRequest(conn); }
                });
            } catch (RejectedExecutionException e) {
                if (!exec.isShutdown()) 
                    System.out.println("Task was rejected: " + e.getMessage());
            } finally {
                stop();
            }
        }
    }

    public void stop() { exec.shutdown(); }

    // Method contains non implemented class and methods
    void handleRequest(Socket connection) {
        Request req = readRequest(connection); 
        if (isShutdownRequest(req)) 
            stop();
        else 
            dispatchRequest(req); 
    }
}
