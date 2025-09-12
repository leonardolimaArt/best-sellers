package esoft.com.repository;

import esoft.com.model.Country;
import java.util.Random;

/**
 * <img src="./doc-files/CountryRepository.png" alt="CountryRepository">
 * @author esoft
 */
public interface CountryRepository {

    Country createCountry(String name, String currency, double exchange);

    Country getACountryAnyCountry(Random random);

    Country getCountryById(int cId);

    Country getCountryByName(String countryName);
    
    int getCountCountries();
    
    Country alwaysGetCountry(String name);

}
