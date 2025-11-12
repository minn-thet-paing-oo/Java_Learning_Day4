import other.A;

public class AccessModifiers {
    public static void main(String[] args) {
        A obj = new A();
        obj.display();

        System.out.println("Public message: " + obj.publicMessage);
        System.out.println("Successfully accessed public class, method, and field from different package");
    }
}