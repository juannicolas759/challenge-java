package co.com.banco.usecase.authentication.signin;

import co.com.banco.model.authentication.signin.gateways.SessionRepository;
import co.com.banco.model.authentication.signin.model.Session;
import co.com.banco.model.authentication.signin.value.SessionID;
import co.com.banco.model.authentication.signup.gateways.UserQueryRepository;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.common.value.Email;
import co.com.banco.model.shared.common.value.Password;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.cqrs.Query;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SignInUseCase {


    private final UserQueryRepository userQueryGateway;
    private final SessionRepository sessionRepositoryGateway;

    public Mono<Session> execute(Command<User, ContextData> command) {
        User payload = command.payload();

        Password password = new Password(payload.getPassword().getValue());

        return findUserByEmail(new Query<>(command.payload(), command.context()))
                .flatMap(user -> validateCredentials(user, password))
                .flatMap(user -> createSession(user, command.context()));
    }

    private Mono<User> findUserByEmail( Query<User, ContextData> query) {
        return userQueryGateway.findByEmail(new Query<>(query.payload().getEmail().getValue(), query.context()))
                .switchIfEmpty(Mono.error(new BusinessException(
                        ConstantBusinessException.USER_NOT_FOUND,
                        query.context()
                )));
    }

    private Mono<User> validateCredentials(User user, Password inputPassword) {
        if (!user.getPassword().matches(inputPassword)) {
            return Mono.error(new BusinessException(
                    ConstantBusinessException.INVALID_CREDENTIALS
            ));
        }
        return Mono.just(user);
    }


    private Mono<Session> createSession(User user, ContextData context) {
        SessionID sessionId = SessionID.generate();

        Session session = new Session(
                sessionId,
                user.getEmail()
        );

        return sessionRepositoryGateway.save(new Command<>(session, context))
                .thenReturn(session);
    }
}
