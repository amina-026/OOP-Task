package az.itbrains;

public class Motorcycle extends Transport {
    int engineCapacity;

    public Motorcycle(String brand, String model, int rentalPrice, int engineCapacity) {
        super(brand, model, rentalPrice);
        this.engineCapacity=engineCapacity;

    }
    public void calculateRental(int days) {
        if (days > 0) {
            System.out.println("Total Price: " + (rentalPrice * days));
        } else {
            System.out.println("Days must be positive!");
        }
        if (engineCapacity > 0) {
            System.out.println("Engine Capacity: " + engineCapacity);
        } else {
            System.out.println("Yanlis eded daxil edilib");
        }
    }
}
