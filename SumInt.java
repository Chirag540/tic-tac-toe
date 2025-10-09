import java.util.Scanner;
public class SumInt {
    public static void main(String[] args) {
        System.out.println("write the number to sum");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       int  sum =0;
       int a =0;
        while (n>0) {
            a=n % 10;
            sum +=a;
            n= n/10;

            
        }
        System.out.println(sum);
        
    }
}
