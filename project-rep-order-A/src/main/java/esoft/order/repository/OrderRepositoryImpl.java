package esoft.order.repository;

import esoft.com.model.Country;
import esoft.abs.model.Item;

import esoft.com.model.ShipType;
import esoft.order.model.CCTransaction;
import esoft.order.model.Cart;
import esoft.order.model.CreditCard;
import esoft.order.model.Customer;
import esoft.order.model.Order;
import esoft.order.model.OrderLine;
import esoft.order.model.OrderState;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import esoft.com.model.Address;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import esoft.abs.model.Product;

/**
 * OrderRepositoryImpl class implements the OrderRepository interface and
 * provides methods for managing orders. It utilizes data structures to store
 * and retrieve order information and relies on the BookRepository interface for
 * book-related functionality.
 * <img src="./doc-files/OrderRepositoryImpl.png" alt="OrderRepositoryImpl">
 *
 * @author esoft
 */
public final class OrderRepositoryImpl implements OrderRepository {

    private static OrderRepository instance;

    private final List<Order> ordersById;
    private final LinkedList<Order> ordersByCreation;

    /**
     * Singleton Pattern: The class implements a singleton pattern to ensure
     * that only one instance of OrderRepositoryImpl is created. The instance
     * variable holds the singleton instance, and the getInstance() method
     * returns that instance.
     *
     * @return
     */
    public synchronized static OrderRepository getInstance() {
        if (instance == null) {
            instance = new OrderRepositoryImpl();
        }
        return instance;
    }

    private OrderRepositoryImpl() {
        this(new ArrayList<>(), new LinkedList<>());
    }

    OrderRepositoryImpl(List<Order> ordersById, LinkedList<Order> ordersByCreation
    ) {
        this.ordersById = ordersById;
        this.ordersByCreation = ordersByCreation;
    }

    /**
     * Order Confirmation: The confirmBuy(...) method confirms a buy order for a
     * customer. It performs various operations, such as updating the stock
     * quantities for the items in the cart, and creates a new order with the
     * provided details. The created order is then returned.
     *
     * @param customer
     * @param discount
     * @param cart
     * @param comment
     * @param ccType
     * @param ccNumber
     * @param ccName
     * @param ccExpiry
     * @param ccCountry
     * @param shipping
     * @param shippingDate
     * @param billingAddress
     * @param shippingAddress
     * @param now
     * @return
     */
    @Override
    public synchronized Order confirmBuy(Customer customer, double discount, Cart cart,
            String comment, CreditCard ccType, long ccNumber, String ccName,
            Date ccExpiry, Country ccCountry, ShipType shipping, Date shippingDate,
            Address billingAddress, Address shippingAddress, long now) {

        CCTransaction ccTransact = new CCTransaction(ccType, ccNumber, ccName,
                ccExpiry, "", cart.total(customer.getDiscount()),
                new Date(now), shippingAddress.getCountry());
        return createOrder(customer, new Date(now), cart, comment, shipping,
                shippingDate, OrderState.NEW, customer.getAddress(),
                shippingAddress, ccTransact);
    }

    @Override
    public List<OrderLine> getOrderLineByIdOrder(int idOrder) {
        return this.ordersById.stream().filter(o -> o.getId() == idOrder).flatMap(o -> o.getLines().stream()).collect(Collectors.toList());
    }

    @Override
    public int getCountOrders() {
        return this.ordersById.size();
    }

    @Override
    public int getCountOrderLines() {
        return this.ordersById.stream().filter(o -> o.getLines() != null).mapToInt(o -> o.getLines().size()).sum();
    }

    @Override
    public List<Order> getOrdersByStatus(OrderState state) {
        return this.ordersById.stream().filter(o -> o.getStatus() == state).collect(Collectors.toList());
    }

    @Override
    public Order updateOrder(Order order) {
        return order;
    }

    @Override
    public synchronized Order createOrder(Customer customer, Date date, Cart cart,
            String comment, ShipType shipType, Date shipDate,
            OrderState status, Address billingAddress, Address shippingAddress,
            CCTransaction cc) {
        int id = ordersById.size();
        Order order = new Order(
                id, customer, date, cart, comment, shipType,
                shipDate, status,
                billingAddress,
                shippingAddress, cc);
        ordersById.add(order);
        ordersByCreation.addFirst(order);
        cart.clear();
        return order;
    }

    @Override
    public Order getOrderById(int id) {
        return this.ordersById.get(id);
    }

    @Override
    public List<CounterItem> getCounterItens(List<Item> list) {
        Map<Item, Integer> itemCounts = new ConcurrentHashMap<>();

        for (Item item : list) {
            itemCounts.put(item, 0);
        }

        List<Order> sales = ordersById.stream()
                .filter(o -> o.getStatus() == OrderState.PAID_OUT
                        || o.getStatus() == OrderState.SHIPPED
                        || o.getStatus() == OrderState.DELIVERED)
                .collect(Collectors.toList());

        for (Order sale : sales) {
            for (OrderLine line : sale.getLines()) {
                Item item = line.getProduct().getItem();
                if (itemCounts.containsKey(item)) {
                    itemCounts.compute(item, (k, v) -> v + line.getQty());
                }
            }
        }

        return itemCounts.entrySet().stream()
                .map(entry -> new CounterItem(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> getOrderByCustomerIdAndStatus(int customerId, OrderState status) {
        return ordersById.stream().filter(o -> o.getCustomer().getId() == customerId)
                .filter(o -> o.getStatus().equals(status))
                .sorted((o1, o2) -> Integer.compare(o2.getId(), o1.getId()))
                .collect(Collectors.toList());
    }
}
