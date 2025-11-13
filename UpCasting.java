public class UpCasting { 
    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal dog = new Dog(); // Upcasting
        Cat cat = new Cat(); // No upcasting here
        animal.makeSound();
        dog.makeSound();
        // dog.getLength(); // This line will cause a compile-time error because getLength() is not a method in Animal
        cat.makeSound();
        cat.getLength(); // This works because cat is of type Cat
    }
}