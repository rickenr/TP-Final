# Config Server

Este módulo actúa como el **Servidor de Configuración Centralizada** de todo el ecosistema de microservicios.

---

## 1. Arquitectura y Funcionamiento
- **Tecnología**: Spring Cloud Config Server.
- **Puerto por Defecto**: `8888`.
- **Origen de Datos**: Repositorio Git remoto: `https://github.com/rickenr/tp-config-repo`.
- **Rol en el ecosistema**:
  - Al iniciar, cada uno de los microservicios (`eureka-server`, `customer-service` y `product-service`) realiza una petición HTTP al Config Server para obtener sus parámetros específicos.
  - Esto evita duplicar configuraciones (por ejemplo, URLs de Eureka, credenciales de base de datos) y permite cambiar parámetros de producción sin volver a compilar el código.

---

## 2. Archivos Servidos
Los archivos YAML que se encuentran en el repositorio de GitHub son:
- `application.yml`: Configuración compartida por todos los microservicios (por ejemplo, la ruta del servidor de Eureka).
- `eureka-server.yml`: Configuraciones del puerto `8761`.
- `customer-service.yml`: Parámetros del puerto `8081` y credenciales MySQL para la base de datos `utn`.
- `product-service.yml`: Parámetros del puerto `8082` y credenciales MySQL para la base de datos `utn_tarjetas`.
