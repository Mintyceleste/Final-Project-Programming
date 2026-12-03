import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {

    @Test
    void testIsPostalCodeValid_valid() {
        String postalCode = "L7O3Q6";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsPostalCodeValid_risky() {
        String postalCode = null;
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(postalCode);
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_valid() {
        Address address = new Address(67, "Maple Ridge", "Ottawa", Address.Province.ON, "A1B2C3");
        String postalCode = "K7L3N6";
        address.setPostalCode(postalCode);
        String expected = "K7L3N6";
        String result = address.getPostalCode();
        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetPostalCode_risky() {
        Address address = new Address(67, "Maple Ridge", "Ottawa", Address.Province.ON, "A1B2C3");
        String postalCode = "123456";
        address.setPostalCode(postalCode);
        String expected = "A1B2C3";
        String result = address.getPostalCode();
        Assertions.assertEquals(expected, result);
    }
}
