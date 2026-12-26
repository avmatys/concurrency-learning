public class MutableInteger {

    private int x;

    public MutableInteger(int x) { this.x = x; }
    public synchronized int get() { return x; }
    public synchronized void set(int x) { this.x = x; }

}
