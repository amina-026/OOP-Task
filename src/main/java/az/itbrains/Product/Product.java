package az.itbrains;

public class Product {
    String name;
    String category;
    double price;
    int quantity;

    Product() {
        name = "Samsung";
        category = "Telefon";
        price = 1800;
        quantity = 10;
    }
    public Product(String name,String category,double price,int quantity){
          this.name=name;
          this.category=category;
          this.price=price;
          this.quantity=quantity;

    }
    public void chechStock(){
        if(quantity<0){
            System.out.println("Mwellime razi qalar insAllahhh");
        }else if(quantity==0){
            System.out.println("mehsul stokda neto");
        }else{
            System.out.println("mehsul stokd MOVZUCNDU");
        }
        System.out.println("Mehsulun adi ;"+name);
        System.out.println("mehsulun modeli ; "+category);
        System.out.println("mehsulun qiymeti ;"+price);
        System.out.println("mehsulun sayi ;"+quantity);
    }
}

