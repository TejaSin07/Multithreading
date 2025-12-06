class NumberPrinter implements Runnable {
    private int start;
    private int end;
    private String threadName;

    // Constructor
    NumberPrinter(String name, int start, int end) {
        this.threadName = name;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            System.out.println(threadName + " -> " + i);
            try {
                Thread.sleep(100); // just to slow down output so it's visible
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(threadName + " finished.");
    }
}

public class PrintOnetoFifteen {
    public static void main(String[] args) {
        // Create Runnable objects with different ranges
        NumberPrinter r1 = new NumberPrinter("Thread-1", 1, 5);
        NumberPrinter r2 = new NumberPrinter("Thread-2", 6, 10);
        NumberPrinter r3 = new NumberPrinter("Thread-3", 11, 15);

        // Wrap in Thread objects
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        Thread t3 = new Thread(r3);

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All threads finished execution.");
    }
}
