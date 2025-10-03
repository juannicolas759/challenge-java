package co.com.banco.model.authentication.signup.gateways;

import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.cqrs.Query;
import reactor.core.publisher.Mono;

public interface UserQueryRepository {

    Mono<User> findByEmail(Query<String, ContextData> query);
    Mono<Boolean> existsByEmail(Query<String,ContextData> email);
}
