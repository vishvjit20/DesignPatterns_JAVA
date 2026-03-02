package Practice.Threads;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerDemo {

    static class SharedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int CAPACITY = 5; // max items allowed in buffer

        public synchronized void produce(int value) throws InterruptedException {
            while (queue.size() == CAPACITY) {
                System.out.println("Buffer full. Producer waiting...");
                wait(); // wait until consumer consumes
            }

            queue.add(value);
            System.out.println("Produced: " + value);

            // notify consumer that new data is available
            notify();
        }

        public synchronized void consume() throws InterruptedException {
            while (queue.isEmpty()) {
                System.out.println("Buffer empty. Consumer waiting...");
                wait(); // wait until producer produces
            }

            int value = queue.poll();
            System.out.println("Consumed: " + value);

            // notify producer that space is available
            notify();
        }
    }

    static class Producer extends Thread {
        private final SharedBuffer buffer;

        public Producer(SharedBuffer buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            int value = 0;
            try {
                while (true) {
                    buffer.produce(value++);
                    Thread.sleep(500); // simulate production time
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Consumer extends Thread {
        private final SharedBuffer buffer;

        public Consumer(SharedBuffer buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    buffer.consume();
                    Thread.sleep(800); // simulate consumption time
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }
}

