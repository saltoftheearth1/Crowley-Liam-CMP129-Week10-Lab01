public class VehicleTest {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2024);
        Car car2 = new Car("Honda", "Civic", 2022);
        Truck truck1 = new Truck("Ford", "F-150", 2023);
        Truck truck2 = new Truck("Chevrolet", "Silverado", 2021);

        car1.displayInfo();
        car1.displayType();
        System.out.println();

        car2.displayInfo();
        car2.displayType();
        System.out.println();

        truck1.displayInfo();
        truck1.displayType();
        System.out.println();

        truck2.displayInfo();
        truck2.displayType();
        System.out.println();

        // test the getters
        System.out.println("Original car: " + car2.getMake() + " " + car2.getModel() + " " + car2.getYear());

        // update the car using setters
        car2.setMake("Nissan");
        car2.setModel("Altima");
        car2.setYear(2025);

        System.out.println();
        System.out.println("Updated car information:");
        car2.displayInfo();
        car2.displayType();
    }
}