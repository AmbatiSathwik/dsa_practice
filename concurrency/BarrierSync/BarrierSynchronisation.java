package concurrency.BarrierSync;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class BarrierSynchronisation {
    // A barrier semaphore can be used to put a barrier in threads such that all threads running that particular runnable should wait at barrier till all reach at this postion.

    static class BarrierSemaphore {
        int parties;
        int count;

        private final Semaphore mutex = new Semaphore(1);
        private final Semaphore barrier = new Semaphore(0);

        public BarrierSemaphore(int participants) {
            this.parties = participants;
            this.count = participants;
        }

        public void await() throws InterruptedException {
            mutex.acquire();
            count -= 1;

            if (count == 0) {
                //last thread release n-1 permits to allow previous n-1 threads who are waiting for barrier semaphore, this thread is not waiting for barrier semaphore, so continues automatically.

                barrier.release(parties-1);
                count = parties;
                mutex.release();
            } else {
                mutex.release();

                barrier.acquire(); // if this is not a last thread waits till last thread releases permits.
            }
        }
    }

    public static void main(String[] args) {
        int numThreads = 3;
        
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        BarrierSemaphore barrier = new BarrierSemaphore(numThreads);

        for (int i = 0; i < numThreads; i++) {
            executor.submit(()->{
                try {
                    // Phase 1
                    System.out.println("Thread doing 1st work");
                    Thread.sleep(5000);
                    System.out.println("Hit 1st barrier");

                    barrier.await();

                    // Phase 2
                    System.out.println("Thread doing 2st work");
                    Thread.sleep(5000);
                    System.out.println("Hit 2nd barrier");

                    barrier.await();

                    // Phase 3
                    System.out.println("Thread doing 3st work");
                    Thread.sleep(5000);
                    System.out.println("Thread Ends");

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
