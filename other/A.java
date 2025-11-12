package other;

public class A {
    public String publicMessage = "Hello from class A in package other";
    private String privateMessage = "This is a private message in class A";

    public void display() {
        System.out.println("This is class A in package other");
    }

    // Public method to access private field
    public String getPrivateMessage() {
        return privateMessage;
    }
}