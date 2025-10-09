class outer {   // Not public, so it's fine
    private String msg = "hello my name is chirag";

    class Inner {
        void display() {
            System.out.println(msg);
        }
    }
}

public class nestClass {   // This matches the file name: Main.java
    public static void main(String[] args) {
        outer Outer = new outer();              // Outer object
        outer.Inner inner = Outer.new Inner();      // Inner object
        inner.display();                                // Call method
    }
}
