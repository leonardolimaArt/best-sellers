package esoft.order.repository;

import esoft.order.model.Cart;

import java.util.List;
import esoft.abs.model.Product;

/**
 * <img src="./doc-files/CartRepository.png" alt="CartRepository">
 * @author esoft
 */
public interface CartRepository {

    Cart createCart(long now);
    
    Cart getCart(int id);

    Cart updateCart(int cId, List<Product> bIds, List<Integer> quantities, long now);
    
    Cart updateCart(int cId, Product bId, long now);

    
}
