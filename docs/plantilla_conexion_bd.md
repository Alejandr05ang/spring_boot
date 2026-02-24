# Plantilla: Estructura de conexión a la base de datos en Spring Boot (N-Capas)

## 1. Dependencias en pom.xml
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

## 2. application.properties
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tu_base
spring.datasource.username=usuario
spring.datasource.password=contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
server.port=9090
```

## 3. Estructura de paquetes
- entity: Entidades JPA
- repository: Interfaces JpaRepository
- service: Lógica de negocio y validaciones
- dto: Data Transfer Objects
- controller: Controladores REST

## 4. Ejemplo de Entity
```java
@Entity
@Table(name = "paquete")
public class Paquete {
    @Id
    private String codigoRastreo;
    // ... otros campos
}
```

## 5. Ejemplo de Repository
```java
public interface PaqueteRepository extends JpaRepository<Paquete, String> {}
```

## 6. Validaciones en Service
- Validar duplicados antes de guardar
- Validar formato de campos

## 7. Evitar errores comunes
- Usar DTOs en el controlador
- No poner lógica de negocio en el controlador
- Usar @JsonProperty para mapear nombres frontend-backend
