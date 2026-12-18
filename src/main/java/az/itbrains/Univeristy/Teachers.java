package az.itbrains;

public class Teachers extends  University {
    String subject;
    double experience;

    public Teachers(String name, String surname, int id, String subject, double experience) {
        super(name, surname, id);

        this.subject = subject;
        this.experience = experience;
    }

    public void teach() {
        System.out.println(name + " is teaching " + subject);
    }
}

