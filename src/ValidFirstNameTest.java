import static org.junit.jupiter.api.Assertions.*;

class ValidFirstNameTest {

    @org.junit.jupiter.api.Test
    void checkName() {
        ValidFirstName name=new ValidFirstName();
        assertTrue(name.checkName("Srivalli"),"Valid First Name.") ;
        assertFalse(name.checkName("srivalli"),"Invalid First Name.") ;
    }
}