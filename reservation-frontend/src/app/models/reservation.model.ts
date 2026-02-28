/**
 * Estados posibles de una reserva.
 * Deben coincidir exactamente con el enum ReservationStatus del backend.
 */
export type ReservationStatus = 'PENDING' | 'CONFIRMED' | 'CANCELLED';

/**
 * Modelo que representa una reserva recibida desde el backend (DTO de respuesta).
 * Corresponde a ReservationResponse.java del backend Spring Boot.
 */
export interface Reservation {
  /** Identificador único generado por la base de datos */
  id: number;
  /** Nombre completo del cliente */
  clientName: string;
  /** Fecha de la reserva en formato ISO (yyyy-MM-dd) */
  date: string;
  /** Hora de la reserva en formato HH:mm:ss */
  time: string;
  /** Nombre del servicio solicitado */
  service: string;
  /** Estado actual de la reserva */
  status: ReservationStatus;
}

/**
 * Modelo para crear o actualizar una reserva (DTO de entrada).
 * Corresponde a ReservationRequest.java del backend Spring Boot.
 */
export interface ReservationRequest {
  /** Nombre completo del cliente */
  clientName: string;
  /** Fecha de la reserva en formato ISO (yyyy-MM-dd) */
  date: string;
  /** Hora de la reserva en formato HH:mm */
  time: string;
  /** Nombre del servicio solicitado */
  service: string;
  /** Estado inicial de la reserva */
  status: ReservationStatus;
}
