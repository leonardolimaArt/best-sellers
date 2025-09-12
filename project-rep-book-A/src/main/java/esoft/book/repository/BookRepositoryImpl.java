package esoft.book.repository;

import esoft.book.model.Author;
import esoft.book.model.Backing;
import esoft.book.model.Book;
import esoft.book.model.Subject;
import esoft.com.util.RandomUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Pattern;

/**
 *
 *
 * <img src="./doc-files/BookRepositoryImpl.png" alt="BookRepositoryImpl">
 * @author
 */
public final class BookRepositoryImpl implements BookRepository {

    private static BookRepository instance;

    private final List<Book> booksById;

    public synchronized static BookRepository getInstance() {
        if (instance == null) {
            instance = new BookRepositoryImpl();
        }
        return instance;
    }

    private BookRepositoryImpl() {
        this(new ArrayList<>());
    }

    private BookRepositoryImpl(List<Book> booksById) {
        this.booksById = booksById;
    }

    @Override
    public Optional<Book> getBook(int bId) {
        return Optional.ofNullable(booksById.get(bId));
    }

    @Override
    public Book getBookById(int bId) {
        return booksById.get(bId);
    }

    @Override
    public Book getABookAnyBook(Random random) {
        return booksById.get(RandomUtil.getRandomInt(random, 0, booksById.size() - 1));
    }

    @Override
    public List<Book> getBooksBySubject(Subject subject) {
        //Esse método retorna uma lista de livros filtrada por um determinado
        //assunto (Subject).
        //Ele é utilizado para acessar o repositório de livros e identificar quais
        //livros pertencem a uma categoria especı́fica (Subject).
        return null;
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        ArrayList<Book> books = new ArrayList<>();
        for (Book book : booksById) {
            if (book.getTitle().startsWith(title)) {
                books.add(book);
                if (books.size() > 50) {
                    break;
                }
            }
        }
        Collections.sort(books, (Book a, Book b) -> a.getTitle().compareTo(b.getTitle()));
        return books;
    }

    @Override
    public List<Book> getBooksByAuthor(String author) {
        Pattern regex = Pattern.compile("^" + author);
        ArrayList<Book> books = new ArrayList<>();
        for (Book book : booksById) {
            if (regex.matcher(book.getAuthor().getLname()).matches()) {
                books.add(book);
                if (books.size() > 50) {
                    break;
                }
            }
        }
        Collections.sort(books, (Book a, Book b) -> a.getTitle().compareTo(b.getTitle()));
        return books;
    }

    @Override
    public List<? extends Book> getNewBooks(Subject subject) {
        ArrayList<Book> books = new ArrayList<>();
        for (Book book : booksById) {
            if (subject.equals(book.getSubject())) {
                books.add(book);
            }
        }
        Collections.sort(books, new Comparator<Book>() {
            public int compare(Book a, Book b) {
                int result = b.getPubDate().compareTo(a.getPubDate());
                if (result == 0) {
                    result = a.getTitle().compareTo(b.getTitle());
                }
                return result;
            }
        });
        return books.subList(0, books.size() >= 50 ? 50 : books.size());
    }

    @Override
    public List<? extends Book> getAllBooks() {
        return Collections.unmodifiableList(booksById);
    }

    @Override
    public synchronized Book createBook(String title, Date pubDate, String publisher,
            Subject subject, String desc, String thumbnail,
            String image, double srp, Date avail, String isbn,
            int page, Backing backing, String dimensions, Author author
    ) {
        int id = booksById.size();
        Book book = new Book(id, title, pubDate, publisher, subject, desc,
                thumbnail, image, srp, avail, isbn, page, backing,
                dimensions, author);
        booksById.add(book);
        return book;
    }

    /**
     *
     * @param book
     * @return
     */
    @Override
    public Book updateBook(Book book) {
        return book;
    }

}
