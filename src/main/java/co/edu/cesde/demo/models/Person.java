package co.edu.cesde.demo.models;

public class Person {

    protected long user_id;
    protected String code;
    protected String document_number;
    protected String first_name;
    protected String last_name;
    protected boolean status;

    public Person() {}

    public Person(long user_id, String code, String document_number, String first_name, String last_name, boolean status) {
        this.user_id = user_id;
        this.code = code;
        this.document_number = document_number;
        this.first_name = first_name;
        this.last_name = last_name;
        this.status = status;
    }

    public Person(long userId, boolean b, String benitez, String selva, long l, String number) {
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getDocument_number() {
        return document_number;
    }

    public void setDocument_number(String document_number) {
        this.document_number = document_number;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public long getUser_id() {
        return user_id;
    }

    public void setUser_id(long user_id) {
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return
                "userId=" + user_id +
                ", code= "  + code + '\'' +
                ", documentNumber= " + document_number + '\'' +
                ", firstName= " + first_name + '\'' +
                ", lastName= " + last_name +'\''+
                ", status= " + status;

    }

}
