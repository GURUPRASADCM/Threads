
public class CreateThread{
    public static Object sharesObject = new Object();
    public static void main(String[] args) {

        System.out.println("Main is Starts");

        
        
        Runnable runnableObj1 = ()->{
            System.out.println("Thread 1 is Started");
            System.out.println(Thread.currentThread().getName());
            System.out.println(Thread.currentThread().getState());
            System.out.println(sharesObject.hashCode());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
                throw new RuntimeException();
            }
                System.out.println("Thread 1 is completed");
        };
        
        Runnable runnableObj2 = ()->{
            System.out.println("Thread 2 is Started");
            System.out.println(Thread.currentThread().getName());
            System.out.println(Thread.currentThread().getState());
            System.out.println(sharesObject.hashCode());
            try {
                Thread.sleep(4000);
            } catch (InterruptedException ex) {
                throw new RuntimeException();
            }
                System.out.println("Thread 2 is completed");
        };

        Thread thread1 = new Thread(runnableObj1, "Runnable Thread1");
        thread1.start();

        Thread thread2 = new Thread(runnableObj2, "Runnable Thread2");
        try {
            thread1.join();
        } catch (InterruptedException ex) {
        }
        thread2.start();

        System.out.println("Maain is end");

    }
}

