public class loop {
    public static void main(String[] args) {
        int a = 776654567;
        int res=0;
        while (a>0) {
            a = a/10;
            res++;
        }
            System.out.println(res);
            
        
        for(int i =1, j=1; j<=6 ; i*=10 , j++){
            System.out.println(i);

        }
    }
}
