package az.itbrains;

public class Student {
    String name;
    String surName;
    int age;
    String groupName;
    double point;


    void showResult(){
        if(point>=50){
            System.out.println("Tebrikler imtahannan kesilmedn");
        }else{
            System.out.println("Teessufki imtahandan kecmedinn");
        }
    }





}
