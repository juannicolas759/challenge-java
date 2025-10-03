package co.com.banco.inmemory.authentication.signin.application;

import co.com.banco.model.authentication.signin.gateways.SessionRepository;
import co.com.banco.model.authentication.signin.model.Session;
import co.com.banco.model.authentication.signin.value.SessionID;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class SessionRepositoryAdapter implements SessionRepository {


    private final ConcurrentHashMap<SessionID, Session> sessions = new ConcurrentHashMap<>();

    @Override
    public Mono<Void> save(Command<Session, ContextData> command) {
        Session session = command.payload();
        return Mono.fromRunnable(() ->
                sessions.put(session.getSessionId(), session)
        ).then();
    }
}
