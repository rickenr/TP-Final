# Ecosistema de Microservicios FinTech (Trabajo Práctico)

Este repositorio contiene la solución completa de microservicios e integración técnica para el Trabajo Práctico Final de la Diplomatura en Desarrollo de Software - FinTech: IA y Microservicios.

---

## 1. Estructura de la Arquitectura

El sistema se compone de 4 microservicios Spring Boot independientes que colaboran entre sí:

```
                 ┌─────────────────┐
                 │  Repo Git remoto │  (archivos .yml de config en GitHub)
                 └────────┬────────┘
                          │ lee al arrancar
                 ┌────────▼────────┐
                 │  config-server  │  :8888
                 └────────┬────────┘
          ┌───────────────┼───────────────┐
          │ pide config   │               │ pide config
   ┌──────▼──────┐  ┌─────▼──────┐  ┌──────▼───────┐
   │ eureka-srv  │  │  customer  │  │   product    │
   │   :8761     │◄─┤  service   │  │   service    │
   │             │  │   :8081    │  │   :8082      │
   └─────────────┘  └─────┬──────┘  └──────▲───────┘
        ▲  ▲              │ Feign Client   │
        │  └──────────────┘                │
        │       se registran en Eureka     │
        └──────────────────────────────────┘
```

### Componentes y Puertos:
1. **Config-Server** (Puerto `8888`): Centraliza y expone la configuración de todos los microservicios, la cual lee de forma remota desde el repositorio GitHub: `https://github.com/rickenr/tp-config-repo`.
2. **eureka-svr** (Puerto `8761`): Registro y descubrimiento dinámico de microservicios.
3. **customer-service** (Puerto `8081`): Servicio principal. Administra a los **Clientes** y sus datos básicos. Integra **OpenFeign** para consultar la cartera de productos asociados a un cliente de forma transparente consultando a `product-service`.
4. **product-service** (Puerto `8082`): Servicio de productos. Administra de forma independiente **Cuentas (Productos)**, **Tarjetas**, **Préstamos** e **Inversiones** de los clientes.

---

## 2. Configuración de Bases de Datos

El sistema persiste la información utilizando **MySQL**. Antes de levantar los servicios de negocio, asegurate de tener tu servidor local MySQL corriendo y creá las siguientes bases de datos:

```sql
-- Ejecutar en tu consola o cliente de MySQL (ej. DBeaver, WorkBench, etc.)
CREATE DATABASE IF NOT EXISTS utn;
CREATE DATABASE IF NOT EXISTS utn_tarjetas;
```
> [!IMPORTANT]
> - `customer-service` utilizará la base de datos `utn` (persistencia de clientes).
> - `product-service` utilizará la base de datos `utn_tarjetas` (persistencia de productos, tarjetas, préstamos e inversiones).
> - Las tablas correspondientes se generarán automáticamente gracias a la propiedad `spring.jpa.hibernate.ddl-auto=update` configurada en el servidor de configuración centralizado.

---

## 3. Instrucciones de Ejecución

### Requisito previo (Certificados SSL en Entornos de Cursada)
Si estás en una red corporativa o tenés un antivirus que actúe como proxy de red e intercepte conexiones HTTPS, Maven o Java podrían arrojar excepciones del tipo `PKIX path building failed`. Para solucionarlo de forma automática, exportá la variable de entorno para que Java use la base de firmas de certificados raíz de Windows antes de correr Maven:
```powershell
# En PowerShell (ejecutar antes de los comandos mvnw)
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
```

### Orden de Arranque Obligatorio:

Levantá cada módulo en una terminal independiente de PowerShell ejecutando los comandos listados a continuación:

#### 1. Config Server
```powershell
cd C:\WORK\tpfinal\Config-Server
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd spring-boot:run
```
*Validación:* Entrá a `http://localhost:8888/customer-service/default` en el navegador y deberías obtener la respuesta JSON con las configuraciones remotas de GitHub.

#### 2. Eureka Server
```powershell
cd C:\WORK\tpfinal\eureka-svr
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd spring-boot:run
```
*Validación:* Entrá a `http://localhost:8761`. Deberías ver el dashboard de Eureka vacío.

#### 3. Product Service
```powershell
cd C:\WORK\tpfinal\product-service
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd spring-boot:run
```
*Validación:* Refrescá `http://localhost:8761` y asegurate de ver `PRODUCT-SERVICE` registrado en la sección "Instances currently registered".

#### 4. Customer Service
```powershell
cd C:\WORK\tpfinal\customer-service
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd spring-boot:run
```
*Validación:* Refrescá `http://localhost:8761` y asegurate de ver `CUSTOMER-SERVICE` registrado.

---

## 4. Pruebas de Endpoints e Integración

Se provee un archivo de importación directa para probar todo el flujo de API.

1. Abrí **Postman**.
2. Presioná el botón **Import** (en la esquina superior izquierda).
3. Seleccioná el archivo `postman_collection.json` ubicado en la raíz de este proyecto (`C:\WORK\tpfinal\postman_collection.json`).
4. Se creará una colección llamada `TP Final - Microservicios FinTech`.

### Flujo de Prueba Recomendado en Postman:

1. **Crear Cliente** (en `customer-service`):
   Ejecutá el POST `Crear Cliente` para registrar un cliente de prueba con ID `1` en la DB `utn`.
2. **Cargar Productos de Prueba** (en `product-service`):
   Asociá productos financieros al cliente `1`:
   - `Agregar Producto (Cuentas)`: Asocia una caja de ahorro.
   - `Agregar Tarjeta`: Registra una tarjeta de crédito.
   - `Agregar Préstamo`: Registra un préstamo personal.
   - `Agregar Inversión`: Registra un plazo fijo.
3. **Comprobar Integración y Feign**:
   Ejecutá el GET `Obtener Cartera Consolidada (Feign)` apuntando a `customer-service`:
   `GET http://localhost:8081/clientes/1/productos`
   
   La API te devolverá un JSON agregando los datos del cliente y resolviendo de forma dinámica y mediante Feign/Eureka las llamadas a `product-service`, unificando cuentas, tarjetas, préstamos e inversiones en un único reporte consolidado.

---

## 5. Ejecución de Tests Unitarios
Si querés validar que todos los tests de repositorio y servicios funcionen correctamente:
```powershell
cd C:\WORK\tpfinal\customer-service
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd test

cd C:\WORK\tpfinal\product-service
$env:MAVEN_OPTS="-Djavax.net.ssl.trustStoreType=Windows-ROOT"
.\mvnw.cmd test
```
*(Los tests de base de datos e integración hacen uso de base de datos en memoria H2 autoconfigurada para no interferir con la DB de producción de MySQL).*
