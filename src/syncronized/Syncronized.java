package syncronized;

public class Syncronized {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Worker t1 = new Worker(counter);
        Worker t2 = new Worker(counter);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.getCount());
    }
}


	class Counter {
	    private int count = 0;

	    // synchronized method
	    public synchronized void increment() {
	        count++;
	    }

	    public int getCount() {
	        return count;
	    }
	}

	class Worker extends Thread {
	    private Counter counter;

	    public Worker(Counter counter) {
	        this.counter = counter;
	    }

	    @Override
	    public void run() {
	        for (int i = 0; i < 1000; i++) {
	            counter.increment();   // synchronized access
	        }
	    }
	}


