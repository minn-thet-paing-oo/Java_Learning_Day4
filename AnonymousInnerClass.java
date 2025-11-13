class Greeting {
    public void sayHello() {
        System.out.println("Hello from Greeting class!");
    }
}
abstract class Hello {
    public abstract void sayHello();
}

public class AnonymousInnerClass {
    public static void main(String[] args) {
        Greeting greeting = new Greeting()
        { // Anonymous Inner Class
            @Override
            public void sayHello() {
                System.out.println("Hello from anonymous inner class!");
            }
        };
        greeting.sayHello();

        // can instantiate abstract calss with anonymous inner class
        //create object of anonymous subclass , not of Hello class
        Hello hello = new Hello() 
        { // Anonymous Inner Class
            @Override
            public void sayHello() {
                System.out.println("Hello from anonymous inner class extending abstract class!");
            }
        };
        hello.sayHello();
    }
}
