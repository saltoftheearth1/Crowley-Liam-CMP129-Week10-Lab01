// car inherits from vehicle
public class Car extends Vehicle {
    public Car(String make, String model, int year) {
        // calls the parent constructor
        super(make, model, year);
    }

    public void displayType() {
        System.out.println("This is a car.");
    }
}