public class DownCasting {
    public static void main(String[] args) {
        Animal animal = new Dog(); // Upcasting

        // Downcasting
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.getLength(); // Accessing Dog-specific method
        } else {
            System.out.println("The animal is not a Dog.");
        }
    }
}
