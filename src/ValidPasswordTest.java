import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidPasswordTest {

    @Test
    void checkPassword() {
        ValidPassword p=new ValidPassword();
        assertTrue(p.checkPassword("Srivalli@123"),"Valid Password.") ;
        assertFalse(p.checkPassword("srivalli#@1"),"Invalid Password.") ;
    }
}