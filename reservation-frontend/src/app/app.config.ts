import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';

import { routes } from './app.routes';

/**
 * Configuración principal de la aplicación Angular.
 * Registra los proveedores globales necesarios para el funcionamiento del sistema.
 */
export const appConfig: ApplicationConfig = {
  providers: [
    // Escucha errores globales del navegador y los reporta en consola
    provideBrowserGlobalErrorListeners(),
    // Registra el enrutador con las rutas definidas en app.routes.ts
    provideRouter(routes),
    // Habilita el cliente HTTP para consumir la API REST del backend
    provideHttpClient()
  ]
};
