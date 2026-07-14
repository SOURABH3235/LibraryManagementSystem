package in.sp.main.services;

import java.util.List;

import in.sp.main.entities.Book;

public interface BookService {

    // Save Book
    void saveBook(Book book);

    // Update Book
    void updateBook(Book book);

    // Delete Book
    void deleteBook(int id);

    // Get Book by ID
    Book getBookById(int id);

    // Get All Books
    List<Book> getAllBooks();

    // Search Books
    List<Book> searchBooks(String keyword);

    // Check ISBN
    boolean existsByIsbn(String isbn);

    // Dashboard Statistics
    long totalBooks();

    long availableBooks();

    long issuedBooks();

    long totalCategories();
}