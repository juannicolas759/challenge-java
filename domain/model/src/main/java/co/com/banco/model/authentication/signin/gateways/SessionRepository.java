package co.com.banco.model.authentication.signin.gateways;

import co.com.banco.model.authentication.signin.model.Session;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import reactor.core.publisher.Mono;

public interface SessionRepository {

    Mono<Void> save(Command<Session, ContextData> command);



}
