package co.com.banco.model.shared.common.value;

import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;

import java.util.Objects;
import java.util.regex.Pattern;

public class Email {
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final String value;


    public Email(String email) {
        if (email == null || email.isBlank()) {
            throw new BusinessException(ConstantBusinessException.MALFORMED_REQUEST);
        }
        if (!EMAIL_REGEX.matcher(email).matches()) {
            throw new BusinessException(ConstantBusinessException.INVALID_EMAIL_FORMAT);
        }
        this.value = email;

    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email)) return false;
        Email email = (Email) o;
        return value.equals(email.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
