import java.io.IOException;
import java.net.Socket;
import java.io.InputStream;

public class ReaderThread extends Thread {

    private final Socket socket;
    private final InputStream in;

    public ReaderThread(Socket socket) throws IOException {
        this.socket = socket;
        this.in = socket.getInputStream();
    }

    public void interrupt() {
        try {
            socket.close();
        }
        catch(IOException ignored) { }
        finally {
            super.interrupt();
        }
    }

    public void run() {
        try {
            byte[] buf = new byte[BUFSZ]; // don't have this const here
            while(true) {
                int count = in.read(buf);
                if (count < 0) 
                    break;
                else if (count > 0)
                    processBuffer(buf, count); // don't have this method here
            }
        } catch (IOException e) { /* Allows return of the thread */ }
    
    }

}
