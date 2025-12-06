import java.util.concurrent.*;

class Worker implements Callable<String> {
    private final String name;
    private final int workSeconds;

    Worker(String name, int workSeconds) {
        this.name = name;
        this.workSeconds = workSeconds;
    }

    @Override
    public String call() throws Exception {
        for (int i = 1; i <= workSeconds; i++) {
            System.out.println(System.currentTimeMillis() + " - " + name + " working step " + i);
            Thread.sleep(1000); // simulate 1s of work per step
        }
        System.out.println(System.currentTimeMillis() + " - " + name + " finished.");
        return name + " result";
    }
}

public class ThreadPoolTrace {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3); // single worker thread

        Future<String> f1 = executor.submit(new Worker("Task-1", 2)); // ~2s
        Future<String> f2 = executor.submit(new Worker("Task-2", 3)); // ~3s (queued)
        Future<String> f3 = executor.submit(new Worker("Task-3", 1)); // ~1s (queued)

        // Scenario A: call get() after all submitted (non-blocking at submission time)
        System.out.println("About to call f1.get()");
        System.out.println("Result of f1: " + f1.get()); // blocks until Task-1 done
        System.out.println("Result of f2: " + f2.get()); // blocks until Task-2 done
        System.out.println("Result of f3: " + f3.get()); // blocks until Task-3 done

        executor.shutdown();
    }
}
