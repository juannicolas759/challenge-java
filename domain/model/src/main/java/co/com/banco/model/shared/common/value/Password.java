package co.com.banco.model.shared.common.value;

import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import lombok.Getter;

@Getter
public class Password {
    private final String value;


    public Password (String password) {
        this.value = password;
    }

    public Password validate() {
        String password = value;
        if (password == null || password.isBlank()) {
            throw new BusinessException(ConstantBusinessException.MALFORMED_REQUEST);
        }
        if (password.length() < 8) {
            throw new BusinessException(ConstantBusinessException.WEAK_PASSWORD);
        }

        return this;
    }

    public String getValue() {
        return value;
    }


    public boolean matches(String otherPlain) {
        return this.value.equals(otherPlain);
    }

    public boolean matches(Password other) {
        return this.value.equals(other.value);
    }

}