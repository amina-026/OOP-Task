package az.itbrains;

public class Employee {
    String name;
    String position;
    int salary;
    int experience;


    Employee(String name,String position,int salary,int experience){
        this.name=name;
        this.position=position;
        this.salary=salary;
        this.experience=experience;
        System.out.println(name);
        System.out.println(position);
        System.out.println(salary);
        System.out.println(experience);
    }
    Employee(){
        name="Amina";
        position="Engineer";
        salary=2000;
        experience=1;
    }
    void showExperience(){
        if(experience>0){
            if(experience>=5){
                System.out.println("Tecrubeli isci");
            }else{
                System.out.println("Yeni isci");
            }
        }
    }

}
