package in.sp.main.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Student;
import in.sp.main.repositories.StudentRepository;
import in.sp.main.services.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private PasswordEncoder passwordEncoder;
    @Autowired
    private StudentRepository studentRepository;

    
    @Override
    public void registerStudent(Student student) {
    	 student.setPassword(
    	            passwordEncoder.encode(student.getPassword()));

    	    studentRepository.save(student);
    }

    @Override
    public Student getStudentByCollegeId(String collegeId) {
        return studentRepository.findByCollegeId(collegeId).orElse(null);
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public void updateStudent(Student student) {
        studentRepository.save(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    @Override
    public boolean existsByCollegeId(String collegeId) {
        return studentRepository.existsByCollegeId(collegeId);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }
}