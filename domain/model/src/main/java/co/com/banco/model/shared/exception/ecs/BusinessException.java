package co.com.banco.model.shared.exception.ecs;

import co.com.banco.model.shared.cqrs.ContextData;
import co.com.bancolombia.ecs.model.management.BusinessExceptionECS;
import co.com.bancolombia.ecs.model.management.ErrorManagement;

import java.util.Map;

public class BusinessException extends BusinessExceptionECS {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(ErrorManagement message) {
        super(message);
    }

    public BusinessException(ErrorManagement message, String optionalInfo) {
        super(message, optionalInfo);
    }

    public BusinessException(ErrorManagement message, MetaInfo metaInfo) {
        super(message, metaInfo);
    }

    public BusinessException(ErrorManagement message, Map<String, String> optionalInfo) {
        super(message, optionalInfo);
    }

    public BusinessException(ErrorManagement message, String optionalInfo, MetaInfo metaInfo) {
        super(message, optionalInfo, metaInfo);
    }

    public BusinessException(ErrorManagement message, Map<String, String> optionalInfo, MetaInfo metaInfo) {
        super(message, optionalInfo, metaInfo);
    }

    public BusinessException(ConstantBusinessException message, ContextData contextData) {
        super(message, MetaInfo.builder().messageId(contextData.getMessageId().getValue().toString())
                .build());
    }
}
