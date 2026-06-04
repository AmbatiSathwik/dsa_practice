package concurrency.print_even_odd_zero;

import java.util.concurrent.Semaphore;

public class ZeroEvenOdd implements Runnable {
    // print 010203040506......

    static int counter = 1;
    int N;
    ThreadName threadName;

    Semaphore[] semaphores;

    public ZeroEvenOdd(int N, ThreadName threadName, Semaphore[] semaphores) {
        this.N = N;
        this.threadName = threadName;
        this.semaphores = semaphores;
    }


    @Override
    public void run() {
        while (counter <= N) {
            try {
                if (ThreadName.Zero.equals(threadName)) {
                    semaphores[0].acquire();
                    if (counter <= N) {
                        System.out.println("Current Number is " + 0);
                    }

                    if (counter % 2 == 1) {
                        semaphores[2].release();
                    } else {
                        semaphores[1].release();
                    }
                } else if(ThreadName.Odd.equals(threadName)) {
                    semaphores[1].acquire();

                    if (counter <= N) {
                        System.out.println("Current Number is " + counter);
                        counter += 1;
                    }

                    semaphores[0].release();
                } else {
                    semaphores[2].acquire();

                    if (counter <= N) {
                        System.out.println("Current Number is " + counter);
                        counter += 1;
                    }

                    semaphores[0].release();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        Semaphore[] semaphores = new Semaphore[3];
        semaphores[0] = new Semaphore(1); // zero
        semaphores[1] = new Semaphore(0); // odd
        semaphores[2] = new Semaphore(0); // even

        ZeroEvenOdd zeroThread = new ZeroEvenOdd(20, ThreadName.Zero, semaphores);
        ZeroEvenOdd oddThread = new ZeroEvenOdd(20, ThreadName.Odd, semaphores);
        ZeroEvenOdd evenThread = new ZeroEvenOdd(20, ThreadName.Even, semaphores);

        Thread zero = new Thread(zeroThread, "zero");
        Thread odd = new Thread(oddThread, "odd");
        Thread even = new Thread(evenThread, "even");

        zero.start();
        odd.start();
        even.start();
    }




    enum ThreadName {
        Zero,
        Even,
        Odd;
    }
}
