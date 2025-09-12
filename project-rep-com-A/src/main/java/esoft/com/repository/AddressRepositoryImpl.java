package esoft.com.repository;

import esoft.com.model.Country;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import esoft.com.model.Address;

/**
 * AddressRepositoryImpl provides methods to retrieve addresses based on different
 * criteria, create new addresses, and ensure that only one instance of the
 * AddressRepository class is available (singleton pattern).
 *  <img src="./doc-files/AddressRepositoryImpl.png" alt="AddressRepositoryImpl">
 * @author esoft
 */
public final class AddressRepositoryImpl implements AddressRepository {

    private static AddressRepository instance;

    private final List<Address> addressById;
    private final Map<Address, Address> addressByAll;
    private final CountryRepository countryRepository;

    public synchronized static AddressRepository getInstance(CountryRepository countryRepository) {
        if (instance == null) {
            instance = new AddressRepositoryImpl(countryRepository);
        }
        return instance;
    }

    private AddressRepositoryImpl(CountryRepository countryRepository) {
        this(new ArrayList<Address>(), new HashMap<Address, Address>(), countryRepository);
    }

    private AddressRepositoryImpl(List<Address> addressById, Map<Address, Address> addressByAll, CountryRepository countryRepository) {
        this.addressById = addressById;
        this.addressByAll = addressByAll;
        this.countryRepository = countryRepository;
    }

    @Override
    public Address alwaysGetAddress(String street1, String street2,
            String city, String state, String zip, String countryName,
            String latitude, String longitude, String buildingNumber) {
        Country country = countryRepository.alwaysGetCountry(countryName);
        Address key = new Address(0, street1, street2, city, state, zip, country,
                latitude, longitude, buildingNumber);
        Address address = addressByAll.get(key);
        if (address == null) {
            address = createAddress(street1, street2, city, state, zip,
                    country, latitude, longitude, buildingNumber);
        }
        return address;
    }

    @Override
    public Address getAnAddressAnyAddress(Random random) {
        return addressById.get(random.nextInt(addressById.size()));
    }
    
    @Override
    public Optional<Address> getAnyAddressByCountry(Country country) {
        return addressById.stream().filter(a -> a.getCountry().equals(country)).findAny();
    }

    @Override
    public synchronized Address createAddress(String street1, String street2,
            String city, String state, String zip, Country country,
            String latitude, String longitude, String buildingNumber) {
        int id = addressById.size();
        Address address = new Address(id, street1, street2, city, state, zip, country, latitude, longitude, buildingNumber);
        addressById.add(address);
        addressByAll.put(address, address);
        return address;
    }
    
    @Override
    public Address getAddressById(int id){
        return addressById.get(id);
    }

}
