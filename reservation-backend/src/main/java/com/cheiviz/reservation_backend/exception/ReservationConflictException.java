package com.cheiviz.reservation_backend.exception;

/**
 * Excepción lanzada cuando se intenta crear o actualizar una reserva
 * en una fecha y hora que ya están ocupadas por otra reserva existente.
 * Produce una respuesta HTTP 409 Conflict gracias al {@code GlobalExceptionHandler}.
 */
public class ReservationConflictException extends RuntimeException {

    /**
     * Construye la excepción con el mensaje de negocio proporcionado.
     *
     * @param message descripción del conflicto detectado
     */
    public ReservationConflictException(String message) {
        super(message);
    }
}
