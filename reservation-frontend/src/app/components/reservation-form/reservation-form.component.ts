import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ReservationService } from '../../services/reservation.service';
import { ReservationRequest } from '../../models/reservation.model';
import { ToastComponent } from '../toast/toast.component';

/**
 * Componente de formulario reactivo para crear una nueva reserva.
 *
 * Conceptos Angular aplicados:
 * - FormGroup y FormControl con Validators
 * - Validaciones síncronas (required, minLength, pattern)
 * - Manejo de errores HTTP con toast de notificación
 * - Navegación programática con Router
 */
@Component({
  selector: 'app-reservation-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink, ToastComponent],
  templateUrl: './reservation-form.component.html',
  styleUrl: './reservation-form.component.css'
})
export class ReservationFormComponent implements OnInit {

  /** Formulario reactivo con los campos de la reserva */
  form!: FormGroup;

  /** Indica si el formulario se está enviando (deshabilita el botón submit) */
  submitting: boolean = false;

  /** Mensaje de error para el toast (viene del backend o de errores de red) */
  errorMessage: string = '';

  /**
   * Lista de servicios disponibles en el sistema.
   * Se presenta como lista desplegable en el formulario.
   */
  readonly availableServices: string[] = [
    'Corte de cabello',
    'Coloración',
    'Manicure',
    'Pedicure',
    'Masaje relajante',
    'Limpieza facial',
    'Depilación',
    'Tratamiento capilar'
  ];

  constructor(
    private fb: FormBuilder,
    private reservationService: ReservationService,
    private router: Router
  ) {}

  /**
   * Inicializa el formulario reactivo con sus controles y validaciones.
   * Se ejecuta al crear el componente.
   */
  ngOnInit(): void {
    this.form = this.fb.group({
      // Nombre del cliente: obligatorio, mínimo 3 caracteres
      clientName: ['', [Validators.required, Validators.minLength(3)]],

      // Fecha: obligatoria, debe ser hoy o futura (validado también en el backend)
      date: ['', [Validators.required]],

      // Hora: obligatoria
      time: ['', [Validators.required]],

      // Servicio: obligatorio, debe seleccionarse de la lista
      service: ['', [Validators.required]],

      // Estado: siempre inicia como PENDING al crear
      status: ['PENDING']
    });
  }

  /**
   * Envía el formulario al backend.
   * Valida el formulario antes de enviar y muestra errores si corresponde.
   */
  onSubmit(): void {
    // Si el formulario tiene errores de validación, marcar todos como tocados
    // para mostrar los mensajes de error en la UI
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.submitting = true;
    this.errorMessage = '';

    // Construimos el objeto de petición con los valores del formulario
    const request: ReservationRequest = {
      clientName: this.form.value.clientName.trim(),
      date: this.form.value.date,
      time: this.form.value.time + ':00', // Agregamos segundos (:00) que espera el backend
      service: this.form.value.service,
      status: 'PENDING'
    };

    this.reservationService.create(request).subscribe({
      next: () => {
        // Reserva creada exitosamente: redirigir al listado
        this.router.navigate(['/reservations']);
      },
      error: (err) => {
        // Extraer el mensaje de error del backend o usar uno genérico
        if (err.status === 409) {
          // Conflicto: ya existe una reserva en ese horario
          this.errorMessage = err.error?.message || 'Ya existe una reserva para esa fecha y hora.';
        } else if (err.status === 400) {
          // Error de validación del backend
          const errors = err.error?.errors;
          if (errors) {
            this.errorMessage = Object.values(errors).join(' | ');
          } else {
            this.errorMessage = 'Datos inválidos. Revisa el formulario.';
          }
        } else {
          this.errorMessage = 'Error al guardar la reserva. Intenta nuevamente.';
        }
        this.submitting = false;
        // Limpiamos el mensaje de error después de 5 segundos para permitir otro intento
        setTimeout(() => this.errorMessage = '', 5000);
      }
    });
  }

  /**
   * Verifica si un campo del formulario tiene errores y ha sido tocado.
   * Se usa en la plantilla para mostrar los mensajes de validación.
   *
   * @param field nombre del control del formulario
   * @returns true si el campo es inválido y fue tocado
   */
  hasError(field: string): boolean {
    const control = this.form.get(field);
    return !!(control && control.invalid && control.touched);
  }

  /**
   * Retorna el mensaje de error para un campo específico del formulario.
   *
   * @param field nombre del control del formulario
   * @returns mensaje de error legible para el usuario
   */
  getErrorMessage(field: string): string {
    const control = this.form.get(field);
    if (!control || !control.errors) return '';

    if (control.errors['required'])  return 'Este campo es obligatorio.';
    if (control.errors['minlength']) return `Mínimo ${control.errors['minlength'].requiredLength} caracteres.`;

    return 'Valor inválido.';
  }

  /**
   * Retorna la fecha mínima permitida en el campo de fecha (hoy).
   * Previene seleccionar fechas pasadas en el input de tipo date.
   *
   * @returns fecha actual en formato yyyy-MM-dd
   */
  get minDate(): string {
    return new Date().toISOString().split('T')[0];
  }
}
