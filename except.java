public class except {
    public static void main(String[] args) {
        int [] arr ={ 30, 40, 50, 60 , 70};
        int [] arr1 = {2,4,5,0,7};

          for(int i =0; i<10; i++){

            try {
                            System.out.println(devide(arr[i], arr1[i]));

                
            } catch (Exception e) {

                System.out.println(e);
                // TODO: handle exception
            }
          }  
          System.out.println("good job");
        

    }

    public static int devide(int a , int b){
try {
    return a/b;
} catch (RuntimeException e ) {
    System.out.println(e);
    return 0;
    
    // TODO: handle exception
}    
    }

        
    }

