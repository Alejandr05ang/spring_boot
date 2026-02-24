# Plantilla: Configuración de frontend Angular (estructura simple, N-Capas)

## 1. Estructura de carpetas
```
frontend/
  src/
    app/
      domains/        # Modelos de datos (TypeScript interfaces)
      services/       # Servicios para consumo de API
      components/     # Componentes de UI
      app.routes.ts   # Definición de rutas
      app.config.ts   # Configuración global (router, HttpClient)
    index.html
    styles.css
```

## 2. Modelo de datos (domains/Paquete.ts)
```typescript
export interface Paquete {
  codigo_rastreo: string;
  destinatario: string;
  peso_kg: number;
  tipo_envio: 'Estandar' | 'Express';
  zona_destino: string;
  costo_total?: number;
  etiqueta_logistica?: string;
}
```

## 3. Servicio para API (services/gestion-paquetes.ts)
```typescript
@Injectable({ providedIn: 'root' })
export class GestionPaquetes {
  private readonly base = 'http://localhost:9090/api/paquetes';
  constructor(private http: HttpClient) {}
  crear(paquete: Paquete): Observable<Paquete> {
    return this.http.post<Paquete>(this.base, paquete);
  }
  listar(): Observable<Paquete[]> {
    return this.http.get<Paquete[]>(this.base);
  }
}
```

## 4. Componente de registro (components/registro-paquete.ts)
```typescript
@Component({ ... })
export class RegistroPaquete {
  paquete: Paquete = { ... };
  mensaje = '';
  constructor(private svc: GestionPaquetes) {}
  guardar() {
    this.svc.crear(this.paquete).subscribe({
      next: res => this.mensaje = 'Paquete registrado correctamente',
      error: err => this.mensaje = 'Error: ' + (err.error?.detail ?? 'No se pudo registrar')
    });
  }
}
```

## 5. Estilo simple en HTML
- Usar botones y formularios básicos
- Layout centrado y limpio

## 6. Evitar errores comunes
- Importar CommonModule y FormsModule en cada componente
- Usar routerLink para navegación
- Mostrar mensajes de error claros
- Mantener la lógica de negocio en el backend
