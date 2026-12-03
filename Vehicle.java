public class Vehicle {
    private String make;
    private String model;
    private int year;

    // initializes the vehicle information
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // getters and setters for the private variables
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // displays the vehicle information
    public void displayInfo() {
        System.out.println("Vehicle Information");
        System.out.println("-------------------");
        System.out.println("Make:  " + make);
        System.out.println("Model: " + model);
        System.out.println("Year:  " + year);
    }
}