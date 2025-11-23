//public class test {
//    private static int x;
//
//    public static void main(String[] args) {
//        System.out.println(x);
//    }
//}

class Parent {
    static void greet() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    static void greet() {
        System.out.println("Hello from Child");
    }
}

public class test {
    public static void main(String[] args) {
        Child p = (Child) new Parent();
        p.greet(); // Output: Hello from Parent
    }
}

