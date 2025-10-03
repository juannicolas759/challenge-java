package co.com.banco.api.authentication.signin.application;

import co.com.banco.api.authentication.signin.domain.SignInRequest;
import co.com.banco.api.authentication.signup.domain.SignUpRequest;
import co.com.banco.api.shared.common.application.validations.HeaderValidator;
import co.com.banco.api.shared.common.application.validations.RequestValidator;
import co.com.banco.api.shared.common.domain.ErrorResponse;
import co.com.banco.api.shared.common.helpers.SignInRequestMapper;
import co.com.banco.api.shared.common.helpers.SignUpRequestMapper;
import co.com.banco.model.shared.cqrs.Command;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.usecase.authentication.signin.SignInUseCase;
import co.com.banco.usecase.authentication.signup.SignUpUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
//import org.springframework.web.ErrorResponse;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.Set;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
@RequiredArgsConstructor
public class SignInHandler {

    private final SignInUseCase signInUseCase;
   // private final RequestValidator requestValidator;
    private final SignInRequestMapper signInRequestMapper;

    public Mono<ServerResponse> signIn(ServerRequest request) {
        return Mono.fromCallable(() -> HeaderValidator.extractContextData(request))
                .flatMap(ctx ->
                        request.bodyToMono(SignInRequest.class)
                                //.flatMap(requestValidator::validate)
                                .map(signInRequestMapper::toDomain)
                                .flatMap(user ->
                                        signInUseCase.execute(new Command<>(user, ctx))
                                )
                                .flatMap(session -> ServerResponse.ok()
                                        .contentType(APPLICATION_JSON)
                                        .bodyValue(signInRequestMapper.toResponse(session))
                                )
                                .onErrorResume(BusinessException.class, ex -> {
                                    ErrorResponse response = ErrorResponse.builder()
                                            .error(ErrorResponse.ErrorDetail.builder()
                                                    .code(ex.getConstantBusinessException().getErrorCode())
                                                    .message(ex.getConstantBusinessException().getInternalMessage())
                                                    .details(ex.getMessage()) // o List.of(ex.getMessage()) si quieres array
                                                    .correlation(Map.of(
                                                            "message_id",  ctx.getMessageId().getValue(),
                                                            "x_request_id", ctx.getXRequestId().getValue()
                                                    ))
                                                    .build())
                                            .build();

                                    return ServerResponse.status(ex.getConstantBusinessException().getStatus())
                                            .contentType(APPLICATION_JSON)
                                            .bodyValue(response);
                                })
                                .onErrorResume(ex ->
                                        ServerResponse.status(500)
                                                .contentType(APPLICATION_JSON)
                                                .bodyValue(Map.of(
                                                        "code", "INTERNAL_ERROR",
                                                        "message", ex.getMessage()
                                                ))
                                )
                                .contextWrite(context -> context.put(ContextData.class, ctx))
                );
    }
}
