package AssignmentNetworkPacketQueueManagement;


public class Main {

    public static void main(String[] args) {

        CircularQueue queue = new CircularQueue();


        System.out.println("\n--- STEP 1 ---");

        System.out.println("Size: " + queue.size());
        System.out.println("Empty: " + queue.isEmpty());

        queue.dequeue();


        System.out.println("\n--- STEP 2 ---");

        queue.enqueue("192.168.1.10", "192.168.1.20", "TCP");
        queue.enqueue("192.168.1.11", "192.168.1.21", "UDP");
        queue.enqueue("192.168.1.12", "192.168.1.22", "ICMP");
        queue.enqueue("192.168.1.13", "192.168.1.23", "TCP");

        System.out.println("Size: " + queue.size());
        System.out.println("Full: " + queue.isFull());
        System.out.println("Capacity: " + queue.getCapacity());


        System.out.println("\n--- STEP 3 ---");

        queue.dequeue();
        queue.dequeue();

        System.out.println("Size: " + queue.size());


        System.out.println("\n--- STEP 4 ---");

        queue.enqueue("192.168.1.14", "192.168.1.24", "UDP");
        queue.enqueue("192.168.1.15", "192.168.1.25", "TCP");

        System.out.println("Size: " + queue.size());
        System.out.println("Front: " + queue.getFront());
        System.out.println("Rear: " + queue.getRear());


        System.out.println("\n--- STEP 5 ---");

        queue.enqueue("192.168.1.16", "192.168.1.26", "ICMP");

        System.out.println("Size: " + queue.size());
        System.out.println("Capacity: " + queue.getCapacity());

        queue.displayAll();


        System.out.println("\n--- STEP 6 ---");

        queue.displayAll();

        while (!queue.isEmpty()) {
            queue.dequeue();
        }

        System.out.println("Size: " + queue.size());
        System.out.println("Empty: " + queue.isEmpty());


        System.out.println("\n--- STEP 7 ---");

        CircularQueue testQueue = new CircularQueue();

        testQueue.enqueue("10.0.0.1", "10.0.0.2", "TCP");
        testQueue.enqueue("10.0.0.3", "10.0.0.4", "UDP");

        System.out.println("Before expansion:");
        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.expandCapacity();

        System.out.println("After expansion:");
        System.out.println("Capacity: " + testQueue.getCapacity());
        System.out.println("Size: " + testQueue.size());

        testQueue.displayAll();
    }
}
