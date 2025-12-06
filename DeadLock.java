public class DeadLock {

    public static void main(String[] args) {

        final String resource1 = "Resource-1";
        final String resource2 = "Resource-2";

        // Thread 1 tries to lock resource1 first, then resource2
        Thread t1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread-1 locked " + resource1);

                try {
                    Thread.sleep(100); // let Thread-2 lock resource2
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread-1 waiting to lock " + resource2);
                synchronized (resource2) {
                    System.out.println("Thread-1 locked " + resource2);
                }
            }
        });

        // Thread 2 tries to lock resource2 first, then resource1
        Thread t2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread-2 locked " + resource2);

                try {
                    Thread.sleep(100); // let Thread-1 lock resource1
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread-2 waiting to lock " + resource1);
                synchronized (resource1) {
                    System.out.println("Thread-2 locked " + resource1);
                }
            }
        });

        t1.start();
        t2.start();
    }
}
