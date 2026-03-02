package Practice;

public class PrintNumbersWithThreads {


    private int count = 1;

    public synchronized void printNumbers() {

        while (count <= 10) {
            System.out.println(Thread.currentThread().getName() + " -> " + count);

            count++;

            try {
                Thread.sleep(100);
                notify();
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        notify();
    }


    public static void main(String[] args) {
        PrintNumbersWithThreads obj = new PrintNumbersWithThreads();

        Runnable task = obj::printNumbers;
        Thread t1 = new Thread(task, "thread-1");
        Thread t2 = new Thread(task, "thread-2");

        t1.start();
        t2.start();
    }
}
