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
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class SignUpUseCase {


    private final UserRepositoryGateway userRepositoryGateway;
    private final UserQueryRepository userQueryGateway;

    public Mono<Void> execute(Command<User, ContextData> command) {
        User payload = command.payload();

        return verifyEmailNotExists(command)
                .flatMap(user -> userRepositoryGateway.save(
                        new Command<>(user, command.context())
                ));
    }

    private Mono<User> verifyEmailNotExists( Command<User, ContextData> command) {
        User user = command.payload();
        var query = new Query<>(command.payload().getEmail().getValue(), command.context());
        return userQueryGateway.existsByEmail(query)
                .flatMap(exists ->
                        exists ?
                        Mono.error(new BusinessException(
                        ConstantBusinessException.EMAIL_ALREADY_EXISTS,
                         command.context()))
                                : Mono.just(new User(user.getEmail(), user.getPassword(),
                                user.getName()))
                );
    }

}
