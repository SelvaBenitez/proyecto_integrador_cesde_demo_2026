package co.edu.cesde.demo.repository;
import co.edu.cesde.demo.models.Teacher;

import java.util.List;
//los parametros son los que se reciben.
public interface TeacherRepository {
    Teacher create(Teacher teacher);
    boolean delete(Long teacherId);
    boolean update(Teacher teacher);
    Teacher findById(Long teacherId);
    List<Teacher> findAll();
    boolean existsById(Long teacherId);

    //implementación de repositorios. servicios

}
