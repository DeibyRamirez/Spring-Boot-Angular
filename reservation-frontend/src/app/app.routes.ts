import { Routes } from '@angular/router';
import { ReservationListComponent } from './components/reservation-list/reservation-list.component';
import { ReservationFormComponent } from './components/reservation-form/reservation-form.component';

/**
 * Definición de rutas de la aplicación de reservas.
 *
 * Estructura de navegación:
 *   /                     → redirige a /reservations
 *   /reservations         → listado de todas las reservas
 *   /reservations/new     → formulario para crear nueva reserva
 *   **                    → cualquier ruta desconocida redirige al listado
 */
export const routes: Routes = [
  // Ruta raíz: redirige al listado
  { path: '', redirectTo: 'reservations', pathMatch: 'full' },

  // Listado de reservas
  { path: 'reservations', component: ReservationListComponent },

  // Formulario para crear nueva reserva
  { path: 'reservations/new', component: ReservationFormComponent },

  // Ruta comodín: redirige al listado si se accede a una URL desconocida
  { path: '**', redirectTo: 'reservations' }
];
