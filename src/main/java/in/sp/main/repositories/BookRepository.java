package in.sp.main.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entities.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    // Find by ISBN
    Optional<Book> findByIsbn(String isbn);

    // Check duplicate ISBN
    boolean existsByIsbn(String isbn);

    // Search Books
    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByAuthorContainingIgnoreCase(String author);

    List<Book> findByCategoryContainingIgnoreCase(String category);

}