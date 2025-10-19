package vehicleexample;

public class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String model, int numberOfDoors) {
        super(model); // call Vehicle constructor
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started.");
    }

    public String getCarInfo() {
        return getVehicleInfo() + ", Doors: " + numberOfDoors;
    }
}
