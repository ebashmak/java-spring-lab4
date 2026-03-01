package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository){
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

//    // ТЗ 3.2: Записать студента на курс (Maintaining bidirectional relationship)
//    public Student assignStudentToCourse(Long studentId, Long courseId) {
//        Student student = getStudentById(studentId);
//        Course course = courseRepository.findById(courseId).orElse(null);
//
//        if (student != null && course != null) {
//            // Добавляем курс в список студента
//            student.getCourses().add(course);
//            // Добавляем студента в список курса (двусторонняя связь)
//            course.getStudents().add(student);
//
//            return studentRepository.save(student);
//        }
//        return null;
//    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Student updateStudent(Long id, Student details) {
        Student student = getStudentById(id);

        if (student != null) {
            student.setFirstName(details.getFirstName());
            student.setLastName(details.getLastName());
            student.setEmail(details.getEmail());
            student.setAge(details.getAge());

            return studentRepository.save(student);
        }
        return null;
    }

    @Transactional
    public Student assignStudentToCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Не найден студент с таким айди: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Не найден курс с таким айди: " + courseId));

        if (!student.getCourses().contains(course)) {
            student.getCourses().add(course);
            course.getStudents().add(student);
        }

        return studentRepository.save(student);
    }
}