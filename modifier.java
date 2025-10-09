 class first {
    protected int age = 10 ;
    protected String b = "ram";
    }
    
class second extends first{
   final protected String c = "hello ram";
    

}
class third extends second{
    private int e = 10;

        public int getcall(){
            return e;

        }
        public int setcall(int n){
            e=n;
            return n;
        }

}
public class modifier {
    public static void main(String[] args) {
        second d = new second();
        System.out.println(d.age);
        System.out.println(d.b);
        System.out.println(d.c);
        third g = new third();
        System.out.println(g.getcall());
        g.setcall(20);
        System.out.println(g.getcall());
    }
}
