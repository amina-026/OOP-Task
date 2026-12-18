package az.itbrains;

public class Transport {
    String brand;
    String model;
    int rentalPrice;

    Transport(String brand,String model,int rentalPrice){
        this.model=model;
        this.brand=brand;
        this.rentalPrice=rentalPrice;
    }
    void showInfo(){
        System.out.println("Brand= "+brand);
        System.out.println("Model= "+model);
        if(rentalPrice<0){
            System.out.println("Yanlis eded daxil olunb");
        }else{
            System.out.println("Rental Price: " + rentalPrice);
        }

    }

}
