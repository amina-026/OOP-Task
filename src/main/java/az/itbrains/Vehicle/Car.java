package az.itbrains;

import az.itbrains.Vehicle.Vehicle;

public class Car extends Vehicle {
    int doors;

    public Car(String brand, double speed,int doors) {
        super(brand, speed);
        this.doors=doors;
    }
    public void drive(){
        System.out.println(brand);
    }


    public void calculateRental(int i) {
    }
}
