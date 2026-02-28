package com.cheiviz.reservation_backend.dto.request;

import com.cheiviz.reservation_backend.entity.ReservationStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * DTO de entrada para crear o actualizar una reserva.
 *
 * @param clientName nombre del cliente que solicita la reserva
 * @param date       fecha deseada para la reserva (presente o futura)
 * @param time       hora deseada para la reserva
 * @param service    nombre del servicio solicitado
 * @param status     estado inicial de la reserva
 */
public record ReservationRequest(

        @NotBlank(message = "El nombre del cliente es obligatorio")
        String clientName,

        @NotNull(message = "La fecha es obligatoria")
        @FutureOrPresent(message = "La fecha no puede ser pasada")
        LocalDate date,

        @NotNull(message = "La hora es obligatoria")
        LocalTime time,

        @NotBlank(message = "El servicio es obligatorio")
        String service,

        @NotNull(message = "El estado es obligatorio")
        ReservationStatus status
) {}
