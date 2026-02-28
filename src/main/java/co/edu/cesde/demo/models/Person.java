package co.edu.cesde.demo.models;

public class Person {

    private long user_id;
    private String code;
    private long document_number;
    private String first_name;
    private String last_name;
    boolean status;

    public Person() {}

    public Person(long user_id, boolean status, String last_name, String first_name, long document_number, String code) {
        this.user_id = user_id;
        this.status = status;
        this.last_name = last_name;
        this.first_name = first_name;
        this.document_number = document_number;
        this.code = code;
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

    public long getDocument_number() {
        return document_number;
    }

    public void setDocument_number(long document_number) {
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
