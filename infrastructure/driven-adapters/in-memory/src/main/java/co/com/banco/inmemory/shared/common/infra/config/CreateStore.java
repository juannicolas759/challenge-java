package co.com.banco.inmemory.shared.common.infra.config;

import co.com.banco.inmemory.authentication.signup.application.UserQueryRepositoryAdapter;
import co.com.banco.inmemory.authentication.signup.application.UserRepositoryAdapter;
import co.com.banco.model.authentication.signup.gateways.UserQueryRepository;
import co.com.banco.model.authentication.signup.gateways.UserRepositoryGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CreateStore {

    @Bean
    public InMemoryUserStore inMemoryUserStore() {
        return new InMemoryUserStore(); // única instancia manejada por Spring
    }

    @Bean
    public UserQueryRepository userQueryRepositoryAdapter(InMemoryUserStore store) {
        return new UserQueryRepositoryAdapter(store);
    }

    @Bean
    public UserRepositoryGateway userRepositoryAdapter(InMemoryUserStore store) {
        return new UserRepositoryAdapter(store);
    }
}
