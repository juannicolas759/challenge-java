package co.com.banco.api.shared.common.helpers;

import co.com.banco.api.authentication.signup.domain.SignUpRequest;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.common.value.Email;
import co.com.banco.model.shared.common.value.Password;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import org.springframework.stereotype.Component;

@Component
public class SignUpRequestMapper {

    public User toDomain(SignUpRequest request) {
        try {
            Email email = new Email(request.getEmail());
            Password password = new Password(request.getPassword());

            return new User(email, password.validate(), request.getName());

        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(
                    ConstantBusinessException.USER_NOT_FOUND,
                    e.getMessage()
            );
        }
    }
}
