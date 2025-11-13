class A {
    void show() {
        System.out.println("Outer class A");
    }

    class B {
        void display() {
            System.out.println("Inner class B");
        }
    }

    static class C {
        void print() {
            System.out.println("Static inner class C");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        A.B b = obj.new B(); //need to create instance of outer class
        b.display();

        A.C c = new A.C(); // no need to create instance of outer class beccause C is static
        c.print();
    }
}
