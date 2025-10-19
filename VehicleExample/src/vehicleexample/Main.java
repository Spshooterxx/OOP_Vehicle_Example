package vehicleexample;

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota Corolla", 4);
        Motorcycle myBike = new Motorcycle("Yamaha R15", 155);

        System.out.println("=== Vehicle Info ===");
        System.out.println(myCar.getCarInfo());
        myCar.startEngine();

        System.out.println();

        System.out.println(myBike.getMotorcycleInfo());
        myBike.startEngine();
    }
}
