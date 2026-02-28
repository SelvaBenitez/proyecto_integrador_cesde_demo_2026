package co.edu.cesde.demo.app;
import co.edu.cesde.demo.models.Person;
import co.edu.cesde.demo.models.Teacher;


public class Main {
    public static void msg(String msg){
        System.out.println(msg);
    }
    public static void main(String[] args) {
        msg("Hello World");
        Person person = new Person();
        Person person2 = new Person();
        Person person3 = new Person();

        person.setFirst_name("John");
        person.getFirst_name();
        person2.setFirst_name("Stef");
        person2.getFirst_name();
        person3.setFirst_name("Chris");
        person3.getFirst_name();

        Person person4 = new Person(1L, true,"Benitez", "Selva",104365565L, "123");

        Teacher teacher = new Teacher();
        teacher.setFirst_name("John");
        teacher.getFirst_name();

        Teacher teacher2 = new Teacher(2L,true,"Murillo","Ivan", 1987654567L,"345");



    }
}
