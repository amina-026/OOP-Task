package az.itbrains;

public class Restaurant {
    String name;
    String cuisine;
    String location;
    double rating;
    Restaurant(String name,String cuisine,String location,double raiting){
        this.name=name;
        this.cuisine=cuisine;
        this.location=location;
        this.rating=rating;

        System.out.println("Restiran adi: "+name);
        System.out.println("Metbex novu: "+cuisine);
        System.out.println("Yerlesdiyi erazi: "+location);
        System.out.println("Reytingi: "+rating);
    }
    void showRating(){
        if(rating>0){
            if(rating>=4.5){
                System.out.println("Bu restorant boyuk reytinge malikdir");
            }else{
                System.out.println("Raiting orta seviyyededi");
            }
        }else{
            System.out.println("Yanlis melumat daxil olunb");
        }
    }

}
