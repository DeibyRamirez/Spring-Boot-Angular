package com.cheiviz.reservation_backend.controller;

import com.cheiviz.reservation_backend.dto.request.ReservationRequest;
import com.cheiviz.reservation_backend.dto.response.ReservationResponse;
import com.cheiviz.reservation_backend.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de reservas.
 * Expone los endpoints bajo la ruta base {@code /api/reservations}.
 * Este controlador es delgado: recibe peticiones, delega al servicio y devuelve respuestas HTTP.
 */
@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    /**
     * Crea una nueva reserva en el sistema.
     *
     * @param request cuerpo de la petición con los datos de la reserva (validado con @Valid)
     * @return la reserva creada con código HTTP 201 Created
     */
    @PostMapping
    public ResponseEntity<ReservationResponse> create(@Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(request));
    }

    /**
     * Obtiene el listado completo de todas las reservas.
     *
     * @return lista de reservas con código HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<ReservationResponse>> findAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    /**
     * Busca una reserva por su identificador único.
     *
     * @param id identificador de la reserva en la URL
     * @return la reserva encontrada con código HTTP 200 OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    /**
     * Actualiza los datos de una reserva existente.
     *
     * @param id      identificador de la reserva a actualizar
     * @param request cuerpo con los nuevos datos (validado con @Valid)
     * @return la reserva actualizada con código HTTP 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.ok(reservationService.update(id, request));
    }

    /**
     * Elimina (cancela) una reserva del sistema.
     *
     * @param id identificador de la reserva a eliminar
     * @return respuesta vacía con código HTTP 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
