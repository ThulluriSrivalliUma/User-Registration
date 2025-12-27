import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidPhoneNumberTest {

    @Test
    void checkPhoneNumber() {
        ValidPhoneNumber pNumber =new ValidPhoneNumber();
        assertTrue(pNumber.checkPhoneNumber("91 9874563210"),"Valid Phone Number.") ;
        assertFalse(pNumber.checkPhoneNumber("91 98523601"),"Invalid Phone Number.") ;
    }
}