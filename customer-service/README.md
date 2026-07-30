# Customer Service

Este microservicio se encarga de la gestión de **Clientes** y de la integración consolidada de productos.

---

## 1. Arquitectura y Componentes
- **Tecnología**: Spring Boot, JPA/Hibernate, MySQL, Eureka Client, Config Client, OpenFeign.
- **Puerto por Defecto**: `8081`.
- **Patrón de Diseño**: Arquitectura en Capas.
  - **Controller**: Expone los endpoints REST. Recibe y retorna estrictamente **DTOs**, evitando filtrar detalles internos de la base de datos hacia el exterior.
  - **Service**: Contiene la lógica de negocio y coordina las llamadas al repositorio y al cliente Feign.
  - **Mapper**: Componente dedicado (`ClientMapper`) para mapear en ambos sentidos (`DTO <-> Entity`).
  - **Repository**: Capa de acceso a datos utilizando JPA con MySQL (Base de datos `utn`).

---

## 2. Flujo Feign (Integración con `product-service`)
Este servicio implementa una llamada declarativa mediante **Feign Client** ([ProductClient.java](file:///C:/WORK/tpfinal/customer-service/src/main/java/com/client/api/client/ProductClient.java)):
- Al llamar al endpoint `GET /clientes/{id}/productos`, el servicio consulta localmente al cliente, y luego llama dinámicamente al Eureka Server para ubicar a `product-service`.
- Hace peticiones a los endpoints de productos, tarjetas, préstamos e inversiones, consolida toda la información financiera del cliente y retorna un DTO de respuesta estructurado ([ClientProductsResponse.java](file:///C:/WORK/tpfinal/customer-service/src/main/java/com/client/api/client/dto/ClientProductsResponse.java)).

---

## 3. Endpoints REST Principales
- `GET /clientes`: Lista todos los clientes.
- `GET /clientes/{id}`: Obtiene detalles de un cliente.
- `POST /clientes`: Registra un nuevo cliente (recibe `ClientRequest`, retorna `ClientResponse`).
- `PUT /clientes/{id}`: Actualiza un cliente existente.
- `GET /clientes/{id}/productos`: Retorna el consolidado financiero (Feign).
