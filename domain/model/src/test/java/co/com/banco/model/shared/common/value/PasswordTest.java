package co.com.banco.model.shared.common.value;

import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {


    @Test
    void shouldValidateStrongPassword() {
        Password password = new Password("strongPass123");
        Password validated = password.validate();

        assertNotNull(validated);
        assertEquals(password, validated);
    }

    @Test
    void shouldThrowWhenPasswordIsNull() {
        Password password = new Password(null);

        BusinessException exception = assertThrows(
                BusinessException.class,
                password::validate
        );

        assertEquals(ConstantBusinessException.MALFORMED_REQUEST, exception.getConstantBusinessException());
    }

    @Test
    void shouldThrowWhenPasswordIsBlank() {
        Password password = new Password("   ");

        BusinessException exception = assertThrows(
                BusinessException.class,
                password::validate
        );

        assertEquals(ConstantBusinessException.MALFORMED_REQUEST, exception.getConstantBusinessException());
    }

    @Test
    void shouldThrowWhenPasswordIsTooShort() {
        Password password = new Password("12345");

        BusinessException exception = assertThrows(
                BusinessException.class,
                password::validate
        );

        assertEquals(ConstantBusinessException.WEAK_PASSWORD, exception.getConstantBusinessException());
    }

    @Test
    void shouldMatchWithStringValue() {
        Password password = new Password("secret123");

        assertTrue(password.matches("secret123"));
        assertFalse(password.matches("wrongPass"));
    }

    @Test
    void shouldMatchWithAnotherPasswordObject() {
        Password password1 = new Password("secret123");
        Password password2 = new Password("secret123");
        Password password3 = new Password("otherPass");

        assertTrue(password1.matches(password2));
        assertFalse(password1.matches(password3));
    }

}