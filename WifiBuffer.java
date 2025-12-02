import java.util.LinkedList;
import java.util.Queue;

public class WifiBuffer {
    private Queue<String> buffer;
    private int maxSize;

    public WifiBuffer(int maxSize) {
        this.buffer = new LinkedList<>();
        this.maxSize = maxSize;
    }

    public synchronized void addPacket(String packet) {
        if (buffer.size() < maxSize) {
            buffer.offer(packet);
            System.out.println("Packet added: " + packet);
        } else {
            System.out.println("Buffer full! Packet dropped: " + packet);
        }
    }

    public synchronized String getPacket() {
        return buffer.poll();
    }

    public synchronized int getBufferSize() {
        return buffer.size();
    }

    public static void main(String[] args) {
        WifiBuffer wifiBuffer = new WifiBuffer(10);
        
        wifiBuffer.addPacket("Data1");
        wifiBuffer.addPacket("Data2");
        wifiBuffer.addPacket("Data3");
        
        System.out.println("Buffer size: " + wifiBuffer.getBufferSize());
        System.out.println("Retrieved: " + wifiBuffer.getPacket());
    }
}