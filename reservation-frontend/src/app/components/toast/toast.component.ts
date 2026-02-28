import { Component, Input, OnChanges, SimpleChanges, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';

/**
 * Tipos de notificación disponibles para el componente Toast.
 * Controla el color y el ícono que se muestra al usuario.
 */
export type ToastType = 'success' | 'error' | 'warning';

/**
 * Componente reutilizable de notificación tipo "toast".
 * Se muestra en la esquina superior derecha y desaparece automáticamente.
 *
 * Uso:
 *   <app-toast [message]="mensajeError" type="error"></app-toast>
 *
 * Se activa cada vez que el mensaje cambia a un valor no vacío.
 */
@Component({
  selector: 'app-toast',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './toast.component.html',
  styleUrl: './toast.component.css'
})
export class ToastComponent implements OnChanges, OnDestroy {

  /** Texto a mostrar en el toast. Si es vacío, el toast se oculta. */
  @Input() message: string = '';

  /** Tipo de notificación: 'success', 'error' o 'warning' */
  @Input() type: ToastType = 'error';

  /** Controla la visibilidad del toast */
  visible: boolean = false;

  /** Referencia al temporizador para poder limpiarlo si es necesario */
  private timer: ReturnType<typeof setTimeout> | null = null;

  /**
   * Se ejecuta cada vez que cambian las propiedades de entrada.
   * Muestra el toast cuando llega un mensaje nuevo no vacío.
   */
  ngOnChanges(changes: SimpleChanges): void {
    // Si el mensaje cambia y no está vacío, mostramos el toast
    if (changes['message'] && this.message) {
      this.show();
    }
  }

  /**
   * Muestra el toast y programa su ocultamiento automático después de 4 segundos.
   */
  show(): void {
    // Cancelar temporizador previo si existe
    if (this.timer) {
      clearTimeout(this.timer);
    }
    this.visible = true;
    // Ocultar automáticamente después de 4 segundos
    this.timer = setTimeout(() => this.close(), 4000);
  }

  /**
   * Cierra el toast manualmente (por el botón X) o automáticamente.
   */
  close(): void {
    this.visible = false;
  }

  /**
   * Limpia el temporizador al destruir el componente para evitar fugas de memoria.
   */
  ngOnDestroy(): void {
    if (this.timer) {
      clearTimeout(this.timer);
    }
  }
}
