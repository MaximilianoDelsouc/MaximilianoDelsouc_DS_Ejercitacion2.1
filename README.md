# Ejercicios del patrón Singleton

Proyecto Maven académico con diez ejercicios. Cada ejercicio tiene su propio paquete y una clase de demostración. La clase `Main` permite elegir qué ejercicio ejecutar.

## Requisitos
- JDK 17 o superior
- Maven 3.8 o superior (o Maven integrado en el IDE)

## Ejecutar
Desde la raíz del proyecto:

```bash
mvn clean compile
mvn exec:java
```

También se puede abrir/importar `pom.xml` desde IntelliJ IDEA, Eclipse o NetBeans y ejecutar la clase:

`ar.edu.facultad.singleton.main.Main`

## Organización
- `ejercicio01`: lector de configuración
- `ejercicio02`: gestor de conexión simulada a base de datos
- `ejercicio03`: logger
- `ejercicio04`: caché en memoria
- `ejercicio05`: controlador de hardware simulado
- `ejercicio06`: gestor de tema visual
- `ejercicio07`: cola de impresión
- `ejercicio08`: pasarela de pago e inyección de dependencias
- `ejercicio09`: colector de métricas
- `ejercicio10`: auditoría de seguridad

Los ejercicios que requieren hardware, base de datos o servicios externos están simulados para que el proyecto compile y pueda ejecutarse sin instalar infraestructura adicional.

## Nota académica
El Singleton limita la creación de instancias dentro de una JVM. No equivale a una instancia compartida entre procesos distintos ni, por sí solo, garantiza que un recurso remoto sea único.
