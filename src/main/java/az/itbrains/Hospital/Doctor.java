package az.itbrains;

public class Doctor extends HospitalStaff{
    String specialization;
    int experience;

    Doctor(String name, int age, String department,int experience,String specialization) {
        super(name, age, department);
        this.specialization=specialization;
        this.experience=experience;
    }

    public void diagnose(){
        System.out.println("Specialization= "+specialization);
        if(experience<0){
            System.out.println("yanlis eded daxil olundu");
        }else{
            System.out.println("Experience= "+experience);
        }

    }
}
