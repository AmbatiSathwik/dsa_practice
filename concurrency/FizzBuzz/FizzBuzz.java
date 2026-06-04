package concurrency.FizzBuzz;

import java.util.concurrent.Semaphore;

public class FizzBuzz implements Runnable {

    // i % 3 == 0 && i % 5 == 0 -> fizzbuzz
    // i % 3 == 0 -> fizz
    // i % 5 == 0 -> buzz
    // else number

    static int counter = 1;

    int N;
    Semaphore[] semaphores;
    Type type;

    public FizzBuzz(int N, Type type, Semaphore[] semaphores) {
        this.N = N;
        this.type = type;
        this.semaphores = semaphores;
    }

    @Override
    public void run() {
        while (counter <= N) {
            try {
                if (type == Type.Number) semaphores[0].acquire();
                else if (type == Type.Fizz) semaphores[1].acquire();
                else if (type == Type.Buzz) semaphores[2].acquire();
                else if (type == Type.FizzBuzz) semaphores[3].acquire();

                if (counter > N) {
                    for (Semaphore s : semaphores) {
                        s.release();
                    }
                    break;
                }


                if (type == Type.Number) System.out.println(counter);
                else if (type == Type.Fizz) System.out.println("Fizz");
                else if (type == Type.Buzz) System.out.println("Buzz");
                else if (type == Type.FizzBuzz) System.out.println("FizzBuzz");

                counter += 1;

                if (counter > N) {
                    for (Semaphore s : semaphores) {
                        s.release();
                    }
                    break;
                }

                if (counter % 3 == 0 && counter % 5 == 0) semaphores[3].release();
                else if (counter % 5 == 0) semaphores[2].release();
                else if (counter % 3 == 0) semaphores[1].release();
                else semaphores[0].release();
            } catch(InterruptedException e) {
                throw new RuntimeException(e);
            }
            
        }
    }
    
    public static void main(String[] args) {
        int numLimit = 20;

        Semaphore[] semaphores = new Semaphore[4];
        semaphores[0] = new Semaphore(1); // number
        semaphores[1] = new Semaphore(0); // fizz
        semaphores[2] = new Semaphore(0); // buzz
        semaphores[3] = new Semaphore(0); // fizzbuzz

        FizzBuzz fizz = new FizzBuzz(numLimit, Type.Fizz, semaphores);
        FizzBuzz buzz = new FizzBuzz(numLimit, Type.Buzz, semaphores);
        FizzBuzz fizzBuzz = new FizzBuzz(numLimit, Type.FizzBuzz, semaphores);
        FizzBuzz number = new FizzBuzz(numLimit, Type.Number, semaphores);

        Thread t1 = new Thread(fizz, "fizz");
        Thread t2 = new Thread(buzz, "buzz");
        Thread t3 = new Thread(fizzBuzz, "fizzBuzz");
        Thread t4 = new Thread(number, "number");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }

    enum Type {
        Fizz,
        Buzz,
        FizzBuzz,
        Number;
    }
}
