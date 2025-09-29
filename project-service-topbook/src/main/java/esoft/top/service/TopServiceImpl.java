package esoft.top.service;

import esoft.abs.model.Item;
import esoft.book.model.Author;
import esoft.book.model.Book;
import esoft.book.model.Subject;
import esoft.book.repository.BookRepository;
import esoft.order.repository.OrderRepository;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 *
 * @author
 */
public class TopServiceImpl implements TopService {

    private OrderRepository orderRepository;
    private BookRepository bookRepository;

    public TopServiceImpl(OrderRepository orderRepository, BookRepository bookRepository) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
    }

       @Override
    public List<CounterBook> getTopBookBySubject(Subject subject, int top) {
           List<Book> books = (List<Book>) bookRepository.getBooksBySubject(subject);

           List<Item> items = books.stream()
                   .map(b -> (Item) b)
                   .collect(Collectors.toList());

           List<OrderRepository.CounterItem> counterItems = orderRepository.getCounterItens(items);
           List<CounterBook> topBooks = counterItems.stream()
                   .sorted((c1, c2) -> Integer.compare(c2.getCount(), c1.getCount()))
                   .limit(top)
                   .map(counterItem -> new CounterBook((Book) counterItem.getItem(), counterItem.getCount()))
                   .collect(Collectors.toList());

           return topBooks;
    }

    @Override
    public List<CounterAuthor> getTopAuthorBySubject(Subject subject, int top) {
        List<Item> listItemBySubject = bookRepository.getBooksBySubject(subject).stream().map(b -> (Item) b).collect(Collectors.toList());
        List<OrderRepository.CounterItem> listCounterItem = orderRepository.getCounterItens(listItemBySubject);
        Map<Author, Integer> authorCountMap = new ConcurrentHashMap<>();
        listCounterItem.stream()
                .parallel()
                .forEach(item -> {
                    Book bookItem = bookRepository.getBookById(item.getItem().getId());
                    Author author = bookItem.getAuthor();
                    authorCountMap.compute(author,
                            (k, v) -> (v == null) ? item.getCount() : v + item.getCount());
                });
        List<CounterAuthor> topAutores = authorCountMap.entrySet().stream()
                .map(entry -> new CounterAuthor(entry.getKey(), entry.getValue()))
                .sorted((a1, a2) -> Integer.compare(a2.getCount(), a1.getCount()))
                .limit(top)
                .collect(Collectors.toList());
        return topAutores;
    }

}
