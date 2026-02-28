package com.cheiviz.reservation_backend.service;

import com.cheiviz.reservation_backend.dto.request.ReservationRequest;
import com.cheiviz.reservation_backend.dto.response.ReservationResponse;

import java.util.List;

/**
 * Contrato de la capa de negocio para la gestión de reservas.
 * Define las operaciones CRUD y las reglas aplicables al dominio de reservas.
 */
public interface ReservationService {

    /**
     * Crea una nueva reserva en el sistema.
     * Lanza excepción si ya existe otra reserva en la misma fecha y hora.
     *
     * @param request datos de la reserva a crear
     * @return la reserva creada con su identificador generado
     */
    ReservationResponse create(ReservationRequest request);

    /**
     * Obtiene la lista completa de todas las reservas registradas.
     *
     * @return lista (puede estar vacía) de todas las reservas
     */
    List<ReservationResponse> findAll();

    /**
     * Busca una reserva por su identificador único.
     *
     * @param id identificador de la reserva
     * @return la reserva encontrada
     * @throws com.cheiviz.reservation_backend.exception.ReservationNotFoundException si no existe
     */
    ReservationResponse findById(Long id);

    /**
     * Actualiza los datos de una reserva existente.
     * Verifica conflictos de fecha/hora si estos campos cambian.
     *
     * @param id      identificador de la reserva a actualizar
     * @param request nuevos datos para la reserva
     * @return la reserva con los datos actualizados
     * @throws com.cheiviz.reservation_backend.exception.ReservationNotFoundException si no existe
     * @throws com.cheiviz.reservation_backend.exception.ReservationConflictException si hay conflicto de horario
     */
    ReservationResponse update(Long id, ReservationRequest request);

    /**
     * Elimina una reserva del sistema por su identificador.
     *
     * @param id identificador de la reserva a eliminar
     * @throws com.cheiviz.reservation_backend.exception.ReservationNotFoundException si no existe
     */
    void delete(Long id);
}
