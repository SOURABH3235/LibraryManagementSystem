package in.sp.main.services;

import java.util.List;

import in.sp.main.entities.Student;

public interface StudentService {

    void registerStudent(Student student);

    Student getStudentByCollegeId(String collegeId);

    Student getStudentById(int id);

    List<Student> getAllStudents();

    void updateStudent(Student student);

    void deleteStudent(int id);
   

    boolean existsByCollegeId(String collegeId);

    boolean existsByEmail(String email);

}