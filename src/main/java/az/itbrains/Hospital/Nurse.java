package az.itbrains;

public class Nurse extends HospitalStaff{
    int shift;
    int roomNumber;

    Nurse(String name, int age, String department,int shift,int roomNumber) {
        super(name, age, department);
        this.shift=shift;
        this.roomNumber=roomNumber;

    }

    public void carePatient(){
        if(shift<0){
            System.out.println("Yanlis eded daxil edilib");
        }else{
            System.out.println("Shift= "+shift);
        }
        if(roomNumber<0){
            System.out.println("Yanlis eded daxil edildi");
        }else{
            System.out.println("Room number= "+roomNumber);
        }
    }
}
