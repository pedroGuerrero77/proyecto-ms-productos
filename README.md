# 📦 API de Productos

Este proyecto es una aplicación **Spring Boot** que expone una API REST para gestionar productos.  
Incluye configuración de **Swagger/OpenAPI** para documentación, pruebas unitarias con **JUnit 5 + MockMvc**.
Configuracion de base de datos en memoria H2 y carga inicial de datos mediante `data.sql`.

---

## 🚀 Características principales
- Consulta de lista de productos y consulta por ID.
- Endpoints bajo el prefijo `/api`.
- Documentación automática con **Springdoc OpenAPI** y **Swagger UI**.
- Tests unitarios con **JUnit 5** y **MockMvc**.
- Datos iniciales cargados desde `data.sql`.

---
## ⚙️ Configuración

 application.properties

- `spring.datasource.url=jdbc:h2:mem:testdb`
- `spring.datasource.driverClassName=org.h2.Driver`
- `spring.datasource.username=sa`
- `spring.datasource.password=`

- `spring.jpa.hibernate.ddl-auto=create`
- `spring.jpa.defer-datasource-initialization=true`
- `spring.jpa.show-sql=true`

---
## 📦 Dependencias relevantes
- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-test`
- `org.springdoc:springdoc-openapi-starter-webmvc-ui`
- `org.mockito:mockito-inline` (para evitar warnings de ByteBuddy)

---
## 📖 Documentación de la API

- JSON OpenAPI: http://localhost:8080/v3/api-docs
 
- Swagger UI: http://localhost:8080/swagger-ui.html

- Se excluye informacion de objetos Model y ModelController con @Hidden

---
## Exclusión de tests

Para excluir una clase de test (ej. HttpJsonDynamicUnitTest):

Usar @Ignore (JUnit 4) o @Disabled (JUnit 5).

O excluir en pom.xml con Surefire:

<configuration>
    <excludes>
        <exclude>**/HttpJsonDynamicUnitTest.java</exclude>
    </excludes>
</configuration>

---

## 📂 Estructura recomendada

src/main/java/com/hackerrank/sample/Application.java
src/main/java/com/hackerrank/sample/controller/ProductoController.java
src/main/java/com/hackerrank/sample/model/Producto.java
src/main/java/com/hackerrank/sample/repository/ProductoRepository.java
src/main/java/com/hackerrank/sample/config/SwaggerConfig.java
src/test/java/com/hackerrank/sample/ProductoControllerTest.java

---

## ✅ Notas

- Los endpoints están bajo /api.

- Usa springdoc.packages-to-scan o @Hidden para excluir APIs externas de la documentación.

- mockMvc requiere @SpringBootTest + @AutoConfigureMockMvc para inyectarse correctamente.

- Los métodos @Bean pueden ser public o package-private; ambos funcionan.

- Se actualiza Spring 3.2.5 a 3.5.9
 
 Consideraciones
- Unitils está desactualizado: su última versión estable es la 3.4.6 (2014).
- Compatibilidad limitada: puede dar problemas con Spring Boot 3.x, JUnit 5 y nuevas versione *s de Hibernate.
- Alternativas modernas:
- Spring Boot Test para integración.
- Mockito para mocking.

---

## 📌 Próximos pasos

- Completar cobertura de tests para todo el CRUD.

- Migrar tests antiguos de JUnit 4 a JUnit 5.

