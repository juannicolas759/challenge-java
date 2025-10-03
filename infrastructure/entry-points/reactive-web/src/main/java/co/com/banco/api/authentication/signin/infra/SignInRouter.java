package co.com.banco.api.authentication.signin.infra;

import co.com.banco.api.authentication.signin.application.SignInHandler;
import co.com.banco.api.shared.common.domain.Paths;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SignInRouter {

    @Bean
    public RouterFunction<ServerResponse> routerSignIn(SignInHandler handler) {
        return route(POST(Paths.SIGN_IN), handler::signIn);
    }
}
