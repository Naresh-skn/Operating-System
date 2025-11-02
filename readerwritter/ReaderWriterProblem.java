package readerwritter;

import java.util.concurrent.Semaphore;

class SharedResource {
    int data = 0; // shared data
    int readCount = 0; // number of readers currently reading

    // Semaphores
    Semaphore mutex = new Semaphore(1);     // controls access to readCount
    Semaphore writeLock = new Semaphore(1); // ensures exclusive access for writers

    // Reader method
    public void read() {
        try {
            mutex.acquire();
            readCount++;
            if(readCount==1) writeLock.acquire();
            mutex.release();

            System.out.println(Thread.currentThread().getName() + " is READING: data = " + data);
            Thread.sleep(2000);

            mutex.acquire();
            readCount--;
            if(readCount==0) writeLock.release();
            mutex.release();


        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Writer method
    public void write() {
        try {
            writeLock.acquire();

            // --- Writing section ---
            data++;
            System.out.println(Thread.currentThread().getName() + " is WRITING: new data = " + data);
            Thread.sleep(1000);
            // --- End writing section ---

            writeLock.release();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class ReaderWriterProblem {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        // Create readers
        Thread reader1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                resource.read();
            }
        }, "Reader-1");

        Thread reader2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                resource.read();
            }
        }, "Reader-2");

        // Create writers
        Thread writer1 = new Thread(() -> {
            for (int i = 0; i < 2; i++) {
                resource.write();
            }
        }, "Writer-1");

        Thread writer2 = new Thread(() -> {
            for (int i = 0; i < 2; i++) {
                resource.write();
            }
        }, "Writer-2");

        // Start threads
        reader1.start();
        writer1.start();
        Thread.sleep(1000);
        reader2.start();
        writer2.start();
    }
}
