// Multi-level inheritance: ElectricCar -> Car -> Vehicle
public class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String brand, int year, int doors, int batteryCapacity) {
        super(brand, year, doors, "Electric");
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: motor starts silently");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor turns off");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}
