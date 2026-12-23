public class Truck extends Vehicle {
    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine starts loudly");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: diesel engine stops");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " tons, Axles: " + numAxles);
    }
}
