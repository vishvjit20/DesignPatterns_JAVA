package Practice.Threads;

public class PrintNoUsingThread {

    static int counter = 1;

//    static class NewThread implements Runnable {
//
//        @Override
//        public void run() {
//
//            System.out.println("Current Thread is : " + Thread.currentThread().getName());
//
//            while (counter <= 10) {
//                System.out.println("Counter - " + counter);
//
//                try {
//                    counter++;
//                    Thread.sleep(100);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//
//        }
//    }

    static class NewThread extends Thread {

        @Override
        public void run() {
            System.out.println("Current Thread is : " + Thread.currentThread().getName());
            while (counter <= 10) {
                System.out.println("Counter - " + counter);
                try {
                    counter++;
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void main(String[] args) {
        NewThread obj = new NewThread();

        Thread t = new Thread(obj, "thread");
        t.start();


        try {
            t.join();
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }



        System.out.println("Current thread is " + Thread.currentThread().getName());
    }
}
