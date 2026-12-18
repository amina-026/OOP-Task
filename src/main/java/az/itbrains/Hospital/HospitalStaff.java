package az.itbrains;

public class HospitalStaff {
    String name;
    int age;
    String department;

    HospitalStaff(String name,int age,String department){
        this.name=name;
        this.age=age;
        this.department=department;
    }

    void showInfo(){
        System.out.println("Name: " + name);
        if(age<0){
            System.out.println("yanlis eded daxil olunub");
        }else{
            System.out.println("Age: " + age);
        }
        System.out.println("Department: " + department);

    }
}
