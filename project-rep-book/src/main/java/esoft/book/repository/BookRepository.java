package esoft.book.repository;

import esoft.book.model.Author;
import esoft.book.model.Backing;
import esoft.book.model.Book;
import esoft.book.model.Subject;
import esoft.com.repository.UpdateException;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * 
 * <img src="./doc-files/BookRepository.png" alt="BookRepository">
 * 
 * @author 
 */
public interface BookRepository {

    Book createBook(String title, Date pubDate, String publisher, Subject subject, String desc, String thumbnail, String image, double srp, Date avail, String isbn, int page, Backing backing, String dimensions, Author author);

    Book getABookAnyBook(Random random);

    Optional<Book> getBook(int bId);

    Book getBookById(int bId);

    Book updateBook(Book book) throws UpdateException;

    List<? extends Book> getBooksByAuthor(String author);

    List<? extends Book> getAllBooks();

    List<? extends Book> getBooksBySubject(Subject subject);

    List<? extends Book> getBooksByTitle(String title);

    List<? extends Book> getNewBooks(Subject subject);

}
