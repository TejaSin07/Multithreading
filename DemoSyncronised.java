class Demo1 implements Runnable {

    //print 1-5 and 6-10 and 11-15
    static int x = 0;
	public void printNums() {
		// synchronized for (int i = 1; i <= 10; i++) {  why not allowed?

        synchronized(this){   
        x+= 5;
        for (int i = x-5+1; i <= x; i++) {
                System.out.println(Thread.currentThread().getName() + "=> " + i);
                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                    e.printStackTrace();
                }
		    }
        }
	}

	public void run() {
		printNums();
	}

	public static void main(String[] args) {
		Demo1 d = new Demo1();

		Thread t1 = new Thread(d);
		t1.setName("Thread-1");
		t1.start();

		Thread t2 = new Thread(d);
		t2.setName("Thread-2");
		t2.start();
	}
}
