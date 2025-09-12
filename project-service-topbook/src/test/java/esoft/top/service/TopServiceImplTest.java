package esoft.top.service;

import esoft.abs.model.Item;
import esoft.abs.model.Product;
import esoft.book.model.Author;
import esoft.book.model.Backing;
import esoft.book.model.Subject;
import esoft.book.repository.BookRepository;
import esoft.book.repository.BookRepositoryImpl;
import esoft.com.model.Address;
import esoft.com.model.Country;
import esoft.com.model.ShipType;
import esoft.order.model.CCTransaction;
import esoft.order.model.Cart;
import esoft.order.model.CreditCard;
import esoft.order.model.Customer;
import esoft.order.model.Order;
import esoft.order.model.OrderState;
import esoft.order.repository.OrderRepository;
import esoft.order.repository.OrderRepositoryImpl;
import java.lang.reflect.Method;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

import java.util.Date;
import java.util.List;
import org.junit.After;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 *
 * @author
 */
public class TopServiceImplTest {

    private static TopServiceImpl topService;

    @BeforeClass
    public static void setUpClass() {
        try {
            // Get the TopService class
            Class<?> topServiceClass = TopService.class;

            // Find the method by name and parameter types
            Method method = topServiceClass.getMethod("getTopAuthorBySubject", Subject.class, int.class);

            // Get the return type of the method
            Type returnType = method.getGenericReturnType();

            // Check if the return type is a ParameterizedType (which List<TopService.CounterAuthor> is)
            if (returnType instanceof ParameterizedType) {
                ParameterizedType paramType = (ParameterizedType) returnType;

                // Check if the raw type is List
                if (paramType.getRawType() == List.class) {
                    // Get the actual type arguments (e.g., TopService.CounterBook)
                    Type[] typeArgs = paramType.getActualTypeArguments();

                    // Check if the first type argument is TopService.CounterAuthor
                    if (typeArgs[0] == TopService.CounterAuthor.class) {
                        System.out.println("The return type is a List<TopService.CounterAuthor>");
                        setups();
                        topService = new TopServiceImpl(OrderRepositoryImpl.getInstance(), BookRepositoryImpl.getInstance());
                        
                    } else {
                        System.out.println("The return type is not List<TopService.CounterAuthor>");
                    }
                } else {
                    System.out.println("The return type is not a List");
                }
            } else {
                System.out.println("The return type is not parameterized");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    
    public static void setups() {
        setupBook();
        setupOrder();
    }

    private static void setupBook() {
        BookRepository bookRepository = BookRepositoryImpl.getInstance();
        String fname = "John";
        String mname = "F.";
        String lname = "Doe";
        Date birthdate = new Date(0);
        String bio = "John F. Doe is a fictional character.";

        Author author = new Author(fname, mname, lname, birthdate, bio);
        Date pubDate = new Date(0);
        Date avail = new Date(0);
        // para cada assunto criar 100 livros
        for (int i = 0; i < Subject.values().length; i++) {
            Subject subject = Subject.values()[i];
            for (int j = 0; j < 100; j++) {
                bookRepository.createBook("Item " + j, pubDate, "Example Publisher",
                        subject, "Example Description", "thumbnail.jpg",
                        "image.jpg", 9.99, avail, "1234567890", 200, Backing.PAPERBACK,
                        "20x30cm", author);
            }

        }
    }

    public static void setupOrder() {
        OrderRepository orderRepository = OrderRepositoryImpl.getInstance();
        Country country = new Country(1, "USA", "DOL", 1.0);
        Address address = new Address(1, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        Customer customer = new Customer(1, "jdoe", "password", "John", "Doe", "555-1234", "jdoe@example.com",
                new Date(2022, 1, 1), new Date(2022, 2, 1), null, null, 1.0, 0.0, 0.0,
                new Date(2000, 1, 1), "data", address);
        CCTransaction cc = createCCTransaction();  // Transação de cartão fictícia
        Date date = new Date();  // Data fictícia
        String comment = "Test order";
        ShipType shipType = ShipType.AIR;  // Tipo de envio fictício
        Date shipDate = new Date();  // Data de envio fictícia
        OrderState status = OrderState.DELIVERED;  // Estado do pedido fictício
        Address billingAddress = new Address(2, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        Address shippingAddress = new Address(2, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        // Criar a Order usando o método createOrder
        int id = 0;
        int[] idItens = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] qtyItens = new int[]{10, 20, 30, 40, 50, 60, 70, 80, 90};

        for (int i = 0; i < idItens.length; i++) {
            int idItem = idItens[i];
            Item item = BookRepositoryImpl.getInstance().getBookById(idItem);
            Product product = new StaticProduct(id, item, 5.0);
            for (int j = 0; j < qtyItens[i]; j++) {
                Cart cart = new Cart(id++, new Date(0));  // Carrinho fictício
                int cartQty = 1;
                cart.changeLine(product, cartQty, 1.0);
                Order order = orderRepository.createOrder(customer, date, cart, comment, shipType, shipDate, status, billingAddress, shippingAddress, cc);
            }
        }
    }

    private static CCTransaction createCCTransaction() {
        CreditCard type = CreditCard.VISA;
        long num = 1234567890123456L;
        String name = "John Doe";
        Date expire = new Date(0);
        String authId = "12345";
        double amount = 100.0;
        Date date1 = new Date(0);
        Country country2 = new Country(2, "France", "EUR", 1.0);
        CCTransaction cc = new CCTransaction(type, num, name, expire, authId, amount, date1, country2);
        return cc;
    }

    public static class StaticProduct implements Product {

        private final int id;
        private final Item item;
        private final double cost;

        public StaticProduct(int id, Item item, double cost) {
            this.id = id;
            this.item = item;
            this.cost = cost;
        }

        @Override
        public int getId() {
            return id;
        }

        @Override
        public double getCost() {
            return 5.0;
        }

        @Override
        public Item getItem() {
            return item;
        }

        @Override
        public int getQuantityOnHand() {
            return 10;
        }

        @Override
        public int getIdStock() {
            return 5;
        }
    }

    @After
    public void tearDown() {
    }

    /**
     * Test of getTopBookBySubject method, of class TopServiceImpl.
     */
    @Test
    public void testCheckThatTheReturnedListIsNotNull() {
        List<? extends TopService.Counter<? extends Item>> topBooks = topService.getTopBookBySubject(Subject.values()[0], 5);
        // Check that the returned list is not null
        assertNotNull("The return should be an list not null", topBooks);
    }

    @Test
    public void testCheckThatTheReturnTypeIsAnInstanceOfList() {
        List<? extends TopService.Counter<? extends Item>> topBooks = topService.getTopBookBySubject(Subject.values()[0], 5);
        assertNotNull("The return should be an list not null", topBooks);
        // Check that the return type is an instance of List
        assertTrue("The return should be an instance of List", topBooks instanceof List);
    }

    @Test
    public void testCheckThatTheListContainsElements() {
        List<? extends TopService.Counter<? extends Item>> topBooks = topService.getTopBookBySubject(Subject.values()[0], 5);
        assertNotNull("The return should be an list not null", topBooks);
        // Check that the list contains elements
        assertFalse("The return should be an list not empty", topBooks.isEmpty());
    }

    @Test
    public void testCheckThatAllElementsInTheListAreOfTypeCounterBook() {
        List<? extends TopService.Counter<? extends Item>> topBooks = topService.getTopBookBySubject(Subject.values()[0], 5);
        // Check that all elements in the list are of type TopService.CounterBook
        assertNotNull("The return should be an list not null", topBooks);
        for (Object counterBook : topBooks) {
            assertTrue("All elements should be of type TopService.CounterBook", counterBook.getClass().getName().endsWith("CounterBook"));
        }
    }

    @Test
    public void testGetTopBookBySubject() {
        List<? extends TopService.Counter<? extends Item>> topBooks = topService.getTopBookBySubject(Subject.values()[0], 5);
        assertNotNull("The return should be an list not null", topBooks);
        assertEquals(5, topBooks.size());
        assertEquals(90, topBooks.get(0).getCount());
        assertEquals(9, topBooks.get(0).getE().getId());
        assertEquals(50, topBooks.get(4).getCount());
        assertEquals(5, topBooks.get(4).getE().getId());

    }

    /**
     * Test of getTopAuthorBySubject method, of class TopServiceImpl.
     */
    @Test
    public void getTopAuthorBySubject() {
        List<? extends TopService.Counter> topAuthors = topService.getTopAuthorBySubject(Subject.values()[0], 5);
        assertNotNull("The return should be an list not null", topAuthors);
        assertEquals(1, topAuthors.size());
        assertEquals(450, topAuthors.get(0).getCount());

    }

    @Test
    public void getActiveCountThreadGetTopAuthorBySubjectANDGetTopBookBySubjectTest() {
       // assertTrue((threadsStartedGetTopAuthorBySubject + threadsStartedGetTopBookBySubject) != 0);
    }
    
}
