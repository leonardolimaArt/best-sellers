package esoft.com.repository;

import esoft.com.model.Country;
import java.util.Optional;
import java.util.Random;
import esoft.com.model.Address;

/**
 * <img src="./doc-files/AddressRepository.png" alt="AddressRepository">
 * @author esoft
 */
public interface AddressRepository {

    Address alwaysGetAddress(String street1, String street2, String city, String state, String zip, String countryName, String latitude, String longitude, String buildingNumber);

    Address createAddress(String street1, String street2, String city, String state, String zip, Country country, String latitude, String longitude, String buildingNumber);

    Address getAnAddressAnyAddress(Random random);
    
    Optional<Address> getAnyAddressByCountry(Country country);
    
    Address getAddressById(int id);

}
