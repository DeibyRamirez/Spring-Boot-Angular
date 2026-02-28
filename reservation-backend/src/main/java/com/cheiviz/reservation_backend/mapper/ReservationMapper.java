package com.cheiviz.reservation_backend.mapper;

import com.cheiviz.reservation_backend.dto.request.ReservationRequest;
import com.cheiviz.reservation_backend.dto.response.ReservationResponse;
import com.cheiviz.reservation_backend.entity.Reservation;
import org.springframework.stereotype.Component;

/**
 * Componente responsable de transformar objetos entre la capa de entidades JPA
 * y los DTOs de entrada/salida. Centraliza el mapeo para evitar duplicación
 * en los servicios y facilitar el mantenimiento.
 */
@Component
public class ReservationMapper {

    /**
     * Convierte un DTO de entrada {@link ReservationRequest} en una entidad JPA {@link Reservation}.
     * El campo {@code id} no se establece porque es generado automáticamente por la base de datos.
     *
     * @param request DTO con los datos enviados por el cliente
     * @return entidad {@link Reservation} lista para persistir
     */
    public Reservation toEntity(ReservationRequest request) {
        // Construimos la entidad usando el builder de Lombok
        return Reservation.builder()
                .clientName(request.clientName())
                .date(request.date())
                .time(request.time())
                .service(request.service())
                .status(request.status())
                .build();
    }

    /**
     * Convierte una entidad JPA {@link Reservation} en el DTO de salida {@link ReservationResponse}.
     * Nunca expone la entidad directamente en la API REST.
     *
     * @param entity entidad recuperada o persistida en base de datos
     * @return record {@link ReservationResponse} con los datos visibles al cliente
     */
    public ReservationResponse toResponse(Reservation entity) {
        // Los records de Java se instancian con su constructor canónico
        return new ReservationResponse(
                entity.getId(),
                entity.getClientName(),
                entity.getDate(),
                entity.getTime(),
                entity.getService(),
                entity.getStatus()
        );
    }
}
