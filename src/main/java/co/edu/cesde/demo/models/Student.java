package co.edu.cesde.demo.models;

public class Student extends Person {
    private String birthDate;

    public Student(){
        super();
    }
    public Student(long user_id, boolean status, String last_name, String first_name, String code, String birthDate) {

    }

    private Long studentId;

    public void setStudentId(Long studentId) {
            this.studentId = studentId;
        }
        public Long getStudentId() {
            return studentId;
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
