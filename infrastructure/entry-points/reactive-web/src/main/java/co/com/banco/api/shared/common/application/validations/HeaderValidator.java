package co.com.banco.api.shared.common.application.validations;

import co.com.banco.model.shared.cqrs.ContextData;
import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;
import org.springframework.web.reactive.function.server.ServerRequest;

public class HeaderValidator {

    private static final String MESSAGE_ID_HEADER = "message-id";
    private static final String X_REQUEST_ID_HEADER = "x-request-id";

    public static String extractRequiredHeader(ServerRequest request, String headerName) {
        String headerValue = request.headers().firstHeader(headerName);

        if (headerValue == null || headerValue.trim().isEmpty()) {
            throw new BusinessException(
                    ConstantBusinessException.MALFORMED_REQUEST,
                   "message-id no encontrado"
            );
        }

        return headerValue;
    }

    public static String extractMessageId(ServerRequest request) {
        return extractRequiredHeader(request, MESSAGE_ID_HEADER);
    }

    public static String extractXRequestId(ServerRequest request) {
        return extractRequiredHeader(request, X_REQUEST_ID_HEADER);
    }

    public static ContextData extractContextData(ServerRequest request) {
        String messageId = extractMessageId(request);
        String xRequestId = extractXRequestId(request);
        return new ContextData(messageId, xRequestId);
    }
}