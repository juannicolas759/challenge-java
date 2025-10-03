package co.com.banco.model.authentication.signup.gateways;

import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import reactor.core.publisher.Mono;

public interface UserRepositoryGateway {

    Mono<Void> save(Command<User, ContextData> command);

}
