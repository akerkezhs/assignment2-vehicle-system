public class Main {
    public static void main(String[] args) {
        // Create vehicles
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2024, 4, 75);

        // Create drivers
        Driver aidar = new Driver("Aidar", "KZ12345");
        Driver dana = new Driver("Dana", "KZ67890");

        // Assign drivers: one driver can have many vehicles
        car.assignDriver(aidar);
        truck.assignDriver(aidar);
        motorcycle.assignDriver(dana);
        // electricCar has no driver, to test null handling

        // One array stores different types of vehicles
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.showDriver();
            System.out.println("--------------------");
        }
    }
}
