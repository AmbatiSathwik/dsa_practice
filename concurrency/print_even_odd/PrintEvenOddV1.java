package concurrency.print_even_odd;

public class PrintEvenOddV1 implements Runnable {
    static int counter = 1;
    int N;
    int remainder;

    Object lock;

    public PrintEvenOddV1(int N, int remainder, Object lock) {
        this.N = N;
        this.remainder = remainder;
        this.lock = lock;
    }

    @Override
    public void run() {
        while (counter < N) {
            synchronized (lock) {
                if (counter % 2 == remainder) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        throw  new RuntimeException(e);
                    }
                }
                System.out.println("Current Number is : " + counter);
                counter += 1;
                lock.notify();
            }
        }
    }

    public static void main(String[] args) {
        Object lock = new Object();
        
        PrintEvenOddV1 thread1 = new PrintEvenOddV1(20, 1, lock);
        PrintEvenOddV1 thread2 = new PrintEvenOddV1(20, 0, lock);

        Thread odd = new Thread(thread1, "odd");
        Thread even = new Thread(thread2, "even");

        odd.start();
        even.start();
    }

}
