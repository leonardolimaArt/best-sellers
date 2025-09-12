package esoft.book.repository;

import esoft.book.model.Author;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * AuthorRepositoryImpl provides an implementation of the AuthorRepository interface
 * for managing authors. The Singleton pattern is used to ensure that only one
 * instance of AuthorRepository exists, and the class provides methods for creating
 * authors, retrieving random authors, and retrieving authors by their IDs.
 *
 *  <img src="./doc-files/AuthorRepositoryImpl.png" alt="AuthorRepositoryImpl">
 * @author esoft
 */
public final class AuthorRepositoryImpl implements AuthorRepository {

    private static AuthorRepository instance;
    private final List<Author> authorsById;

    public synchronized static AuthorRepository getInstance() {
        if (instance == null) {
            instance = new AuthorRepositoryImpl();
        }
        return instance;
    }

    private AuthorRepositoryImpl() {
        this(new ArrayList<>());
    }

    private AuthorRepositoryImpl(List<Author> authorsById) {
        this.authorsById = authorsById;
    }

    @Override
    public Author getAnAuthorAnyAuthor(Random random) {
        return authorsById.get(random.nextInt(authorsById.size()));
    }

    @Override
    public Author createAuthor(String fname, String mname, String lname,
            Date birthdate, String bio) {
        Author author = new Author(fname, mname, lname, birthdate, bio);
        authorsById.add(author);
        return author;
    }

    @Override
    public Author getAuthorById(int id) {
        return authorsById.get(id);
    }

}
