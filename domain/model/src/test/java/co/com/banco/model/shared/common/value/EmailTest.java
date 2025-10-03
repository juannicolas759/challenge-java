package co.com.banco.model.shared.common.value;

import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    @Test
    void shouldCreateValidEmail() {
        Email email = new Email("test@example.com");

        assertNotNull(email);
        assertEquals("test@example.com", email.getValue());
    }

    @Test
    void shouldThrowWhenEmailIsNull() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> new Email(null)
        );

        assertEquals(ConstantBusinessException.MALFORMED_REQUEST, exception.getConstantBusinessException());
    }

    @Test
    void shouldThrowWhenEmailIsBlank() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> new Email("   ")
        );

        assertEquals(ConstantBusinessException.MALFORMED_REQUEST, exception.getConstantBusinessException());
    }

    @Test
    void whenEmailMissingAtSymbol() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> new Email("invalidEmail.com")
        );

        assertEquals(ConstantBusinessException.INVALID_EMAIL_FORMAT, exception.getConstantBusinessException());
    }

    @Test
    void whenEmailMissingDomain() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> new Email("user@")
        );

        assertEquals(ConstantBusinessException.INVALID_EMAIL_FORMAT, exception.getConstantBusinessException());
    }

    @Test
    void whenEmailMissingLocalPart() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> new Email("@domain.com")
        );

        assertEquals(ConstantBusinessException.INVALID_EMAIL_FORMAT, exception.getConstantBusinessException());
    }

    @Test
    void shouldBeEqualWhenSameValue() {
        Email email1 = new Email("test@example.com");
        Email email2 = new Email("test@example.com");

        assertEquals(email1, email2);
        assertEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenDifferentValue() {
        Email email1 = new Email("test@example.com");
        Email email2 = new Email("other@example.com");

        assertNotEquals(email1, email2);
    }

}