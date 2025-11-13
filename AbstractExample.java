abstract class Vehicle {
    public abstract void start(); // to have abstract method need to make class abstract

    public void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle { // need to implement start() method because Car is a concrete class
    @Override 
    public void start() {
        System.out.println("Car started with key ignition");
    }

    public void drive() {
        System.out.println("Car is driving");
    }
}

abstract class Bicycle extends Vehicle { // no need to implement start() method here because Bicycle is also abstract
    public void ride() {
        System.out.println("Bicycle started by pedaling");
    }
    
}

public class AbstractExample {
    public static void main(String[] args) {
        //Vehicle vehincle = new Vehicle(); // cannot instantiate abstract class because it is abstract
        System.out.println("=== Abstract Class Example ===");
        Car car = new Car();
        car.start();
        car.drive();
        car.stop();

        System.out.println("\n=== Polymorphism Example ===");
        Vehicle vehicle = new Car();
        vehicle.start();
        vehicle.stop();
    }
}
