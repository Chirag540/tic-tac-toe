interface first {
    default void show(){
        System.out.println("first");
    }
}
interface second {
    default void showw(){
        System.out.println("second");
    }

    
}
class third implements first , second{
    third(){
        int age =19;
        System.out.println(age);
    }
}




class interfac {
    public static void main(String[] args) {
        third sc = new third();
        sc.show();
        sc.showw();
        
    }
}
