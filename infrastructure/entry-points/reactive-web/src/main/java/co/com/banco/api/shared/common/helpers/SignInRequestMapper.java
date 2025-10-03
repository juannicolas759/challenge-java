package co.com.banco.api.shared.common.helpers;

import co.com.banco.api.authentication.signin.domain.SignInRequest;
import co.com.banco.api.authentication.signin.domain.SignInResponse;
import co.com.banco.model.authentication.signin.model.Session;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.common.value.Email;
import co.com.banco.model.shared.common.value.Password;
import org.springframework.stereotype.Component;

@Component
public class SignInRequestMapper {

    public User toDomain(SignInRequest request) {
        return User.builder()
                .email(new Email(request.getEmail()))
                .password(new Password(request.getPassword()))
                .build();
    }

    public SignInResponse toResponse(Session session){
        return  SignInResponse.builder().sessionId(session.getSessionId().value()).build();
    }
}
