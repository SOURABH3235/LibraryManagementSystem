package in.sp.main.services;

import java.util.List;

import in.sp.main.entities.IssueBook;
import in.sp.main.entities.Student;

public interface IssueBookService {

    void issueBook(IssueBook issueBook);

    List<IssueBook> getAllIssuedBooks();

    List<IssueBook> getStudentBooks(Student student);

  

    void updateIssueBook(IssueBook issueBook);
    
    IssueBook getIssueBookById(int id);

	List<IssueBook> getIssuedBooks();
	
	long countStudentBooksByStatus(Student student, String status);
    

}