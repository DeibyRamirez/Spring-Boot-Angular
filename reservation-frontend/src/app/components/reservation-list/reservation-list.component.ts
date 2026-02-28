import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ReservationService } from '../../services/reservation.service';
import { Reservation } from '../../models/reservation.model';
import { ToastComponent } from '../toast/toast.component';

/**
 * Componente de listado de reservas.
 * Muestra todas las reservas del sistema en una tabla y permite cancelar cada una.
 *
 * Conceptos Angular aplicados:
 * - Ciclo de vida: ngOnInit para cargar datos al iniciar
 * - Data binding: interpolación y property binding
 * - Eventos: (click) para acciones del usuario
 * - Renderizado dinámico: @for para iterar la lista
 */
@Component({
  selector: 'app-reservation-list',
  standalone: true,
  imports: [CommonModule, RouterLink, ToastComponent],
  templateUrl: './reservation-list.component.html',
  styleUrl: './reservation-list.component.css'
})
export class ReservationListComponent implements OnInit {

  /** Lista de reservas cargadas desde el backend */
  reservations: Reservation[] = [];

  /** Indica si se está cargando la información (muestra spinner) */
  loading: boolean = false;

  /** Mensaje de error para el toast - se actualiza cuando ocurre un problema */
  errorMessage: string = '';

  /** Mensaje de éxito para el toast - se actualiza al cancelar correctamente */
  successMessage: string = '';

  constructor(private reservationService: ReservationService) {}

  /**
   * Se ejecuta al inicializar el componente.
   * Carga la lista de reservas desde el backend.
   */
  ngOnInit(): void {
    this.loadReservations();
  }

  /**
   * Llama al servicio para obtener todas las reservas y las almacena en el componente.
   * Activa el indicador de carga durante la petición HTTP.
   */
  loadReservations(): void {
    this.loading = true;
    this.reservationService.getAll().subscribe({
      next: (data) => {
        // Asignamos los datos recibidos del backend
        this.reservations = data;
        this.loading = false;
      },
      error: (err) => {
        // Mostramos el error en el toast y detenemos el indicador de carga
        this.errorMessage = 'Error al cargar las reservas. Verifica que el backend esté activo.';
        this.loading = false;
      }
    });
  }

  /**
   * Elimina (cancela) una reserva por su id.
   * Pide confirmación antes de ejecutar la acción.
   *
   * @param id identificador de la reserva a cancelar
   */
  deleteReservation(id: number): void {
    // Confirmación del usuario antes de proceder
    if (!confirm('¿Estás seguro de que deseas cancelar esta reserva?')) {
      return;
    }

    this.reservationService.delete(id).subscribe({
      next: () => {
        // Eliminamos la reserva de la lista local sin necesidad de recargar
        this.reservations = this.reservations.filter(r => r.id !== id);
        this.successMessage = 'Reserva cancelada exitosamente.';
        // Limpiamos el mensaje de éxito después de 4 segundos
        setTimeout(() => this.successMessage = '', 4500);
      },
      error: (err) => {
        // Extraemos el mensaje del backend si está disponible
        this.errorMessage = err.error?.message || 'Error al cancelar la reserva.';
        setTimeout(() => this.errorMessage = '', 4500);
      }
    });
  }

  /**
   * Retorna el texto legible en español para cada estado de reserva.
   *
   * @param status estado de la reserva en inglés
   * @returns texto traducido al español
   */
  getStatusLabel(status: string): string {
    const labels: Record<string, string> = {
      PENDING: 'Pendiente',
      CONFIRMED: 'Confirmada',
      CANCELLED: 'Cancelada'
    };
    return labels[status] ?? status;
  }
}
