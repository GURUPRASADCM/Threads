public class ThreadLoc {
    public static void main(String[] args) {
        ThreadLocal<Long> userThreadLocal = new ThreadLocal<>();
        Long userId = 54321L;
        Long userId2 = 987654L;

        Thread RequestThread = new Thread(()->{
            System.out.println("Started Thread for "+userId);
            userThreadLocal.set(userId);
            System.out.println("Completd logic for "+userThreadLocal.get());
            userThreadLocal.remove();
            System.out.println("Removed "+userThreadLocal.get());
        });

        Thread RequestThread2 = new Thread(()->{
            System.out.println("Started Thread for "+userId2);
            userThreadLocal.set(userId2);
            System.out.println("Completd logic for "+userThreadLocal.get());
            userThreadLocal.remove();
            System.out.println("Removed "+userThreadLocal.get());
        });

        RequestThread.start();
        RequestThread2.start();

        InheritableThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();

        Thread ReqursThread3 = new Thread(()->{
            inheritableThreadLocal.set("Instagram");
            userThreadLocal.set(45435345L);

            Thread ReqursThread4 = new Thread(()->{
                System.out.println(inheritableThreadLocal.get());
                System.out.println(userThreadLocal.get());
            });
            ReqursThread4.start();
        });
        ReqursThread3.start();
    }
}
