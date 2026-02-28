import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Reservation, ReservationRequest } from '../models/reservation.model';

/**
 * Servicio que actúa como puente entre el frontend Angular y la API REST del backend.
 * Centraliza toda la comunicación HTTP para el recurso de reservas.
 *
 * Endpoints utilizados del backend:
 *   GET    /api/reservations       → listar todas
 *   POST   /api/reservations       → crear nueva
 *   PUT    /api/reservations/{id}  → actualizar existente
 *   DELETE /api/reservations/{id}  → eliminar/cancelar
 */
@Injectable({
  providedIn: 'root'
})
export class ReservationService {

  /** URL base del recurso reservas, construida desde la variable de entorno */
  private readonly apiUrl = `${environment.apiUrl}/reservations`;

  constructor(private http: HttpClient) {}

  /**
   * Obtiene la lista completa de reservas desde el backend.
   *
   * @returns Observable con el arreglo de reservas
   */
  getAll(): Observable<Reservation[]> {
    return this.http.get<Reservation[]>(this.apiUrl);
  }

  /**
   * Crea una nueva reserva en el sistema.
   * El backend valida que no exista conflicto de fecha y hora.
   *
   * @param request datos de la reserva a crear
   * @returns Observable con la reserva creada (incluye el id generado)
   */
  create(request: ReservationRequest): Observable<Reservation> {
    return this.http.post<Reservation>(this.apiUrl, request);
  }

  /**
   * Actualiza una reserva existente por su identificador.
   *
   * @param id      identificador de la reserva a modificar
   * @param request nuevos datos de la reserva
   * @returns Observable con la reserva actualizada
   */
  update(id: number, request: ReservationRequest): Observable<Reservation> {
    return this.http.put<Reservation>(`${this.apiUrl}/${id}`, request);
  }

  /**
   * Elimina (cancela) una reserva por su identificador.
   *
   * @param id identificador de la reserva a eliminar
   * @returns Observable vacío que completa al terminar la petición
   */
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
