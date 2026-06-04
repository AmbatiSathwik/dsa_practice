package concurrency.EventFire;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class SystemEvent {
    // register_callback(func) -> Registers a callback function with service, such that if event is fired it should call all functions. Incase event is already fired, the function executes immediately
    // fireEvent() -> fires the event

    private static boolean isEventFired = false;
    private static List<Runnable> callback;

    static Semaphore mutex = new Semaphore(1);

    public static void register_callback(Runnable rn) {
        boolean shouldExecute = false;

        try {
            mutex.acquire();

            if (isEventFired) {
                shouldExecute = true;
            } else {
                callback.add(rn);
            }

            mutex.release();

            if (shouldExecute) {
                rn.run();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    } 

    public static void fireEvent() {
        List<Runnable> cb_to_run;

        try {
            mutex.acquire();

            if (isEventFired) {
                mutex.release();
                return;
            }

            isEventFired = true;
            cb_to_run = callback;
            callback = null; // future call backs are not stored just executed directly

            mutex.release();

            for (Runnable r : cb_to_run) {
                r.run();
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        callback = new ArrayList<>();

        Runnable r1 = ()->{
            System.out.println("First CB");
        };

        Runnable r2 = () -> {
            System.out.println("Second CB");
        };

        Runnable r3 = () -> {
            System.out.println("Third CB");
        };

        register_callback(r1);
        register_callback(r2);

        System.out.println("Event Fired");
        fireEvent();

        System.out.println("CB after Event Fired");
        register_callback(r3);
    }
}
