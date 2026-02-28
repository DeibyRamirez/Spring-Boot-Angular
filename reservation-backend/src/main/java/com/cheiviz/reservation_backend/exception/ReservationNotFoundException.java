package com.cheiviz.reservation_backend.exception;

/**
 * Excepción lanzada cuando se busca una reserva que no existe en el sistema.
 * Produce una respuesta HTTP 404 Not Found gracias al {@code GlobalExceptionHandler}.
 */
public class ReservationNotFoundException extends RuntimeException {

    /**
     * Construye la excepción con un mensaje descriptivo que incluye el id buscado.
     *
     * @param id identificador de la reserva que no fue encontrada
     */
    public ReservationNotFoundException(Long id) {
        super("Reserva no encontrada con id: " + id);
    }
}
