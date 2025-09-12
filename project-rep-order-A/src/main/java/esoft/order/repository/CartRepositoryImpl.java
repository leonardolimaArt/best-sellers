package esoft.order.repository;

import esoft.order.model.Cart;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import esoft.abs.model.Product;


/**
 * CartRepositoryImpl provides an implementation of the CartRepository interface for
 * managing shopping carts. The Singleton pattern is used to ensure that only
 * one instance of CartRepository exists, and the class provides methods for
 * retrieving carts by their IDs, creating new carts, and updating cart
 * contents.
 *  
 * <img src="./doc-files/CartRepositoryImpl.png" alt="CartRepositoryImpl">
 * @author esoft
 */
public final class CartRepositoryImpl implements CartRepository {

    private static CartRepository instance;

    private final List<Cart> cartsById;
    

    public synchronized static CartRepository getInstance() {
        if (instance == null) {
            instance = new CartRepositoryImpl();
        }
        return instance;
    }

    private CartRepositoryImpl() {
        this(new ArrayList<>());

    }

    private CartRepositoryImpl(List<Cart> cartsById) {
        this.cartsById = cartsById;
    
    }

    /**
     *
     * @param id
     * @return
     */
    @Override
    public Cart getCart(int id) {
        return cartsById.get(id);
    }

    /**
     *
     * @param now
     * @return
     */
    @Override
    public synchronized Cart createCart(long now) {
        int id = cartsById.size();
        Cart cart = new Cart(id, new Date(now));
        cartsById.add(cart);
        return cart;
    }

    /**
     * This method updates a cart based on the provided parameters. It retrieves
     * the cart with the given ID using the getCart() method. Increases the line
     * item quantity in the cart by 1 by calling the increaseLine() method on
     * the cart object. Finally, it sets the timestamp of the cart to the
     * provided timestamp.
     *
     * @return
     */
    @Override
    public Cart updateCart(int cId, Product item, long now) {
        Cart cart = getCart(cId);
        if (item != null) {
            cart.changeLine(item, 1);
        }
        cart.setTime(new Date(now));
        return cart;
    }

    /**
     * This method updates a cart based on the provided parameters. It retrieves
     * the cart with the given ID using the getCart() method. It then iterates
     * over the sIds and quantities lists, and for each entry, it calls the
     * changeLine() method on the cart object to update the line item quantity.
     * Finally, it sets the timestamp of the cart to the provided timestamp.
     *
     * @param cId
     * @param sIds
     * @param quantities
     * @param now
     * @return
     */
    @Override
    public Cart updateCart(int cId, List<Product> itens,
            List<Integer> quantities, long now) {
        Cart cart = getCart(cId);

        for (int i = 0; i < itens.size(); i++) {
            cart.changeLine(itens.get(i), quantities.get(i));
        }

        cart.setTime(new Date(now));

        return cart;
    }

}
