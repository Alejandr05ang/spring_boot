# Plantilla: Estructura de conexión a servicio API en Spring Boot (N-Capas)

## 1. Dependencias en pom.xml
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

## 2. Estructura de paquetes
- dto: Data Transfer Objects
- service: Lógica de negocio y consumo de API
- controller: Controladores REST

## 3. Ejemplo de consumo de API externo
```java
@Service
public class ApiService {
    private final RestTemplate restTemplate = new RestTemplate();

    public ApiResponse getData(String url) {
        ResponseEntity<ApiResponse> response = restTemplate.getForEntity(url, ApiResponse.class);
        return response.getBody();
    }
}
```

## 4. Controlador usando DTO
```java
@RestController
@RequestMapping("/api/servicio")
public class ServicioController {
    @Autowired
    private ApiService apiService;

    @GetMapping
    public ApiResponse obtenerDatos() {
        return apiService.getData("http://servicio-externo/api");
    }
}
```

## 5. Validaciones en Service
- Validar respuesta del API
- Manejar errores y excepciones

## 6. Evitar errores comunes
- No consumir APIs directamente en el controlador
- Usar DTOs para estructurar la respuesta
- Separar lógica de negocio y consumo externo
