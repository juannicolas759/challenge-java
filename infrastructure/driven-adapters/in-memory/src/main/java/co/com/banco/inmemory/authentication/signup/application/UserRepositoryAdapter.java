package co.com.banco.inmemory.authentication.signup.application;

import co.com.banco.inmemory.shared.common.infra.config.InMemoryUserStore;
import co.com.banco.model.authentication.signup.gateways.UserRepositoryGateway;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import reactor.core.publisher.Mono;


public class UserRepositoryAdapter implements UserRepositoryGateway {

    private final InMemoryUserStore store;

    public UserRepositoryAdapter(InMemoryUserStore store) {
        this.store = store;

    }

    @Override
    public Mono<Void> save(Command<User, ContextData> command) {
        User user = command.payload();
        return Mono.fromRunnable(() ->
                store.save(user)
        ).then();
    }

}
