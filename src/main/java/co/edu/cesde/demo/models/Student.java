package co.edu.cesde.demo.models;

public class Student extends Person {
    private String birthDate;

    public Student(){
        super();
    }
    public Student(long user_id, boolean status, String last_name, String first_name, String code, String birthDate) {

    }

    public Student(String birthDate) {
        this.birthDate = birthDate;
    }
    @Override
    public String toString() {
        return "Student = " + super.toString()
                + ", birthDate = " + birthDate + '\'';
    }
}
