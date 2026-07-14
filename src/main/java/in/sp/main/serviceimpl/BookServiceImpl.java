package in.sp.main.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Book;
import in.sp.main.repositories.BookRepository;
import in.sp.main.services.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    // ================= Save =================

    @Override
    public void saveBook(Book book) {

        book.setAvailableQuantity(book.getQuantity());

        bookRepository.save(book);
    }

    // ================= Update =================

    @Override
    public void updateBook(Book book) {

        bookRepository.save(book);
    }

    // ================= Delete =================

    @Override
    public void deleteBook(int id) {

        bookRepository.deleteById(id);
    }

    // ================= Get By ID =================

    @Override
    public Book getBookById(int id) {

        return bookRepository.findById(id).orElse(null);
    }

    // ================= Get All =================

    @Override
    public List<Book> getAllBooks() {

        return bookRepository.findAll();
    }

    // ================= Search =================

    @Override
    public List<Book> searchBooks(String keyword) {

        List<Book> books = new ArrayList<>();

        books.addAll(bookRepository.findByTitleContainingIgnoreCase(keyword));
        books.addAll(bookRepository.findByAuthorContainingIgnoreCase(keyword));
        books.addAll(bookRepository.findByCategoryContainingIgnoreCase(keyword));

        return books;
    }

    // ================= ISBN =================

    @Override
    public boolean existsByIsbn(String isbn) {

        return bookRepository.existsByIsbn(isbn);
    }

    // ================= Dashboard =================

    @Override
    public long totalBooks() {

        return bookRepository.count();
    }

    @Override
    public long availableBooks() {

        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getAvailableQuantity() > 0)
                .count();
    }

    @Override
    public long issuedBooks() {

        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getAvailableQuantity() < book.getQuantity())
                .count();
    }

    @Override
    public long totalCategories() {

        return bookRepository.findAll()
                .stream()
                .map(Book::getCategory)
                .distinct()
                .count();
    }

}