import { Component } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

/**
 * Componente raíz de la aplicación.
 * Actúa como shell principal: contiene la barra de navegación
 * y el router-outlet donde se renderizan las vistas.
 */
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  /** Título de la aplicación mostrado en la barra de navegación */
  title = 'Sistema de Reservas';
}
