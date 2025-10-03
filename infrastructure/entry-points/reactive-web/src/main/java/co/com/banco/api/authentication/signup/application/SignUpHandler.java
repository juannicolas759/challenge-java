package co.com.banco.api.authentication.signup.application;

import co.com.banco.api.authentication.signup.domain.SignUpRequest;
import co.com.banco.api.shared.common.application.validations.HeaderValidator;
import co.com.banco.api.shared.common.application.validations.RequestValidator;
import co.com.banco.api.shared.common.domain.ErrorResponse;
import co.com.banco.api.shared.common.helpers.SignUpRequestMapper;
import co.com.banco.model.authentication.signup.model.User;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.usecase.authentication.signup.SignUpUseCase;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
@RequiredArgsConstructor
public class SignUpHandler {

    private final SignUpUseCase signUpUseCase;
    private final RequestValidator requestValidator;
    private final SignUpRequestMapper signUpRequestMapper;

    public Mono<ServerResponse> signUp(ServerRequest request) {
        return Mono.fromCallable(() -> HeaderValidator.extractContextData(request))
                .flatMap(ctx ->
                        request.bodyToMono(SignUpRequest.class)
                                .flatMap(requestValidator::validate)
                                .map(signUpRequestMapper::toDomain)
                                .flatMap(user ->
                                        signUpUseCase.execute(new Command<>(user, ctx))
                                                .thenReturn(user)
                                )
                                .flatMap(user -> ServerResponse.status(HttpStatus.CREATED).build())
                                .contextWrite(context -> context.put(ContextData.class, ctx))
                );
    }

}
