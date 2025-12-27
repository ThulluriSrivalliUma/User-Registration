import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidLastNameTest {

    @Test
    void checkName() {
        ValidLastName name=new ValidLastName();
        assertTrue(name.checkName("Thulluri"),"Valid Last Name.") ;
        assertFalse(name.checkName("T"),"Invalid Last Name.") ;
    }
}