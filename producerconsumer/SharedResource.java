package producerconsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class SharedResource {

    Queue<Integer> queue = new LinkedList<>();

    private static final int size = 3;

    private static int counter = 0;
    private static final Semaphore mutex = new Semaphore(1);
    private static final Semaphore empty = new Semaphore(size);
    private static final Semaphore full = new Semaphore(0);

    public void producer() throws InterruptedException {

        int run = 10;

        do {
            empty.acquire();
            System.out.println("Inside  producer: " + Thread.currentThread());

            mutex.acquire(); // acquire critical section lock

            queue.add(counter);
            System.out.println("Inside  Critical section: " + counter++);

            mutex.release(); // release CS lock

            full.release();
        }while (run-->0);

    }


    public void consumer() throws InterruptedException {

        do {
            full.acquire();
            System.out.println("Inside  consumer: " + Thread.currentThread());

            mutex.acquire(); // acquire critical section lock

            int ele = queue.poll();
            System.out.println("Inside  Critical section: " + ele);

            mutex.release(); // release CS lock

            empty.release();
        }while (true);

    }




}
