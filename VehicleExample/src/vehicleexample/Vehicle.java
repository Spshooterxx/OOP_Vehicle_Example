package vehicleexample;

public abstract class Vehicle {
    // private attribute
    private String model;

    // constructor
    public Vehicle(String model) {
        this.model = model;
    }

    // abstract method
    public abstract void startEngine();

    // normal method (not abstract)
    public String getVehicleInfo() {
        return "Model: " + model;
    }
}
