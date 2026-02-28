package com.cheiviz.reservation_backend.entity;

/**
 * Enumeración que representa los posibles estados de una reserva en el sistema.
 *
 * <ul>
 *   <li>{@link #PENDING}   – La reserva fue creada y está esperando confirmación.</li>
 *   <li>{@link #CONFIRMED} – La reserva ha sido confirmada y está activa.</li>
 *   <li>{@link #CANCELLED} – La reserva fue cancelada y ya no está vigente.</li>
 * </ul>
 */
public enum ReservationStatus {
    /** Reserva pendiente de confirmación */
    PENDING,
    /** Reserva confirmada y activa */
    CONFIRMED,
    /** Reserva cancelada */
    CANCELLED
}
