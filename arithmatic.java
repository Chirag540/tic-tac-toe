import java.util.Scanner;

public class arithmatic {

    public static void main(String[] args) {
        System.out.println("enter a number to check operations");
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int b = sc.nextInt();
            sc.nextLine();
System.out.println("enter a operation to check");
        String c = sc.nextLine();
    if(c.equals("add")){
        System.out.println(a+b);
    }
    if(c.equals("sub")){
        System.out.println(a-b);
    }
    if(c.equals("multiple")){
System.out.println(a*b);
    }
    if(c.equals("devide")){
        System.out.println(a/b);
    }
    
}
    }
    
