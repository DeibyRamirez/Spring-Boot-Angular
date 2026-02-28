package com.cheiviz.reservation_backend.dto.response;

import com.cheiviz.reservation_backend.entity.ReservationStatus;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO de salida con la información de una reserva.
 *
 * @param id         identificador único de la reserva
 * @param clientName nombre del cliente
 * @param date       fecha de la reserva
 * @param time       hora de la reserva
 * @param service    servicio reservado
 * @param status     estado actual de la reserva
 */
public record ReservationResponse(
        Long id,
        String clientName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {}
