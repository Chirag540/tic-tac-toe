class animal{
    void sound(){
        System.out.println("anything");
    }
}
    class dog extends animal{
        void soundd(){
            System.out.println("bark");
        }
    }
        class cat extends animal{
            void sounddd(){
                System.out.println("meow");
            }
        }
    


public class hierarchy {
    public static void main(String[] args) {
        dog d = new dog();
        d.soundd();
        cat c = new cat();
        c.sounddd();

        animal a = new animal();
        a.sound();
        
    }
}
