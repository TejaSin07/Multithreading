class MyRunnable implements Runnable {
    private String threadName;

    // Constructor
    MyRunnable(String name) {
        this.threadName = name;
    }

    // Run method defines the task for the thread
    @Override
    synchronized public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " is running: " + i);
        }
        System.out.println(threadName + " has finished execution.");
    }
}

public class RunnableDemo {
    public static void main(String[] args) {
        // Create Runnable objects
        MyRunnable r1 = new MyRunnable("Thread-1");
        MyRunnable r2 = new MyRunnable("Thread-2");
        MyRunnable r3 = new MyRunnable("Thread-3");

        // Wrap Runnable objects inside Thread class
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        Thread t3 = new Thread(r3);

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        System.out.println("Main thread is finished.");
    }
}
