package co.edu.cesde.demo.repository.impl;

import co.edu.cesde.demo.models.Student;
import co.edu.cesde.demo.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemory implements StudentRepository {

    //generar el ID automatico. autoincremental
    private List<Student> students;
    private Long nextStudentId;
    public StudentRepositoryInMemory() {
        this.students = new ArrayList<>();
        this.nextStudentId = 1L;
    }

    //no se puede crear un estudiante si este ya existe en un documento.
    //cuando voy a llamar este método se deben establecer los datos y verificar que el documento no exista.
    @Override
    public Student create(Student student) {
        if (students == null) {
            return null;
        }
        if(findByDocument_number(student.getDocument_number())){
            return null;
        }
        //setter
        student.setStudentId(nextStudentId++);
        students.add(student);
        return student;
    }

    @Override
    public boolean delete(Long studentId) {
        if (studentId == null) {
            return false;
        }
        if (findByDocument_number(studentId.toString())) {
            return false;
        }
        students.remove(studentId);
        return true;
    }

    @Override
    public boolean update(Student studentUpdate) {
        return false;
    }

    @Override
    public boolean findById(Long studentId) {
        return false;
    }

    @Override
    public boolean findByDocument_number(String document_number) {
        if (document_number == null  || document_number.isBlank()) {
            return false;
        }
        for (Student student : students) {
            if (student.getStudentId().equals(document_number)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public boolean existsById(Student studentId) {
        if (students == null || studentId < 0L) {
            return false;
        }
        return findByDocument_number(studentId.toString());
    }
}
