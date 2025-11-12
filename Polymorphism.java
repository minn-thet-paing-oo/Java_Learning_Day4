public class Polymorphism {//same object but different behavior
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal = new Dog();
        animal = new Cat();

        System.out.println("Animal sound:");
        animal.makeSound();

        System.out.println("\nDog sound:");
        animal.makeSound();

        System.out.println("\nCat sound:");
        animal.makeSound();
    }
}
