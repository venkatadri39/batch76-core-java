
package com.oops;

// Parent class
class Vehicle {

    String name;
    int speed;

    Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    void start() {
        System.out.println(name + " is running");
    }

    void stop() {
        System.out.println(name + " is stopping");
    }
}

// Child class 1
class Car extends Vehicle {

    Car(String name, int speed) {
        super(name, speed);
    }

    void openSunroof() {
        System.out.println("Car sunroof is opening");
    }
}

// Child class 2
class Bike extends Vehicle {

    Bike(String name, int speed) {
        super(name, speed);
    }

    void doWheelie() {
        System.out.println("Bike is doing wheelie");
    }
}

// Child class 3
class Truck extends Vehicle {

    Truck(String name, int speed) {
        super(name, speed);
    }

    void loadCargo() {
        System.out.println("Truck is loading cargo");
    }
}

// Main class
public class VehicleMangement {

    public static void main(String[] args) {

        Car c = new Car("Thar", 180);
        Bike b = new Bike("Unicorn", 100);
        Truck t = new Truck("Tata", 100);

        // Car details
        System.out.println("Car Details");
        System.out.println(c.name + " Speed: " + c.speed);
        c.start();
        c.openSunroof();
        c.stop();

        // Bike details
        System.out.println("\nBike Details");
        System.out.println(b.name + " Speed: " + b.speed);
        b.start();
        b.doWheelie();
        b.stop();

        // Truck details
        System.out.println("\nTruck Details");
        System.out.println(t.name + " Speed: " + t.speed);
        t.start();
        t.loadCargo();
        t.stop();
    }
}
