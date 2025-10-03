package co.com.banco.model.shared.exception.ecs;

import co.com.bancolombia.ecs.model.management.ErrorManagement;

import static java.net.HttpURLConnection.*;

public enum ConstantBusinessException implements ErrorManagement {

    INVALID_EMAIL_FORMAT(HTTP_BAD_REQUEST,
            CodeMessage.INVALID_EMAIL_FORMAT,
            BusinessCode.INVALID_EMAIL_FORMAT,
            InternalMessage.INVALID_EMAIL_FORMAT,
            CodeLog.APER_400_01),
    WEAK_PASSWORD(HTTP_BAD_REQUEST,
            CodeMessage.WEAK_PASSWORD,
            BusinessCode.WEAK_PASSWORD,
            InternalMessage.WEAK_PASSWORD,
            CodeLog.APER_400_02),
    MALFORMED_REQUEST(HTTP_BAD_REQUEST,
            CodeMessage.MALFORMED_REQUEST,
            BusinessCode.MALFORMED_REQUEST,
            InternalMessage.MALFORMED_REQUEST,
            CodeLog.APER_400_03),
    EMAIL_ALREADY_EXISTS(HTTP_CONFLICT,
            CodeMessage.EMAIL_ALREADY_EXIST,
            BusinessCode.EMAIL_ALREADY_EXIST,
            InternalMessage.EMAIL_ALREADY_EXIST,
            CodeLog.APER_409_01),
    USER_NOT_FOUND(HTTP_NOT_FOUND,
            CodeMessage.USER_NOT_FOUND,
            BusinessCode.USER_NOT_FOUND,
            InternalMessage.USER_NOT_FOUND,
            CodeLog.APER_404_01),
    INVALID_CREDENTIALS(HTTP_UNAUTHORIZED,
            CodeMessage.INVALID_CREDENTIALS,
            BusinessCode.INVALID_CREDENTIALS,
            InternalMessage.INVALID_CREDENTIALS,
            CodeLog.APER_401_01),
    UNEXPECTED_ERROR(HTTP_INTERNAL_ERROR,
            CodeMessage.UNEXPECTED_ERROR,
            BusinessCode.UNEXPECTED_ERROR,
            InternalMessage.UNEXPECTED_ERROR,
            CodeLog.APER_500_01);


    private final Integer status;
    private final String message;
    private final String errorCode;
    private final String internalMessage;
    private final String logCode;


    ConstantBusinessException(Integer status, String message, String errorCode, String internalMessage,
                              String logCode) {
        this.status = status;
        this.message = message;
        this.errorCode = errorCode;
        this.internalMessage = internalMessage;
        this.logCode = logCode;
    }

    @Override
    public Integer getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String getInternalMessage() {
        return internalMessage;
    }

    @Override
    public String getLogCode() {
        return logCode;
    }

    public static class CodeMessage {
        public static final String INVALID_EMAIL_FORMAT = "Formato de email invalido";
        public static final String WEAK_PASSWORD = "Contraseña debil";
        public static final String MALFORMED_REQUEST = "Uno o más datos no poseen un valor válido";
        public static final String INVALID_CREDENTIALS = "Credenciales invalidas";
        public static final String USER_NOT_FOUND = "Usuario no encontrado";
        public static final String EMAIL_ALREADY_EXIST = "Email previamente registrado";
        public static final String UNEXPECTED_ERROR = "Error interno del servidor";


    }

    public static class BusinessCode {

        public static final String INVALID_EMAIL_FORMAT = "INVALID_EMAIL_FORMAT";
        public static final String WEAK_PASSWORD = "WEAK_PASSWORD";
        public static final String MALFORMED_REQUEST = "MALFORMED_REQUEST";
        public static final String INVALID_CREDENTIALS = "INVALID_CREDENTIALS";
        public static final String USER_NOT_FOUND = "USER_NOT_FOUND";
        public static final String EMAIL_ALREADY_EXIST = "EMAIL_ALREADY_EXIST";
        public static final String UNEXPECTED_ERROR = "UNEXPECTED_ERROR";
    }

    public static class InternalMessage {
//        public static final String INVALID_HEADER_ASSIGN_SCHEME = "Las cabeceras message-Id, " +
//                "Consumer-Acronym o x-request-id no poseen un valor valido";
//        public static final String INVALID_HEADER_GET_SCHEME = "Las cabeceras messageId, consumerAcronym, aidCreator" +
//                ",x-request-id no poseen un valor valido";}
    public static final String INVALID_EMAIL_FORMAT = "El formato del email no coincide con el patron";
    public static final String WEAK_PASSWORD = "La contraseña no cumple con los parametros necesarios ";
    public static final String MALFORMED_REQUEST = "Request mal construido";
    public static final String INVALID_CREDENTIALS = "Credenciales no validas";
    public static final String USER_NOT_FOUND = "Consulta de usuarios no retorno valor";
    public static final String EMAIL_ALREADY_EXIST = "El email ya esta registrado";
    public static final String UNEXPECTED_ERROR = "Error inesperado";
    }

    private static class CodeLog {
        public static final String APER_500_01 = "APER_500_01";
        public static final String APER_400_01 = "APER_400_01";
        public static final String APER_400_02 = "APER_400_02";
        public static final String APER_400_03 = "APER_400_03";
        public static final String APER_401_01 = "APER_401_01";
        public static final String APER_404_01 = "APER_404_01";
        public static final String APER_409_01 = "APER_409_01";


    }
}
