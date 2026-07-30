# Product Service

Este microservicio gestiona de forma descentralizada e independiente los productos financieros: **Cuentas**, **Tarjetas**, **Préstamos** e **Inversiones**.

---

## 1. Arquitectura y Estructura
- **Tecnología**: Spring Boot, JPA/Hibernate, MySQL, Eureka Client, Config Client, OpenFeign.
- **Puerto por Defecto**: `8082`.
- **Diseño del Código**:
  El código está organizado en base a 4 dominios de negocio diferenciados que interactúan con la base de datos `utn_tarjetas`:
  1. **Cuentas/Productos** (`com.tarjetas.api.producto`)
  2. **Tarjetas** (`com.tarjetas.api.tarjeta`)
  3. **Préstamos** (`com.tarjetas.api.prestamo`)
  4. **Inversiones** (`com.tarjetas.api.inversion`)

---

## 2. Uso de DTOs y Mappers en ambos sentidos
En cumplimiento con las buenas prácticas de arquitectura de microservicios, **los controladores no manipulan ni retornan Entidades JPA**. Cada uno de los 4 dominios cuenta con su propia capa de DTOs y Mappers bidireccionales:

- **DTOs**:
  - `ProductoRequest` / `ProductoResponse`
  - `TarjetaRequest` / `TarjetaResponse`
  - `PrestamoRequest` / `PrestamoResponse`
  - `InversionRequest` / `InversionResponse`
- **Mappers** (`@Component`):
  - `ProductoMapper`: Conversión bidireccional entre la entidad `Producto` y sus DTOs.
  - `TarjetaMapper`: Conversión bidireccional entre `Tarjeta` y sus DTOs (incluye lógica de negocio como verificar si está vencida).
  - `PrestamoMapper`: Conversión bidireccional entre `Prestamo` y sus DTOs.
  - `InversionMapper`: Conversión bidireccional entre `Inversion` y sus DTOs.

---

## 3. Endpoints REST Clave (Expuestos para Feign / Clientes)
- Cuentas: `GET /productos/cliente/{clienteId}` | `POST /productos/agregar`
- Tarjetas: `GET /tarjetas/cliente/{clienteId}` | `POST /tarjetas/agregar`
- Préstamos: `GET /prestamos/cliente/{clienteId}` | `POST /prestamos/agregar`
- Inversiones: `GET /inversiones/cliente/{clienteId}` | `POST /inversiones/agregar`
- Cotización Dólar MEP (Consumo de API Externa): `GET /tarjetas/cotizacion/mep`
