class Vehicle {
    String brand;
    String model;

    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }
}

class Car extends Vehicle {
    int seats;

    Car(String brand, String model, int seats) {
        super(brand, model);
        this.seats = seats;
    }

    void showCar() {
        display();
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {
    int mileage;

    Bike(String brand, String model, int mileage) {
        super(brand, model);
        this.mileage = mileage;
    }

    void showBike() {
        display();
        System.out.println("Mileage: " + mileage);
    }
}

public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Car c = new Car("BMW", "X5", 5);
        c.showCar();

        System.out.println();

        Bike b = new Bike("Honda", "Shine", 60);
        b.showBike();
    }
}

