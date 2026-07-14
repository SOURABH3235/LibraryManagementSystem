package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import in.sp.main.entities.Book;
import in.sp.main.services.BookService;
import java.util.UUID;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import in.sp.main.entities.IssueBook;
import in.sp.main.entities.Student;
import in.sp.main.repositories.StudentRepository;
import in.sp.main.services.IssueBookService;
import in.sp.main.services.StudentService;

@Controller
public class BookControllers {

    @Autowired
    private BookService bookService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private IssueBookService issueBookService;
    
    @Autowired
    private StudentService studentService;
   

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("books", bookService.getAllBooks());

        model.addAttribute("totalBooks",
                bookService.totalBooks());

        model.addAttribute("availableBooks",
                bookService.availableBooks());

        model.addAttribute("issuedBooks",
                bookService.issuedBooks());

        model.addAttribute("categories",
                bookService.totalCategories());

        return "dashboard";
    }

    // ================= Add Book =================

    @GetMapping("/add-book")
    public String addBookPage(Model model) {

        model.addAttribute("book", new Book());

        return "add-book";
    }

    // ================= Save Book =================

    @PostMapping("/save-book")
    public String saveBook(@ModelAttribute Book book,
                           @RequestParam("imageFile") MultipartFile imageFile,
                           Model model) {

        if (bookService.existsByIsbn(book.getIsbn())) {

            model.addAttribute("error", "ISBN already exists.");
            model.addAttribute("book", book);

            return "add-book";
        }

        // Image Upload
        if (!imageFile.isEmpty()) {

            try {

            	String uploadDir = System.getProperty("user.dir")
            	        + "/src/main/resources/static/images/books/";

                Files.createDirectories(Paths.get(uploadDir));

                String fileName =
                        UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

                Path path = Paths.get(uploadDir, fileName);
                System.out.println("Saving image to: " + path.toAbsolutePath());

                Files.copy(
                        imageFile.getInputStream(),
                        path,
                        StandardCopyOption.REPLACE_EXISTING
                );

                book.setImage(fileName);

            } catch (IOException e) {
            	 System.out.println("IMAGE UPLOAD ERROR");
                e.printStackTrace();

            }
        }

        bookService.saveBook(book);

        return "redirect:/dashboard";
    }
    // ================= Edit Book =================

    @GetMapping("/edit-book/{id}")
    public String editBook(@PathVariable int id,
                           Model model) {

        model.addAttribute("book",
                bookService.getBookById(id));

        return "edit-book";
    }

    // ================= Update Book =================

    @PostMapping("/update-book")
    public String updateBook(@ModelAttribute Book book) {

        bookService.updateBook(book);

        return "redirect:/dashboard";
    }

    // ================= Delete Book =================

    @GetMapping("/delete-book/{id}")
    public String deleteBook(@PathVariable int id) {

        bookService.deleteBook(id);

        return "redirect:/dashboard";
    }

    // ================= Book Details =================

    @GetMapping("/book/{id}")
    public String bookDetails(@PathVariable int id,
                              Model model) {

        model.addAttribute("book",
                bookService.getBookById(id));

        return "book-details";
    }

    // ================= Search =================

    @GetMapping("/search")
    public String searchBook(@RequestParam String keyword,
                             Model model) {

        model.addAttribute("books",
                bookService.searchBooks(keyword));

        model.addAttribute("totalBooks",
                bookService.totalBooks());

        model.addAttribute("availableBooks",
                bookService.availableBooks());

        model.addAttribute("issuedBooks",
                bookService.issuedBooks());

        model.addAttribute("categories",
                bookService.totalCategories());

        return "dashboard";
    }
    @GetMapping("/issue-book")
    public String issueBookPage(Model model) {

        List<Student> students = studentRepository.findAll();

        List<Book> books = bookService.getAllBooks();

        model.addAttribute("students", students);
        model.addAttribute("books", books);

        model.addAttribute("issueBook", new IssueBook());

        return "issue-book";
    }
    @PostMapping("/issue-book")
    public String issueBook(@ModelAttribute IssueBook issueBook) {

        issueBook.setIssueDate(LocalDate.now());

        issueBook.setDueDate(LocalDate.now().plusDays(15));

        issueBook.setStatus("ISSUED");

        issueBook.setFine(0);

        Book book = issueBook.getBook();

        book.setAvailableQuantity(
                book.getAvailableQuantity() - 1);

        bookService.updateBook(book);

        issueBookService.issueBook(issueBook);

        return "redirect:/dashboard";
    }
    @GetMapping("/issued-books")
    public String issuedBooks(Model model) {

        model.addAttribute("issuedBooks",
                issueBookService.getIssuedBooks());

        return "issued-books";
    }
    @GetMapping("/return-book/{id}")
    public String returnBook(@PathVariable int id) {

        IssueBook issueBook = issueBookService.getIssueBookById(id);

        issueBook.setStatus("RETURNED");

        LocalDate returnDate = LocalDate.now();

        issueBook.setReturnDate(returnDate);

        // -------- Fine Calculation --------

        double fine = 0;

        if (returnDate.isAfter(issueBook.getDueDate())) {

            long lateDays = ChronoUnit.DAYS.between(
                    issueBook.getDueDate(),
                    returnDate);

            fine = lateDays * 10;

        }

        issueBook.setFine(fine);

        // -------------------------------

        Book book = issueBook.getBook();

        book.setAvailableQuantity(
                book.getAvailableQuantity() + 1);

        bookService.updateBook(book);

        issueBookService.updateIssueBook(issueBook);

        return "redirect:/issued-books";
    }
    @GetMapping("/students")
    public String allStudents(Model model) {

        model.addAttribute("students",
                studentService.getAllStudents());

        return "students";
    } 
    @GetMapping("/delete-student/{id}")
    public String deleteStudent(@PathVariable int id){

        studentService.deleteStudent(id);

        return "redirect:/students";
    }
    
}
