// truck inherits from vehicle
public class Truck extends Vehicle {
    public Truck(String make, String model, int year) {
        // calls the parent constructor
        super(make, model, year);
    }

    public void displayType() {
        System.out.println("This is a truck.");
    }
}