package az.itbrains;

public class Teacher extends Person{
    String subject;
    int salary;

    public Teacher(String name, String surname, int age,String subject,int salary) {
        super(name, surname, age);
        this.salary=salary;
        this.subject=subject;

    }
    public void teach(){
        System.out.println(name+ "teaches "+subject);
    }
}
