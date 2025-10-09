class A{
    public int add(int a , int b){
        return a+b;
    }


    public int add(int a , int b , int c){
        return a+b+c;
    }

    public int add(int a , int b , int c , int d){
        return a+b+c+d;
    }
}
public class polymor {
    public static void main(String[] args) {
        A r = new A();
         System.out.println(r.add(2, 4));  
        System.out.println(r.add(3, 5, 6));      
         System.out.println(r.add(3, 5, 6, 8));
        int a =r.add(3, 5, 6);
        System.out.println(a);
    }
}
