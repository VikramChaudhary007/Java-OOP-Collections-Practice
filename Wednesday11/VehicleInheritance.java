package Wednesday11;

// Parent class
class Vehicle {
    String brand;
    int speed;

    void start() {
        System.out.println("Vehicle is starting...");
    }

    void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

// Child class 1
class Car extends Vehicle {
    int doors;

    void showCarDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Doors: " + doors);
    }
}

// Child class 2
class Bike extends Vehicle {
    boolean hasHelmet;

    void showBikeDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Helmet Available: " + hasHelmet);
    }
}

// Main class
public class VehicleInheritance {

    public static void main(String[] args) {

        // Car object
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.speed = 120;
        c1.doors = 4;

        c1.start();
        c1.showCarDetails();
        c1.stop();

        System.out.println();

        // Bike object
        Bike b1 = new Bike();
        b1.brand = "Splendor";
        b1.speed = 90;
        b1.hasHelmet = true;

        b1.start();
        b1.showBikeDetails();
        b1.stop();
    }
}