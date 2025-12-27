import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidEmailTest {

    @ParameterizedTest
    @ValueSource(strings = {"abc@yahoo.com","abc.xyz@bl.co.in","abc+100@gmail.com","abc.100@abc.com.au","abc@1.com","abc@gmail.com.com","abc+100@gmail.com"})
    void checkEmail(String email) {
        ValidEmail vEmail =new ValidEmail();
        assertTrue(vEmail.checkEmail(email),"Valid Email") ;
    }
    @ParameterizedTest
    @ValueSource(strings = {"abc@.com.my","abc123@gmail.a","abc123@.com.com",".abc@abc.com","abc()*@gmail.com","abc..2002@gmail.com","abc.@gmail.com","abc@abc@gmail.com"})
    void checkInvalidEmail(String email) {
        ValidEmail vemail =new ValidEmail();
        assertFalse(vemail.checkEmail(email),"Inalid Email") ;
    }
}