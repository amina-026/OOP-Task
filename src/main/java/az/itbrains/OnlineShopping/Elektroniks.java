package az.itbrains;

public class Elektroniks extends Products{
    String brand;
    int warraty;

    public Elektroniks(String name, double price, int stock,String brand,int warraty) {
        super(name, price, stock);
        this.warraty=warraty;
        this.brand=brand;
    }

    public void turnOn(){
        System.out.println("elektronika ise dusdu");
        System.out.println("Ad: "+name);
        if(price<0  ){
            System.out.println("yANlis eded qebulu");
        }else{
            System.out.println("Qiymet: "+price);

        }
        if(stock<0){
            System.out.println("Yanlis  stok qiymeti");
        }else{
            System.out.println("Stok miqdari: "+stock);
        }if(warraty<0){
            System.out.println("Yanlis deyer");
        }else{
            System.out.println("Warraty: "+warraty);
        }

    }
}
