// Abstract superclass: we cannot create a plain "Vehicle" object
public abstract class Vehicle {
    // protected: subclasses can use these fields directly
    protected String brand;
    protected int year;

    // private: only Vehicle can access the driver directly
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods: every subclass must write its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method: shared by all subclasses
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    // Default access (no modifier): visible only inside the same package
    void assignDriver(Driver driver) {
        this.driver = driver;
    }

    void showDriver() {
        // Safe handling of null
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}
