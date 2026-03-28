package co.edu.cesde.demo.repository;
import co.edu.cesde.demo.models.Student;

import java.util.List;

public interface StudentRepository {
    //crea un tipo, declaración, objeto y recibe
    Student create (Student student);
    //que es lo que devuelve y que necesita para poderlo ejecutar.
    //borrado

    //¿Que pasa si me brindan un ID que no exista?
    boolean delete(Long studentId);

    //actualizacion
    boolean update(Student studentUpdate);

    //búsqueda de informacion por ID
    boolean findById(Long studentId);

    boolean findByDocument_number(String document_number);

    List<Student> findAll(); //Para que me devuleva una lista de estudiantes
    //Revisar un esdtuante ya registrado.
    boolean existsById(String studentId);


}
