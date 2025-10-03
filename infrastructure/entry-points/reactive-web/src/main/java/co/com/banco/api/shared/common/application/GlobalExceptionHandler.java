package co.com.banco.api.shared.common.application;

import co.com.banco.api.shared.common.domain.ErrorResponse;
import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import co.com.bancolombia.ecs.model.management.BusinessExceptionECS;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.autoconfigure.web.reactive.error.AbstractErrorWebExceptionHandler;
import org.springframework.boot.web.reactive.error.ErrorAttributes;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerCodecConfigurer;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.*;
import reactor.core.publisher.Mono;

import java.util.Map;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
@Order(-2)
public class GlobalExceptionHandler extends AbstractErrorWebExceptionHandler {

    public GlobalExceptionHandler(ErrorAttributes errorAttributes, ApplicationContext applicationContext,
                                  ServerCodecConfigurer serverCodecConfigurer) {
        super(errorAttributes, new WebProperties.Resources(), applicationContext);
        this.setMessageWriters(serverCodecConfigurer.getWriters());
    }

    @Override
    protected RouterFunction<ServerResponse> getRoutingFunction(ErrorAttributes errorAttributes) {
        return RouterFunctions.route(RequestPredicates.all(), this::buildErrorResponse);
    }

    private Mono<ServerResponse> buildErrorResponse(ServerRequest request) {
        return accessError(request)
                .flatMap(Mono::error)
                .onErrorResume(BusinessException.class, exception -> createResponseFromBusiness(exception, request))
                .onErrorResume(throwable -> unknownError(throwable, request))
                .cast(ServerResponse.class);
    }

    public Mono<ServerResponse> createResponseFromBusiness(BusinessException exception, ServerRequest request) {
        ContextData ctx = new ContextData(
                request.headers().firstHeader("message-id"),
                request.headers().firstHeader("x-request-id")
        );

        return ServerResponse
                .status(exception.getConstantBusinessException().getStatus())
                .contentType(APPLICATION_JSON)
                .bodyValue(buildErrorResponse(exception, ctx));
    }

    private Mono<Throwable> accessError(ServerRequest request) {
        return Mono.just(request)
                .map(this::getError);
    }

    public Mono<ServerResponse> unknownError(Throwable exception, ServerRequest request) {
        var metaInfo = BusinessExceptionECS.MetaInfo.builder()
                .messageId(request.headers().firstHeader("message-id"))
                .build();
        var businessException = new BusinessException(ConstantBusinessException.UNEXPECTED_ERROR,
                exception.getMessage(), metaInfo);
        return createResponseFromBusiness(businessException, request);
    }

    public ErrorResponse buildErrorResponse(BusinessException ex, ContextData ctx) {

        return ErrorResponse.builder()
                .error(ErrorResponse.ErrorDetail.builder()
                        .code(ex.getConstantBusinessException().getErrorCode())
                        .message(ex.getConstantBusinessException().getInternalMessage())
                        .details(ex.getMessage())
                        .correlation(Map.of(
                                "message_id", ctx.getMessageId().getValue(),
                                "x_request_id", ctx.getXRequestId().getValue()
                        ))
                        .build())
                .build();
    }

}
