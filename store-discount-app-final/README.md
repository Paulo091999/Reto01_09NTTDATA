
# Store Discount App

Aplicación Spring Boot para calcular precios con diferentes tipos de descuento (fijo o porcentual) usando inyección de dependencias.

## Requisitos
- Java 17 o superior
- Maven 3.9+

## Ejecución
```bash
mvn spring-boot:run
```

## Endpoints
- Descuento fijo:
```
GET http://localhost:8080/price?price=100&type=fixed
```
- Descuento porcentual:
```
GET http://localhost:8080/price?price=100&type=percentage
```

## Pruebas
Ejecutar:
```bash
mvn test
```
