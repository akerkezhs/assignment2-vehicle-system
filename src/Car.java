public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // call the Vehicle constructor
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: turn the key, engine starts");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stops");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // print brand and year first
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}
