package AssignmentNetworkPacketQueueManagement;


public class CircularQueue {

    private Packet[] packets;
    private int front;
    private int count;

    public CircularQueue() {
        packets = new Packet[4];
        front = 0;
        count = 0;
    }

    // Add a new packet
    public void enqueue(String sourceIP, String destinationIP, String protocol) {

        Packet packet = new Packet(sourceIP, destinationIP, protocol);

        if (!packet.isValidIP(sourceIP) ||
                !packet.isValidIP(destinationIP)) {
            System.out.println("Invalid IP address!");
            return;
        }

        if (!packet.isValidProtocol(protocol)) {
            System.out.println("Invalid protocol!");
            return;
        }

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + count) % packets.length;

        packets[rear] = packet;
        count++;

        System.out.println("Added: " + packet.getPacketId());
    }

    // Remove the oldest packet
    public Packet dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        Packet removed = packets[front];

        packets[front] = null;
        front = (front + 1) % packets.length;
        count--;

        if (count == 0) {
            front = 0;
        }

        System.out.println("Removed: " + removed.getPacketId());

        return removed;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == packets.length;
    }

    // Display packets in FIFO order
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (front + i) % packets.length;
            System.out.println(packets[index]);
        }
    }

    // Double the array capacity
    public void expandCapacity() {

        Packet[] newPackets = new Packet[packets.length * 2];

        for (int i = 0; i < count; i++) {
            int index = (front + i) % packets.length;
            newPackets[i] = packets[index];
        }

        packets = newPackets;
        front = 0;

        System.out.println("New capacity: " + packets.length);
    }

    public int getCapacity() {
        return packets.length;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {
        return (front + count) % packets.length;
    }
}
