package az.itbrains;

public class Clothing extends Products{
    String size;
    String color;

    public Clothing(String name,double price,int stock,String size,String color){
        super(name,price,stock);
        this.size=size;
        this.color=color;

    }

    public void tryOn(){
        System.out.println("Geyim sinaq ucun hazirdir");
        System.out.println("AD: "+name);
        System.out.println("Rengi: "+color);

        if(stock<0 ){
            System.out.println("Yanlis deyer qebul olundu");

        }else{

            System.out.println("Stok miqdari: "+stock);


        }
        if(price<0){
            System.out.println("Yanlis qiymet");
        }else{
            System.out.println("Qiymet: "+price);

        }



    }


}
