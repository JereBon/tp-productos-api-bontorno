# API REST de Gestión de Productos

## 📄 Descripción del Proyecto

Esta es una API REST desarrollada con Spring Boot para la gestión de productos de un e-commerce. La API permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre los productos, aplicando una arquitectura en capas y siguiendo las mejores prácticas de desarrollo.

El proyecto incluye validaciones de datos, manejo de excepciones personalizado y documentación interactiva con Swagger.

---

## ⚙️ Tecnologías Utilizadas

*   **Java 17**
*   **Spring Boot 3.x**
*   **Spring Data JPA**
*   **H2 Database** (Base de datos en memoria)
*   **Maven** (Gestor de dependencias)
*   **Lombok** (Para reducir código repetitivo)
*   **Springdoc OpenAPI** (Para la documentación con Swagger)

---

## 🚀 Instrucciones para Clonar y Ejecutar

**1. Clonar el Repositorio:**
```bash
git clone https://github.com/JereBon/tp-productos-api-bontorno
cd tp-productos-api-main
```

**2. Ejecutar la Aplicación con Maven:**
```bash
mvn spring-boot:run
```
La aplicación se iniciará en el puerto `8080`.

---

## 🌐 Endpoints de la API

| Método | Ruta                               | Descripción                                  |
| :----- | :--------------------------------- | :------------------------------------------- |
| `GET`    | `/api/productos`                   | Lista todos los productos.                   |
| `GET`    | `/api/productos/{id}`              | Obtiene un producto por su ID.               |
| `GET`    | `/api/productos/categoria/{categoria}` | Filtra los productos por categoría.          |
| `POST`   | `/api/productos`                   | Crea un nuevo producto.                      |
| `PUT`    | `/api/productos/{id}`              | Actualiza un producto existente.             |
| `PATCH`  | `/api/productos/{id}/stock`        | Actualiza únicamente el stock de un producto.|
| `DELETE` | `/api/productos/{id}`              | Elimina un producto.                         |

---

## 🛠️ Herramientas de Desarrollo

### Documentación con Swagger UI

Para explorar y probar los endpoints de forma interactiva, puedes acceder a la interfaz de Swagger una vez que la aplicación esté en ejecución:

*   **URL:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

### Consola de la Base de Datos H2

Puedes acceder a la base de datos en memoria para ver las tablas y ejecutar consultas SQL a través de la consola H2:

*   **URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
*   **JDBC URL:** `jdbc:h2:mem:productosdb`
*   **Username:** `sa`
*   **Password:** (dejar en blanco)

---

## 📸 Capturas de Pantalla

*(Aquí debes agregar tus capturas de pantalla. Reemplaza estas imágenes con las tuyas)*

**1. Documentación en Swagger UI**
![img.png](img.png)

**2. Creación de un Producto (POST)**
![img_1.png](img_1.png)

**3. Listado de Productos (GET)**
![img_2.png](img_2.png)

**4. Error 404 - Producto no Encontrado**
![img_3.png](img_3.png)

**5. Error 400 - Error de Validación**
![img_4.png](img_4.png)

**6. Consola H2 con Datos**
![img_5.png](img_5.png)

---

## 💭 Conclusiones Personales

La realización de este Trabajo Práctico ha sido una experiencia muy enriquecedora, consolidando muchos de los conceptos aprendidos a lo largo de la tecnicatura. Implementar una API REST completa con Spring Boot, desde la configuración inicial hasta la documentación final, me permitió ver la aplicación práctica de la arquitectura en capas, lo cual es fundamental para mantener el código organizado y escalable.

El uso de DTOs para desacoplar las capas de presentación y dominio, junto con las validaciones de Bean Validation, demostró ser crucial para asegurar la integridad de los datos y ofrecer una experiencia de usuario robusta. El manejo centralizado de excepciones, por su parte, simplificó enormemente la gestión de errores, proporcionando respuestas consistentes y claras al cliente.

La integración de Swagger/OpenAPI fue particularmente valiosa, no solo como herramienta de documentación automática, sino también como una forma interactiva de probar cada endpoint y entender el contrato de la API. Esto subraya la importancia de una buena documentación en el desarrollo de software.


---

## 👤 Autor

*   **Nombre:** Jeremias Bontorno
*   **Legajo:** 52606