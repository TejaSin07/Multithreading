// public class SleepInterruptDemo implements Runnable {

//     @Override
//     public void run() {
//         try {
//             System.out.println("Worker thread started, going to sleep...");
            
//             // Thread goes to sleep for 10 seconds
//             Thread.sleep(10000);
            
//             System.out.println("Worker thread woke up normally after 10 sec.");
//         } 
//         catch (InterruptedException e) {
//             System.out.println("Worker thread got interrupted while sleeping!");
//         }
//     }

//     public static void main(String[] args) {
//         SleepInterruptDemo demo = new SleepInterruptDemo();
//         Thread worker = new Thread(demo);

//         worker.start();  // Start the worker thread

//         try {
//             // Main thread sleeps for 3 seconds
//             Thread.sleep(3000);
//         } 
//         catch (InterruptedException e) {
//             e.printStackTrace();
//         }

//         System.out.println("Main thread interrupting worker thread...");
//         worker.interrupt();  // Interrupt the worker while it’s still sleeping
//     }
// }


//Above example when thread stop  after inturrpts



//below example where thread works fine after inturrupts

// public class InterruptContinueDemo implements Runnable {

//     @Override
//     public void run() {
//         System.out.println(Thread.currentThread().getName() + " started.");

//         for (int i = 1; i <= 5; i++) {
//             try {
//                 System.out.println(Thread.currentThread().getName() + " is working, step " + i);
//                 Thread.sleep(2000); // simulate work
//             } catch (InterruptedException e) {
//                 System.out.println(Thread.currentThread().getName() + " was interrupted but continues working!");
//                 // Thread decides to continue despite interruption
//             }
//         }

//         System.out.println(Thread.currentThread().getName() + " finished execution.");
//     }

//     public static void main(String[] args) throws InterruptedException {
//         InterruptContinueDemo demo = new InterruptContinueDemo();
//         Thread worker = new Thread(demo, "WorkerThread");

//         worker.start();

//         Thread.sleep(2500); // Let the thread start and sleep once
//         System.out.println("Main thread interrupting WorkerThread...");
//         worker.interrupt(); // Interrupt the thread

//         worker.join(); // Wait for worker to finish
//         System.out.println("Main thread finished.");
//     }
// }

//thread is in running state and we inturrupt 
public class RunningThreadInterruptSimple implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            // Check if thread was interrupted
            if (Thread.currentThread().isInterrupted()) {   //flag setting 
                System.out.println("Thread detected interrupt but continues working...");
            }

            System.out.println("Working step " + i);

            // simulate some work without sleep
            for (int j = 0; j < 1000000; j++); // dummy work
        }

        System.out.println("Thread finished execution.");
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(new RunningThreadInterruptSimple(), "WorkerThread");
        t.start();

        // Interrupt the thread while it's running
        Thread.sleep(1); // short pause to let thread start         //try by changing 1 to 100
        System.out.println("Main thread interrupting WorkerThread...");
        t.interrupt();

        t.join();
        System.out.println("Main thread finished.");
    }
}
