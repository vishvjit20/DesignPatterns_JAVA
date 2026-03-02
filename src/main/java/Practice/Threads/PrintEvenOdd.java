package Practice.Threads;

public class PrintEvenOdd {

    private static int count = 0;
    private static synchronized void printEvenOdd() {


        for (int i = 0; i < 100; i++) {

            try {
                count++;
                Thread.sleep(100);
                System.out.println(Thread.currentThread().getName() + " " + count);
                Thread.currentThread().notify();
                Thread.currentThread().wait();
            } catch (InterruptedException exception) {
                System.out.println(exception.getMessage());
            }
        }

//        wait();
    }

    public static void main(String[] args) {

        Runnable runner = PrintEvenOdd::printEvenOdd;
        Thread t1 = new Thread(runner, "Thread 1");

        Thread t2 = new Thread(runner, "Thread 2");

        t1.start();
        t2.start();

    }
}
