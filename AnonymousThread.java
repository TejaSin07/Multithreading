import java.util.concurrent.*;

class ThreadDemo {

    public static void main(String[] args) {

        Thread t1 = new Thread() {
            public void run() {
                System.out.println("run() method logic-1");
            }
        };
        t1.start();

        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("run() method logic-2");
            }
        };
        Thread t2 = new Thread(r);
        t2.start();

        Callable<Object> c = new Callable<Object>() {
            public Object call() throws Exception {
                System.out.println("call() method logic-3");
                return null;
            }
        };

        ExecutorService exService = Executors.newFixedThreadPool(1);
        exService.submit(c);
        exService.shutdown();
    }
}
