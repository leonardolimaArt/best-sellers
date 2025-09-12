package esoft.top.service;

import esoft.book.model.Author;
import esoft.book.model.Book;
import esoft.book.model.Subject;
import java.util.List;

/**
 * <img src="./doc-files/OrderRepository.png" alt="TopService"> @author esoft
 */
public interface TopService {

    public static class Counter<T> {
        public final T e;
        public int count;

        public Counter(T e, int count) {
            this.e = e;
            this.count = count;
        }

        public T getE() {
            return this.e;
        }

        public int getCount() {
            return this.count;
        }

        
    }
    
    public static class CounterBook extends Counter<Book>{

        public CounterBook(Book e, int count) {
            super(e, count);
        }


        
    }
    
    public static class CounterAuthor extends Counter<Author>{

        public CounterAuthor(Author e, int count) {
            super(e, count);
        }


    }


    List<CounterBook> getTopBookBySubject(Subject subject_str, int top);
    
    List<CounterAuthor> getTopAuthorBySubject(Subject subject_str, int top);

}
