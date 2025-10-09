
class Mythread extends Thread{
    public Mythread(String name){
        super(name);
    }
    @Override
    public void run(){
        // for(int i =0 ; i>0; i++){
        while (true) {
            System.err.println("hello");
        
            // System.out.println(Thread.currentThread().getName() +" is running ..." );
            // Thread.yield();
        }
    }
}
public class test {
    public static void main(String[] args) throws Exception {
        Mythread t1 = new Mythread("t1");
                // Mythread t2 = new Mythread("t2");
t1.setDaemon(true);
        t1.start();
        System.out.println("main method");
        // t2.start();        
    }
 }
// t2 is running ...0.         
// t1 is running ...0.  
// t2 is running ...1
// t1 is running ...1
// t2 is running ...2
// t1 is running ...2
// t2 is running ...3 //with Thread.yield()
// t1 is running ...3
// t2 is running ...4
// t1 is running ...4


// t1 is running ...3
// t1 is running ...4
// t2 is running ...0 without Thread.yeild()
// t2 is running ...1
// t2 is running ...2
// t2 is running ...3
// t2 is running ...4