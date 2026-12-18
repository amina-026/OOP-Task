package az.itbrains;

public class Students extends  University{
    String group;
    double point;

    public Students(String name, String surname, int id, String group, double point)  {
        super(name, surname, id);
        this.group = group;
        this.point = point;
    }
    public void study() {
        System.out.println(name + " is studying.");
    }
}
