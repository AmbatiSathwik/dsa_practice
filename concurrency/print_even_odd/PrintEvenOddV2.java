package concurrency.print_even_oddv2;

import java.util.concurrent.Semaphore;

public class PrintEvenOddV2 implements Runnable {

    static int counter = 1;
    int N;
    int remainder;

    Semaphore oddLock;
    Semaphore evenLock;

    public PrintEvenOddV2(int N, int remainder, Semaphore oddLock, Semaphore evenLock) {
        this.N = N;
        this.remainder = remainder;
        this.oddLock = oddLock;
        this.evenLock = evenLock;
    }

    @Override
    public void run() {
        while (counter <= N) {
            try {
                if (remainder == 1) {
                    oddLock.acquire();

                    if (counter <= N) {
                        System.out.println("Current Number is " + counter);
                        counter += 1;
                    }

                    evenLock.release();
                } else {
                    evenLock.acquire();

                    if (counter <= N) {
                        System.out.println("Current Number is " + counter);
                        counter += 1;
                    }

                    oddLock.release();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        Semaphore oddLock = new Semaphore(1);
        Semaphore evenLock = new Semaphore(0);
        
        PrintEvenOddV2 thread1 = new PrintEvenOddV2(20, 1, oddLock, evenLock);
        PrintEvenOddV2 thread2 = new PrintEvenOddV2(20, 0, oddLock, evenLock);

        Thread odd = new Thread(thread1, "odd");
        Thread even = new Thread(thread2, "even");

        odd.start();
        even.start();
    }
}
