package co.com.banco.inmemory.authentication.signup.application;

import co.com.banco.inmemory.shared.common.infra.config.InMemoryUserStore;
import co.com.banco.model.authentication.signup.gateways.UserQueryRepository;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.cqrs.Query;
import reactor.core.publisher.Mono;


public class UserQueryRepositoryAdapter implements UserQueryRepository {

    private final InMemoryUserStore store;

    public UserQueryRepositoryAdapter(InMemoryUserStore store) {
        this.store = store;
    }


    @Override
    public Mono<User> findByEmail(Query<String, ContextData> query) {
        String email = query.payload();
        return Mono.justOrEmpty(store.findByEmail(email));
    }

    @Override
    public Mono<Boolean> existsByEmail(Query<String, ContextData> query) {
        String email = query.payload();
        return Mono.just(store.exists(email));
    }
}
