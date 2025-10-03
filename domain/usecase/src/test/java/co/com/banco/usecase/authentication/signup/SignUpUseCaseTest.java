package co.com.banco.usecase.authentication.signup;

import co.com.banco.model.authentication.signup.gateways.UserQueryRepository;
import co.com.banco.model.authentication.signup.gateways.UserRepositoryGateway;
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
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SignUpUseCaseTest {

    @Mock
    private UserRepositoryGateway userRepositoryGateway;

    @Mock
    private UserQueryRepository userQueryGateway;

    private SignUpUseCase signUpUseCase;

    private ContextData contextData;

    @BeforeEach
    void setUp() {
        signUpUseCase = new SignUpUseCase(userRepositoryGateway, userQueryGateway);
        contextData = new ContextData(UUID.randomUUID().toString(),UUID.randomUUID().toString()); // Ajusta según tu implementación
    }

    @Test
    void signUpUserSuccess() {
        // Arrange
        Email validEmail = new Email("user@example.com");
        Password validPassword = new Password("StrongP@ss123");
        User user = new User(validEmail, validPassword, "John Doe");
        Command<User, ContextData> command = new Command<>(user, contextData);

        when(userQueryGateway.existsByEmail(any(Query.class)))
                .thenReturn(Mono.just(false));
        when(userRepositoryGateway.save(any(Command.class)))
                .thenReturn(Mono.empty());

        // Act & Assert
        StepVerifier.create(signUpUseCase.execute(command))
                .verifyComplete();

        verify(userQueryGateway, times(1)).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, times(1)).save(any(Command.class));
    }

    @Test
    void emailAlreadyExists() {
        // Arrange
        Email duplicateEmail = new Email("existing@example.com");
        Password validPassword = new Password("StrongP@ss123");
        User user = new User(duplicateEmail, validPassword, "Jane Doe");
        Command<User, ContextData> command = new Command<>(user, contextData);

        when(userQueryGateway.existsByEmail(any(Query.class)))
                .thenReturn(Mono.just(true));

        StepVerifier.create(signUpUseCase.execute(command))
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.EMAIL_ALREADY_EXISTS)
                )
                .verify();

        verify(userQueryGateway, times(1)).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, never()).save(any(Command.class));
    }

    @Test
    void whenEmailIsInvalid() {
        // Arrange
        String invalidEmail = "invalid-email";

        // Act & Assert
        StepVerifier.create(
                        Mono.fromCallable(() -> new Email(invalidEmail))
                )
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.INVALID_EMAIL_FORMAT)
                )
                .verify();

        verify(userQueryGateway, never()).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, never()).save(any(Command.class));
    }

    @Test
    void whenPasswordIsWeak() {

        // Arrange
        String weakPassword = "123";

        // Act & Assert
        StepVerifier.create(
                        Mono.fromCallable(() -> new Password(weakPassword).validate())
                )
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.WEAK_PASSWORD)
                )
                .verify();

        verify(userQueryGateway, never()).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, never()).save(any(Command.class));
//        // given
//        Password weakPassword = new Password("123"); // menos de 8 chars
//        User user = new User(new Email("test@test.com"), weakPassword, "Test User");
//        Command<User, ContextData> command = new Command<>(user, contextData);
//
//        // when
//        Mono<Void> result = signUpUseCase.execute(command);
//
//        // then
//        StepVerifier.create(result)
//                .expectErrorMatches(throwable ->
//                        throwable instanceof BusinessException &&
//                                ((BusinessException) throwable).getConstantBusinessException().equals(ConstantBusinessException.WEAK_PASSWORD)
//                )
//                .verify();
//
//        // además aseguramos que no se intentó guardar nada
//        verify(userRepositoryGateway, never()).save(any());
    }

    @Test
    void whenEmailIsEmpty() {
        // Arrange
        String emptyEmail = "";

        // Act & Assert
        StepVerifier.create(
                        Mono.fromCallable(() -> new Email(emptyEmail))
                )
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.MALFORMED_REQUEST)
                )
                .verify();
    }

    @Test
    void whenPasswordIsEmpty() {
        // Arrange
        String emptyPassword = "";

        // Act & Assert
        StepVerifier.create(
                        Mono.fromCallable(() -> new Password(emptyPassword).validate())
                )
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException &&
                                ((BusinessException) throwable).getConstantBusinessException()
                                        .equals(ConstantBusinessException.MALFORMED_REQUEST)
                )
                .verify();
    }

    @Test
    void shouldPropagateError_whenRepositoryFails() {
        // Arrange
        Email validEmail = new Email("user@example.com");
        Password validPassword = new Password("StrongP@ss123");
        User user = new User(validEmail, validPassword, "John Doe");
        Command<User, ContextData> command = new Command<>(user, contextData);

        when(userQueryGateway.existsByEmail(any(Query.class)))
                .thenReturn(Mono.just(false));
        when(userRepositoryGateway.save(any(Command.class)))
                .thenReturn(Mono.error(new RuntimeException("Database error")));

        // Act & Assert
        StepVerifier.create(signUpUseCase.execute(command))
                .expectErrorMatches(throwable ->
                        throwable instanceof RuntimeException &&
                                throwable.getMessage().equals("Database error")
                )
                .verify();

        verify(userQueryGateway, times(1)).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, times(1)).save(any(Command.class));
    }

    @Test
    void shouldPropagateError_whenQueryRepositoryFails() {
        // Arrange
        Email validEmail = new Email("user@example.com");
        Password validPassword = new Password("StrongP@ss123");
        User user = new User(validEmail, validPassword, "John Doe");
        Command<User, ContextData> command = new Command<>(user, contextData);

        when(userQueryGateway.existsByEmail(any(Query.class)))
                .thenReturn(Mono.error(new RuntimeException("Query failed")));

        // Act & Assert
        StepVerifier.create(signUpUseCase.execute(command))
                .expectErrorMatches(throwable ->
                        throwable instanceof RuntimeException &&
                                throwable.getMessage().equals("Query failed")
                )
                .verify();

        verify(userQueryGateway, times(1)).existsByEmail(any(Query.class));
        verify(userRepositoryGateway, never()).save(any(Command.class));
    }

}