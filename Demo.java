class MyThread extends Thread {
    private static final Object lock = new Object(); // shared lock

    MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        synchronized (lock) { // only one thread at a time
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " : " + i);
                try {
                    Thread.sleep(5);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        MyThread t3 = new MyThread("Thread-3");

        t1.start();
        t1.join();
        System.out.println("hi");
        t2.start();
        t3.start();
    }
}
