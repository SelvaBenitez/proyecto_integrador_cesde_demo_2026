package co.edu.cesde.demo.service.impl;

import co.edu.cesde.demo.models.Student;
import co.edu.cesde.demo.repository.StudentRepository;
import co.edu.cesde.demo.service.StudentService;

public class StudentServiceimpl implements StudentService {

    private final StudentRepository studentRepository;
    public StudentServiceimpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }

    @Override
    public Student create (Student student){
        if (isInvalidStudent(student)) || studentRepository.existsById(student.getDocument_number());
                return null;
    }
    return studentRepository.create(student) ;

    private boolean invalidStudent(Student student){
        return student == null
                ||!isNotBlank(student.getCode())
                ||!isNotBlank(student.getDocument_number())
                ||!isNotBlank(student.getFirst_name())
                ||!isNotBlank(student.getLast_name())
                ||student.getStatus() == null
                ||!isNotBlank(student.getBirthDate);

    }
    private boolean isInvalidStudent(Student student){
        return student !== null && !value.isBlank();
    }
}
