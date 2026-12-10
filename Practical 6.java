abstract class Vehicle {
    String brand;
    String model;

    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    abstract void displayDetails();
}

class Car extends Vehicle {
    Car(String brand, String model) {
        super(brand, model);
    }

    void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
    }
}

class Bike extends Vehicle {
    Bike(String brand, String model) {
        super(brand, model);
    }

    void displayDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Bike Model: " + model);
    }
}

class Truck extends Vehicle {
    Truck(String brand, String model) {
        super(brand, model);
    }

    void displayDetails() {
        System.out.println("Truck Brand: " + brand);
        System.out.println("Truck Model: " + model);
    }
}

public class VehicleManagement {
    public static void main(String[] args) {
        Vehicle v;

        v = new Car("Toyota", "Fortuner");
        v.displayDetails();

        v = new Bike("Yamaha", "R15");
        v.displayDetails();

        v = new Truck("Tata", "Signa");
        v.displayDetails();
    }
}
