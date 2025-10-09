class grandfather {
        public void first(){
            System.out.println("first class called");
        }
    }
         class parent extends grandfather {
            public void second(){
                System.out.println("second class called");
            }
        }
            class child extends parent{
                public void third(){
                    super.first();// super keyword use to call parent instances
                    System.out.println("third class called");
                }
            
                
            }

    public class inherit {

    public static void main(String[] args) {
        child sc = new child();
        sc.first();
        sc.second();
        sc.third();
        
        
            
        }
    
        
    
    
}
