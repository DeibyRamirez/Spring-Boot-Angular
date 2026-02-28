package com.cheiviz.reservation_backend.service.impl;

import com.cheiviz.reservation_backend.dto.request.ReservationRequest;
import com.cheiviz.reservation_backend.dto.response.ReservationResponse;
import com.cheiviz.reservation_backend.entity.Reservation;
import com.cheiviz.reservation_backend.exception.ReservationConflictException;
import com.cheiviz.reservation_backend.exception.ReservationNotFoundException;
import com.cheiviz.reservation_backend.mapper.ReservationMapper;
import com.cheiviz.reservation_backend.repository.ReservationRepository;
import com.cheiviz.reservation_backend.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación concreta de {@link ReservationService}.
 * Aplica las reglas de negocio del sistema de reservas y delega el mapeo
 * entre entidades y DTOs al componente {@link ReservationMapper}.
 */
@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    // Repositorio para el acceso a datos de reservas
    private final ReservationRepository reservationRepository;

    // Mapper centralizado para convertir entre entidad y DTO
    private final ReservationMapper reservationMapper;

    /**
     * Crea una nueva reserva aplicando la regla de negocio:
     * no se permite crear una reserva si ya existe otra en la misma fecha y hora.
     *
     * @param request DTO con los datos de la nueva reserva
     * @return la reserva creada convertida a DTO de respuesta
     * @throws ReservationConflictException si ya existe una reserva en ese horario
     */
    @Override
    @Transactional
    public ReservationResponse create(ReservationRequest request) {
        // Regla de negocio: verificar conflicto de horario antes de guardar
        if (reservationRepository.existsByDateAndTime(request.date(), request.time())) {
            throw new ReservationConflictException(
                "Ya existe una reserva para la fecha " + request.date()
                + " a las " + request.time()
            );
        }

        // Convertir el DTO de entrada a entidad y persistir
        Reservation saved = reservationRepository.save(reservationMapper.toEntity(request));

        // Retornar la entidad guardada como DTO de respuesta
        return reservationMapper.toResponse(saved);
    }

    /**
     * Recupera todas las reservas existentes en base de datos.
     *
     * @return lista de DTOs de respuesta; puede estar vacía si no hay reservas
     */
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> findAll() {
        // Convertir cada entidad a DTO usando el mapper
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toResponse)
                .toList();
    }

    /**
     * Busca una reserva específica por su identificador único.
     *
     * @param id identificador de la reserva a buscar
     * @return la reserva encontrada como DTO de respuesta
     * @throws ReservationNotFoundException si no existe ninguna reserva con ese id
     */
    @Override
    @Transactional(readOnly = true)
    public ReservationResponse findById(Long id) {
        return reservationMapper.toResponse(
            reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id))
        );
    }

    /**
     * Actualiza los datos de una reserva existente.
     * Si se modifica la fecha o la hora, verifica que el nuevo horario esté libre.
     *
     * @param id      identificador de la reserva a modificar
     * @param request DTO con los nuevos valores a aplicar
     * @return la reserva actualizada como DTO de respuesta
     * @throws ReservationNotFoundException si no existe la reserva con ese id
     * @throws ReservationConflictException si el nuevo horario ya está ocupado por otra reserva
     */
    @Override
    @Transactional
    public ReservationResponse update(Long id, ReservationRequest request) {
        // Verificar que la reserva existe antes de actualizar
        Reservation entity = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));

        // Solo verificar conflicto de horario si la fecha o la hora cambian
        boolean horarioCambiado = !entity.getDate().equals(request.date())
                || !entity.getTime().equals(request.time());

        if (horarioCambiado
                && reservationRepository.existsByDateAndTime(request.date(), request.time())) {
            throw new ReservationConflictException(
                "Ya existe una reserva para la fecha " + request.date()
                + " a las " + request.time()
            );
        }

        // Actualizar los campos de la entidad con los valores del DTO
        entity.setClientName(request.clientName());
        entity.setDate(request.date());
        entity.setTime(request.time());
        entity.setService(request.service());
        entity.setStatus(request.status());

        return reservationMapper.toResponse(reservationRepository.save(entity));
    }

    /**
     * Elimina una reserva del sistema por su identificador.
     *
     * @param id identificador de la reserva a eliminar
     * @throws ReservationNotFoundException si no existe ninguna reserva con ese id
     */
    @Override
    @Transactional
    public void delete(Long id) {
        // Verificar existencia antes de borrar para lanzar error descriptivo
        if (!reservationRepository.existsById(id)) {
            throw new ReservationNotFoundException(id);
        }
        reservationRepository.deleteById(id);
    }
}
