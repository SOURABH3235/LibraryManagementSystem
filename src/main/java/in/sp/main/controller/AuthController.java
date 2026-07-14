package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.sp.main.entities.Student;
import in.sp.main.services.StudentService;
import java.security.Principal;
import java.util.List;

import in.sp.main.entities.IssueBook;
import in.sp.main.services.IssueBookService;



@Controller
public class AuthController {

	@Autowired
	private StudentService studentService;
	@Autowired
	private IssueBookService issueBookService;
    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/admin/login")
    public String adminLogin() {
        return "admin-login";
    }

    @GetMapping("/student/login")
    public String studentLogin() {
        return "student-login";
    }

    @GetMapping("/student/register")
    public String studentRegister(Model model) {

        model.addAttribute("student", new Student());

        return "student-register";
    }@PostMapping("/student/register")
    public String registerStudent(@ModelAttribute Student student,
            Model model) {

if (studentService.existsByCollegeId(student.getCollegeId())) {

model.addAttribute("error", "College ID already exists.");
model.addAttribute("student", student);

return "student-register";
}

if (studentService.existsByEmail(student.getEmail())) {

model.addAttribute("error", "Email already exists.");
model.addAttribute("student", student);

return "student-register";
}

studentService.registerStudent(student);

return "redirect:/student/login";
}

    @GetMapping("/student/dashboard")
    public String studentDashboard(Model model, Principal principal) {

        // Logged-in student's College ID
        String collegeId = principal.getName();

        // Fetch student
        Student student = studentService.getStudentByCollegeId(collegeId);

        // Fetch issued books
        List<IssueBook> issuedBooks =
                issueBookService.getStudentBooks(student);
        long returnedBooks =
                issueBookService.countStudentBooksByStatus(student, "RETURNED");

        long borrowedBooks =
                issueBookService.countStudentBooksByStatus(student, "ISSUED");

        model.addAttribute("returnedBooks", returnedBooks);
        model.addAttribute("borrowedBooks", borrowedBooks);

        model.addAttribute("student", student);
        model.addAttribute("issuedBooks", issuedBooks);
        double totalFine =
                issuedBooks.stream()
                           .mapToDouble(IssueBook::getFine)
                           .sum();

        model.addAttribute("totalFine", totalFine);

        return "student-dashboard";
    }
    
    @GetMapping("/student/profile")
    public String studentProfile(Model model,
                                 Principal principal) {

        String collegeId = principal.getName();

        Student student =
                studentService.getStudentByCollegeId(collegeId);

        model.addAttribute("student", student);

        return "student-profile";
    }
    

}