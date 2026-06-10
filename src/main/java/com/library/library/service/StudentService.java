package com.library.library.service;

import com.library.library.entity.Student;
import com.library.library.exception.BadRequestException;
import com.library.library.exception.EmailNotFoundException;
import com.library.library.exception.StudentNotFoundException;
import com.library.library.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.*;

import java.util.List;

@Service

public class StudentService {
    private final Logger log = LoggerFactory.getLogger( getClass() );
@Autowired
    private StudentRepository studentRepository;

    public List<Student> addStudent(Student student) {
        log.debug("Adding new student: {}" ,student.getStudentId());
        if(student.getStudentName()==null || student.getStudentName().isBlank()){
            log.warn("student name should not be empty{}", student.getStudentName());
            throw new BadRequestException("student name cannot be empty");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new BadRequestException("Student email cannot be empty");
        }

        // ✅ Validate email format
        if (!student.getEmail().contains("@")) {
            throw new BadRequestException("Invalid email format: " + student.getEmail());
        }

        // ✅ Validate course

        studentRepository.save(student);
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id)); // ✅ add this line
    }

    public Student getStudentByEmail(String email) {

        return  studentRepository.findByEmail(email)
                .orElseThrow(()-> new EmailNotFoundException(email));
    }
}
