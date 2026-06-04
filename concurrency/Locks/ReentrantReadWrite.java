package concurrency.Locks_reentrant_read_write;

import java.util.concurrent.Semaphore;

public class ReentrantReadWrite {
    // Allows multiple Read locks in parallel
    // When some one acquired write lock, none can acquire read locks.
    // Write locks cant be acquired when some read locks are active. All read locks should be released before acquiring write locks.

    int readCount = 0;

    Semaphore mutex = new Semaphore(1);
    Semaphore wrLock = new Semaphore(1);

    public void readLock() throws InterruptedException {
        mutex.acquire();
        readCount += 1;

        if (readCount == 1) {
            wrLock.acquire();
        }

        mutex.release();
    }

    public void readUnlock() throws InterruptedException  {
        mutex.acquire();

        readCount -= 1;

        if (readCount == 0) {
            wrLock.release();
        }

        mutex.release();
    }

    public void writeLock() throws InterruptedException {
        wrLock.acquire();
    }

    public void writeUnlock() throws InterruptedException {
        wrLock.release();
    }
    
    public static void main(String[] args) {
        ReentrantReadWrite rwLock = new ReentrantReadWrite();

        Runnable readerTask = () -> {
            try {
                rwLock.readLock();
                System.out.println(Thread.currentThread().getName() + " is reading");

                Thread.sleep(2000); //simulate reading

                System.out.println(Thread.currentThread().getName() + "  finished reading");
                rwLock.readUnlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Runnable writeTask = () -> {
            try {
                rwLock.writeLock();
                System.out.println(Thread.currentThread().getName() + " is writing");

                Thread.sleep(5000); //simulate writing

                System.out.println(Thread.currentThread().getName() + "  finished writing");
                rwLock.writeUnlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Thread rt1 = new Thread(readerTask, "readerOne");
        Thread rt2 = new Thread(readerTask, "readerTwo");
        Thread rt3 = new Thread(readerTask, "readerThree");

        Thread wr1 = new Thread(writeTask, "writerOne");
        Thread wr2 = new Thread(writeTask, "writerTwo");

        rt1.start();
        rt2.start();

        wr1.start();

        rt3.start();

        wr2.start();
    }
}
