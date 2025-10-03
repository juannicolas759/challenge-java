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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class SignInUseCaseTest {

    @Mock
    private UserQueryRepository userQueryGateway;

    @Mock
    private SessionRepository sessionRepositoryGateway;

    @InjectMocks
    private SignInUseCase signInUseCase;

    private User user;
    private Password password;
    private Command<User, ContextData> command;
    private ContextData context;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        password = new Password("secret123");
        user = new User(new Email("test@email.com"), password, "name");
        context = new ContextData(UUID.randomUUID().toString(),UUID.randomUUID().toString()); // Ajusta según tu implementación
        command = new Command<>(user, context);
    }

    @Test
    void shouldSignInSuccessfully() {
        Session session = new Session(SessionID.generate(), user.getEmail());

        when(userQueryGateway.findByEmail(any(Query.class))).thenReturn(Mono.just(user));
        when(sessionRepositoryGateway.save(any(Command.class))).thenReturn(Mono.just(session));

        StepVerifier.create(signInUseCase.execute(command))
                .expectNextMatches(s -> s.getEmail().equals(user.getEmail()))
                .verifyComplete();
    }

    @Test
    void shouldFailWhenUserNotFound() {
        when(userQueryGateway.findByEmail(any(Query.class))).thenReturn(Mono.empty());

        StepVerifier.create(signInUseCase.execute(command))
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.USER_NOT_FOUND))
                .verify();
    }

    @Test
    void shouldFailWhenInvalidPassword() {
        User userWithDifferentPassword = new User(user.getEmail(), new Password("otherPass"),"name");
        when(userQueryGateway.findByEmail(any(Query.class))).thenReturn(Mono.just(userWithDifferentPassword));

        StepVerifier.create(signInUseCase.execute(command))
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.INVALID_CREDENTIALS))
                .verify();
    }

    @Test
    void shouldFailWhenSessionSaveFails() {
        when(userQueryGateway.findByEmail(any(Query.class))).thenReturn(Mono.just(user));
        when(sessionRepositoryGateway.save(any(Command.class))).thenReturn(Mono.error(new RuntimeException("DB error")));

        StepVerifier.create(signInUseCase.execute(command))
                .expectErrorMatches(throwable -> throwable instanceof RuntimeException &&
                        throwable.getMessage().equals("DB error"))
                .verify();
    }

}