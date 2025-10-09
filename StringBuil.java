import java.util.Scanner;
public class StringBuil {
    public static void main(String[] args) {
        System.out.println("enter a String o be revered");
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();
        StringBuilder str = new StringBuilder(input);
        String rev = "";

        for(int i = str.length()-1; i>=0; i--){
            rev += str.charAt(i); // without reverse()
        }
        System.out.println(rev);
        // System.out.println(str.reverse()); // reverse function
        
        
    }
}
