package in.sp.main.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entities.IssueBook;
import in.sp.main.entities.Student;

public interface IssueBookRepository extends JpaRepository<IssueBook, Integer> {

    List<IssueBook> findByStudent(Student student);
    List<IssueBook> findByStatus(String status);
    long countByStudentAndStatus(Student student, String status);
}