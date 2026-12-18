package az.itbrains;

public class Cars extends Transport {
    int passengerCount;

    Cars(String brand, String model,int rentalPrice, int passengerCount) {
        super(brand, model,  rentalPrice);
        this.passengerCount = passengerCount;
    }

    double calculateRental(int days) {

        System.out.println("Marka adi: " + brand);
        System.out.println("Model adi: " + model);

        if (rentalPrice <= 0) {
            System.out.println("YAnlis Melumat");
            return 0;
        }

        if (days <= 0) {
            System.out.println("Yanlis melumat");
            return 0;
        }
        double yekun = rentalPrice * days;
        System.out.println(days + " gunluk kiraye qiymeti: " + yekun);
        return yekun;
    }
}