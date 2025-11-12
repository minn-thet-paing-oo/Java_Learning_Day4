package other;

public class B {
    public static void main(String[] args) {
        A obj = new A();

        System.out.println("Public message: " + obj.publicMessage);
       
        System.out.println("Private message via getter: " + obj.getPrivateMessage());

        System.out.println("Demonstrated private field access within same package");
    }
}