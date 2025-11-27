
class Vehicle {
    public void start() {
        System.out.println("Vehicle starting...");
    }
}

class Car extends Vehicle {
    public void carFeature() {
        System.out.println("Car feature: Air Conditioning ON");
    }
}

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle v = new Car();
        v.start();

        Car c = (Car) v;
        c.carFeature();
    }
}
