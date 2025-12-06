import java.util.concurrent.*;

// Runnable task
class PrintTask implements Runnable {
    private String name;

    public PrintTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " → " + name + " is running numbers:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " → " + i);
        }
    }
}

// Callable task
class SumTask implements Callable<Integer> {
    private String name;

    public SumTask(String name) {
        this.name = name;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " → " + name + " is calculating sum:");
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum += i;
            Thread.sleep(200); // simulate work
        }
        return sum;
    }
}

public class RunnableCallableMixClassic {
    public static void main(String[] args) throws Exception {
        // Create a fixed thread pool of 2 threads
        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Create tasks
        Runnable rTask = new PrintTask("Runnable Task");
        Callable<Integer> cTask = new SumTask("Callable Task");

        // Submit tasks
        Future<?> rFuture = executor.submit(rTask);   // Runnable
        Future<Integer> cFuture = executor.submit(cTask); // Callable

        // Wait for Runnable to finish
        rFuture.get(); // blocks until done

        // Get result from Callable
        int result = cFuture.get(); 
        System.out.println(Thread.currentThread().getName() + " → Callable result: " + result);

        executor.shutdown();
    }
}
