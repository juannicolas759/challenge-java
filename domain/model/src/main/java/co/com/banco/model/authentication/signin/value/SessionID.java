package co.com.banco.model.authentication.signin.value;

import co.com.banco.model.shared.exception.ecs.BusinessException;
import co.com.banco.model.shared.exception.ecs.ConstantBusinessException;

import java.util.Objects;
import java.util.UUID;

public final class SessionID {

    private final String value;

    /**
     * Constructor privado para garantizar creación controlada
     *
     * @param value UUID en formato String
     */
    private SessionID(String value) {
        this.value = value;
    }

    /**
     * Crea un nuevo SessionId generando un UUID aleatorio.
     * Usado en el flujo de SignIn al crear una nueva sesión.
     *
     * @return SessionId con UUID generado
     */
    public static SessionID generate() {
        return new SessionID(UUID.randomUUID().toString());
    }

    /**
     * Reconstruye un SessionId desde un String.
     * Usado al recuperar sesiones de persistencia o validar tokens.
     *
     * @param value String que representa el UUID
     * @return SessionId validado
     * @throws BusinessException si el formato no es un UUID válido
     */
    public static SessionID of(String value) {
        validateFormat(value);
        return new SessionID(value);
    }

    /**
     * Valida que el String tenga formato UUID válido.
     *
     * @param value String a validar
     * @throws BusinessException con código MALFORMED_REQUEST si no es UUID válido
     */
    private static void validateFormat(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(
                    ConstantBusinessException.MALFORMED_REQUEST,
                    "SessionId cannot be null or empty"
            );
        }

        try {
            UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new BusinessException(
                    ConstantBusinessException.MALFORMED_REQUEST,
                    "SessionId must be a valid UUID format"
            );
        }
    }

    /**
     * Método público obligatorio según el manifiesto.
     * Retorna el valor interno del objeto de valor.
     *
     * @return UUID como String
     */
    public String value() {
        return value;
    }

    /**
     * Igualdad basada en el valor (value equality).
     * Dos SessionId son iguales si tienen el mismo UUID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SessionID sessionId = (SessionID) o;
        return Objects.equals(value, sessionId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }}
