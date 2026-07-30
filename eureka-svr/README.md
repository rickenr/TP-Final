# Eureka Discovery Server

Este módulo actúa como el **Servidor de Registro y Descubrimiento** de todo el ecosistema de microservicios.

---

## 1. Arquitectura y Funcionamiento
- **Tecnología**: Spring Cloud Netflix Eureka Server.
- **Puerto por Defecto**: `8761`.
- **Rol en el ecosistema**: 
  - Centraliza las direcciones físicas (IP y Puerto) de los microservicios (`customer-service` y `product-service`).
  - Permite la comunicación desacoplada y el balanceo de carga del lado del cliente mediante **OpenFeign**.
  - Los microservicios de negocio se registran automáticamente en Eureka al arrancar y periódicamente envían señales de latido (*heartbeats*) para validar que siguen activos.

---

## 2. Configuración
- La configuración básica se lee desde el servidor de configuración centralizado (`Config-Server`).
- **Dashboard**: Podés acceder a la interfaz web de monitoreo en `http://localhost:8761` una vez levantado.
