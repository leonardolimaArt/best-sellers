package esoft.order.repository;

import esoft.order.model.Customer;
import java.io.Serializable;
import java.util.Date;
import java.util.Optional;
import java.util.Random;
import esoft.com.model.Address;

/**
 * <img src="./doc-files/CustomerRepository.png" alt="CustomerRepository">
 * @author esoft
 */
public interface CustomerRepository extends Serializable {

     Customer createCustomer(String fname, String lname, String street1, String street2, String city, String state, String zip, String countryName, String latitude, String longitude, String buildingNumber, String phone, String email, double discount, Date birthdate, String data, long now);

    Customer createCustomer(String fname, String lname, Address address, String phone, String email, Date since, Date lastVisit, Date login, Date expiration, double discount, Date birthdate, String data);

    Customer getACustomerAnyCustomer(Random random);

    Customer getCustomer(int cId);

    Optional<Customer> getCustomer(String username);
    
}
