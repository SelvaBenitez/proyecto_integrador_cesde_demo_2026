package co.edu.cesde.demo.models;

public class Teacher extends Person{
    private String birthDate;

    public Teacher(){
        super();
    }

    public Teacher(long user_id, boolean status, String last_name, String first_name, long document_number, String code, String birthDate) {
        super(user_id, status, last_name, first_name, document_number, code);
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        return "Teacher{} " + super.toString();
    }
}

