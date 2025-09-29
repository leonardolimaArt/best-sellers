package esoft.book.repository;

import esoft.book.model.Author;
import esoft.book.model.Backing;
import esoft.book.model.Book;
import esoft.book.model.Subject;
import java.util.Date;
import java.util.List;

import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 *
 * @author
 */
public class BookRepositoryImplTest {

    @BeforeClass
    public static void setUpClass() {
        BookRepository bookRepository = BookRepositoryImpl.getInstance();
        final String fname = "John";
        final String mname = "F.";
        final String lname = "Doe";
        final Date birthdate = new Date(0);
        final String bio = "John F. Doe is a fictional character.";
        final Author author = new Author(fname, mname, lname, birthdate, bio);
        final Date pubDate = new Date(0);
        final Date avail = new Date(0);
        for (int i = 0; i < Subject.values().length; i++) {
            Subject subject = Subject.values()[i];
            for (int j = 0; j < subject.ordinal(); j++) {
                bookRepository.createBook("Example Book", pubDate, "Example Publisher",
                        subject, "Example Description", "thumbnail.jpg",
                        "image.jpg", 9.99, avail, "1234567890", 200, Backing.PAPERBACK,
                        "20x30cm", author);
            }

        }
    }

    @Test
    public void testGetBooksBySubjectWithValidSubject() {
        BookRepository bookRepository = BookRepositoryImpl.getInstance();
        for (int i = 0; i < Subject.values().length; i++) {
            Subject subject = Subject.values()[i];
            List<Book> books = (List<Book>) bookRepository.getBooksBySubject(subject);
            assertNotNull("The list should not be null.", books);
            assertEquals("There should be " + subject.ordinal() + " books with subject ARTS.", subject.ordinal(), books.size());
            if (!books.isEmpty()) {
                assertTrue("All books should have the subject " + subject.name(), books.stream().allMatch(book -> book.getSubject() == subject));
           }
        }
    }
}
