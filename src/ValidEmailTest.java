import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidEmailTest {

    @Test
    void checkEmail() {
        ValidEmail email=new ValidEmail();
        assertTrue(email.checkEmail("abc@yahoo.com"),"Valid Email") ;
        assertFalse(email.checkEmail("abc"),"Invalid Email") ;
    }
}