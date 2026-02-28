package com.cheiviz.reservation_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para toda la API REST.
 * Intercepta excepciones específicas y genéricas, y devuelve respuestas
 * HTTP con el código de estado y cuerpo adecuados.
 *
 * <p>Estructura estándar de la respuesta de error:</p>
 * <pre>
 * {
 *   "timestamp": "2025-01-01T12:00:00",
 *   "status": 404,
 *   "message": "Descripción del error"
 * }
 * </pre>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja el caso en que no se encuentra una reserva por su id.
     *
     * @param ex excepción lanzada por el servicio
     * @return respuesta HTTP 404 con el mensaje de error
     */
    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ReservationNotFoundException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    /**
     * Maneja los conflictos de horario al crear o actualizar reservas.
     *
     * @param ex excepción lanzada cuando el horario ya está ocupado
     * @return respuesta HTTP 409 con el mensaje descriptivo del conflicto
     */
    @ExceptionHandler(ReservationConflictException.class)
    public ResponseEntity<Map<String, Object>> handleConflict(ReservationConflictException ex) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    /**
     * Maneja los errores de validación de Bean Validation en los DTOs de entrada.
     * Devuelve un mapa con el nombre de cada campo fallido y su mensaje de error.
     *
     * @param ex excepción con la lista de errores de validación
     * @return respuesta HTTP 400 con los errores por campo
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        // Construir mapa campo → mensaje de error
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("errors", errors);
        return ResponseEntity.badRequest().body(body);
    }

    /**
     * Captura cualquier excepción no controlada para evitar exponer
     * detalles internos del servidor al cliente.
     *
     * @param ex excepción genérica no manejada
     * @return respuesta HTTP 500 con mensaje genérico
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor");
    }

    /**
     * Método auxiliar que construye el cuerpo estándar de las respuestas de error.
     *
     * @param status  código HTTP a retornar
     * @param message mensaje descriptivo del error
     * @return {@link ResponseEntity} con el mapa de error y el código HTTP
     */
    private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String message) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now().toString());
        body.put("status", status.value());
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
