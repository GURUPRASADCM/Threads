
import java.util.concurrent.atomic.AtomicInteger;

class SharedObject {

    private AtomicInteger atomicInteger = new AtomicInteger(0);

    public void increment() {
        atomicInteger.incrementAndGet();
    }

    
    public int getCount() {
        return atomicInteger.get();
    }
}

public class Atomic {

    public static void main(String[] args) {
        SharedObject sharedObject = new SharedObject();
        new Thread(() -> {
            System.out.println("Thread 1 is started");
            for (int i = 0; i < 50000; i++) {
                sharedObject.increment();
            }
            System.out.println("thread 1 is completed");
        }).start();

        new Thread(() -> {
            System.out.println("Thread 2 is started");
            for (int i = 0; i < 50000; i++) {
                sharedObject.increment();
            }
            System.out.println("thread 2 is completed");
        }).start();

        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("The count is :" + sharedObject.getCount());
    }
}
