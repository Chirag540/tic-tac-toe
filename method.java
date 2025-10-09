public class method {
    public static void main(String[] args) {
        int a [] ={ 1,2,3,4,5,6,7};
        sumArray(a);

        int b[] = {0,9,8,7,6,5,4,3,2,1};
        sumArray(b);

        String c = "chirag";
       String d= upper(c);
       System.out.println(d);

       prime(54);
             System.out.println(prime(13));
                          System.out.println(prime(14));



       
    }

    public static void sumArray(int[] arr){
        int res =0;
        for (int i : arr) {
            res+= i;
        }
        System.out.println("sum : "+res);
    }
    public static String upper(String str){
        return str.trim().toUpperCase();
    }

    public static boolean prime(int n){
        int res =0;
        for(int i=1; i<n/2; i++){
            if(n%i==0){
                res++;

            }
        }
                    return res==1;

        
    }
    
}
