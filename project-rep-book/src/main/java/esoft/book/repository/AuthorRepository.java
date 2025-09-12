package esoft.book.repository;

import esoft.book.model.Author;
import java.util.Date;
import java.util.Random;

/**
 * 
 * 
 * <img src="./doc-files/AuthorRepository.png" alt="AuthorRepository">
 * @author 
 */
public interface AuthorRepository {

    Author createAuthor(String fname, String mname, String lname, Date birthdate, String bio);

    Author getAnAuthorAnyAuthor(Random random);

    Author getAuthorById(int id);
}
