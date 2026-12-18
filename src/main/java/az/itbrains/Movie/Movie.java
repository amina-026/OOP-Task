package az.itbrains;

public class Movie {
    String title;
    String director;
    String genre;
    double raiting;

    Movie(String title,String director,String genre, double raiting){
        this.director=director;
        this.genre=genre;
        this.raiting= raiting;
        this.title=title;
        System.out.println(director);
        System.out.println(title);
        System.out.println(genre);
        System.out.println(raiting);
    }
    void checkRating(){
        if(raiting>0){
            if(8>=raiting){
                System.out.println("Bu film cox beyenilib");
            }else{
                System.out.println("Bu filmin raitingi ortadir");
            }
        }else{
            System.out.println("sehv melumat");
        }
    }
}
