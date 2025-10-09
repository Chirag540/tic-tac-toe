 class run extends Thread{
    public void run(){
       System.out.println("RUNNING");
        //System.out.println(Thread.currentThread().getName());
        try {
                    Thread.sleep(2000);

        } catch (Exception e) {}
    }   
}
public class threddd {
    public static void main(String[] args) throws Exception {
        run t1 = new run();
        System.out.println(t1.getState());
            t1.start();
            System.out.println(t1.getState());
            Thread.sleep(100);
            System.out.println(t1.getState());
             t1.join();
            System.out.println(t1.getState());
 }    }
