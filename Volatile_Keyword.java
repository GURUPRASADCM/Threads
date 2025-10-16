class SharesObject {
    private boolean flag = false;

    public synchronized  boolean getFlag() {
        return flag;
    }

    public synchronized  void setFlag(boolean flag) {
        this.flag = flag;
    }
}

public class Volatile_Keyword{
    public static void main(String[] args) {

        SharesObject sharesObject = new SharesObject();
        
        new Thread(()->{
            System.out.println("Thread 1 is Started");
            try {
                System.out.println("Thread 1 logic is Started");
                Thread.sleep(4000);
                System.out.println("Thread 1 logic is Completed");
                sharesObject.setFlag(true);
                System.out.println("Flag set by Thread 1");
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();


        new Thread(() ->{
            System.out.println("Thread 2 logic is Started");
            while (!sharesObject.getFlag()) {  
            }
            System.out.println("Thread 2 logic is Completed");
        }).start();
    }
}