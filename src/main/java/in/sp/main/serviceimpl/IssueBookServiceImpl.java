package in.sp.main.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import in.sp.main.entities.IssueBook;
import in.sp.main.entities.Student;
import in.sp.main.repositories.IssueBookRepository;
import in.sp.main.services.IssueBookService;

@Service
public class IssueBookServiceImpl implements IssueBookService {

    @Autowired
    private IssueBookRepository issueBookRepository;

    @Override
    public void issueBook(IssueBook issueBook) {
        issueBookRepository.save(issueBook);
    }

    @Override
    public List<IssueBook> getAllIssuedBooks() {
        return issueBookRepository.findAll();
    }

    @Override
    public List<IssueBook> getStudentBooks(Student student) {
        return issueBookRepository.findByStudent(student);
    }

    @Override
    public IssueBook getIssueBookById(int id) {
        return issueBookRepository.findById(id).orElse(null);
    }

    @Override
    public void updateIssueBook(IssueBook issueBook) {
        issueBookRepository.save(issueBook);
    }
    @Override
    public List<IssueBook> getIssuedBooks() {

        return issueBookRepository.findByStatus("ISSUED");

    }

	@Override
	public long countStudentBooksByStatus(Student student, String status) {
		return issueBookRepository.countByStudentAndStatus(student, status);
	}
}