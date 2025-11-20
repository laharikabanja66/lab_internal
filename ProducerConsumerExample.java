import java.util.LinkedList;
import java.util.Queue;

class ProducerConsumerExample {
    private static final int CAPACITY = 5;
    private final Queue<Integer> queue = new LinkedList<>();

    class Producer extends Thread {
        @Override
        public void run() {
            int value = 0;
            try {
                while (true) {
                    synchronized (queue) {
                        while (queue.size() == CAPACITY) {
                            queue.wait();
                        }
                        System.out.println("Producer produced: " + value);
                        queue.add(value++);
                        queue.notifyAll();
                        Thread.sleep(500); // Simulate time taken to produce
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    class Consumer extends Thread {
        @Override
        public void run() {
            try {
                while (true) {
                    synchronized (queue) {
                        while (queue.isEmpty()) {
                            queue.wait();
                        }
                        int val = queue.remove();
                        System.out.println("Consumer consumed: " + val);
                        queue.notifyAll();
                        Thread.sleep(800); // Simulate time taken to consume
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void startExample() {
        Producer producer = new Producer();
        Consumer consumer = new Consumer();
        producer.start();
        consumer.start();
    }

    public static void main(String[] args) {
        ProducerConsumerExample example = new ProducerConsumerExample();
        example.startExample();
    }
}