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
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The cat meows: Meow!");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal dog = new Dog();
        Animal cat = new Cat();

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
