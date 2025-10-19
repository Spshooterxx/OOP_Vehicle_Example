package vehicleexample;

public class Motorcycle extends Vehicle {
    private int engineCC;

    public Motorcycle(String model, int engineCC) {
        super(model);
        this.engineCC = engineCC;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started.");
    }

    public String getMotorcycleInfo() {
        return getVehicleInfo() + ", Engine CC: " + engineCC;
    }
}
