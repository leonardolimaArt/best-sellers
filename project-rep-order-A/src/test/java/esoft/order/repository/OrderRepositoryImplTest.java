package esoft.order.repository;

import esoft.abs.model.Item;
import esoft.abs.model.Product;
import esoft.com.model.Address;
import esoft.com.model.Country;
import esoft.com.model.ShipType;
import esoft.order.model.CCTransaction;
import esoft.order.model.Cart;
import esoft.order.model.CreditCard;
import esoft.order.model.Customer;
import esoft.order.model.Order;
import esoft.order.model.OrderState;
import java.util.Date;
import org.junit.BeforeClass;
import org.junit.Test;

public class OrderRepositoryImplTest {

    @BeforeClass
    public static void setUpClass() {
        OrderRepository orderRepository = OrderRepositoryImpl.getInstance();
        final Country country = new Country(1, "USA", "DOL", 1.0);
        final Address address = new Address(1, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        final Customer customer = new Customer(1, "jdoe", "password", "John", "Doe", "555-1234", "jdoe@example.com",
                new Date(2022, 1, 1), new Date(2022, 2, 1), null, null, 1.0, 0.0, 0.0,
                new Date(2000, 1, 1), "data", address);
        final CCTransaction cc = createCCTransaction();  // Transação de cartão fictícia
        final Date date = new Date();  // Data fictícia
        final String comment = "Test order";
        final ShipType shipType = ShipType.AIR;  // Tipo de envio fictício
        final Date shipDate = new Date();  // Data de envio fictícia
        final OrderState status = OrderState.DELIVERED;  // Estado do pedido fictício
        final Address billingAddress = new Address(2, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        final Address shippingAddress = new Address(2, "123 Main St", "", "Anytown", "CA", "12345", country, "", "", "");
        final int[] idItens = new int[]{1, 2, 3};
        final int[] qtyItens = new int[]{10, 20, 30};
        int id = 0;
        for (int i = 0; i < idItens.length; i++) {
            final int idItem = idItens[i];
            final Item item = new Item(idItem, "Item" + idItem);
            final Product product = new StaticProduct(id, item, 5.0);
            for (int j = 0; j < qtyItens[i]; j++) {
                final Cart cart = new Cart(id++, new Date(0));  // Carrinho fictício
                final int cartQty = 1;
                cart.changeLine(product, cartQty, 1.0);
                // Criar a Order usando o método createOrder
                final Order order = orderRepository.createOrder(customer, date, cart, comment, shipType, shipDate, status, billingAddress, shippingAddress, cc);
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

    @Test
    public void testGetCounterItens() {
//        OrderRepository orderRepository = OrderRepositoryImpl.getInstance();
//        // Criação de itens reais
//        Item item1 = new Item(1, "Item1");
//        Item item2 = new Item(2, "Item2");
//
//        // Lista de itens de entrada
//        List<Item> inputItems = Arrays.asList(item1, item2);
//
//        // Executar o método a ser testado
//        List<OrderRepository.CounterItem> result = orderRepository.getCounterItens(inputItems);
//        result.sort((a1, a2) -> Integer.compare(a1.getItem().getId(), a2.getItem().getId()));
//
//        // Verificações para garantir que o método retornou os itens corretos
//        assertNotNull(result);
//        assertEquals(2, result.size());
//        assertEquals(1, result.get(0).getItem().getId());
//        assertEquals(10, result.get(0).getCount());
//        assertEquals(2, result.get(1).getItem().getId());
//        assertEquals(20, result.get(1).getCount());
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

}
