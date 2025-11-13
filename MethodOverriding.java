class Animal {
    public void makeSound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof Woof!");
    }
    public void getLength() {
        System.out.println("The dog is 60 cm long.");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The cat meows: Meow!");
    }
    public void getLength() {
        System.out.println("The cat is 40 cm long.");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println("Animal sound:");
        animal.makeSound();

        System.out.println("\nDog sound:");
        dog.makeSound();

        System.out.println("\nCat sound:");
        cat.makeSound();

        System.out.println("\nDemonstrating runtime polymorphism:");
        Animal[] animals = {new Dog(), new Cat(), new Animal()};
        for (Animal a : animals) {
            a.makeSound();
        }
    }
}
