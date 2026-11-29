 // Abstract class,Inheritance,Polymorphism
abstract class Vehicle {
    abstract void start();
    void stop() {
        System.out.println("Vehicle stops");
    }
}
class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with a key");
    }

    void drive() {
        System.out.println("Car is driving");
    }
}
class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts with a button");
    }
    void ride() {
        System.out.println("Bike is riding");
    }
}

