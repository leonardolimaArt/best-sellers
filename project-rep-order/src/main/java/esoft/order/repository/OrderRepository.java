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
import java.util.Date;
import java.util.List;
import esoft.com.model.Address;

/**
 * <img src="./doc-files/OrderRepository.png" alt="OrderRepository">
 * @author esoft
 */
public interface OrderRepository {

    
    public static class CounterItem {

        /**
         *
         */
        public final Item item;
        public int count;

        public CounterItem(Item item, int count) {
            this.item = item;
            this.count = count;
        }

        public Item getItem() {
            return item;
        }

        public int getCount() {
            return count;
        }
        
        

       
    }

    Order createOrder(Customer customer, Date date, Cart cart, String comment, ShipType shipType, Date shipDate, OrderState status, Address billingAddress, Address shippingAddress, CCTransaction cc);

    Order getOrderById(int id);

    Order confirmBuy(Customer customer, double discount, Cart cart,
            String comment, CreditCard ccType, long ccNumber, String ccName,
            Date ccExpiry, Country ccCountry, ShipType shipping, Date shippingDate,
            Address billingAddress, Address shippingAddress, long now);

    List<OrderLine> getOrderLineByIdOrder(int idOrder);

    int getCountOrders();
    
    int getCountOrderLines();

    List<? extends Order> getOrdersByStatus(OrderState state);

    Order updateOrder(Order order);

    List<CounterItem> getCounterItens(List<Item> list);
    
    List<Order> getOrderByCustomerIdAndStatus(int customerId, OrderState status);
}
