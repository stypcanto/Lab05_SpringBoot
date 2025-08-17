# 🚀 Proyecto Spring Boot: Aplicación Web con MVC, Thymeleaf y API REST

Este proyecto es una aplicación web desarrollada con **Spring Boot**, que combina dos enfoques complementarios:

- **MVC (Modelo-Vista-Controlador)** para renderizar vistas HTML con **Thymeleaf**.
- **API REST** para exponer datos en formato **JSON**, ideales para consumo desde frontend moderno o integraciones externas.

---

## 🧠 Tecnologías Utilizadas

- Java 17+
- Spring Boot 3.5.3
- Spring MVC
- Spring Web (REST)
- Thymeleaf
- Maven

---

## 📁 Estructura del Proyecto

```bash
src/
src/
├── main/
│   ├── java/styp/com/lab04requestmapping
│   │   ├── DTO/
│   │   │   └── ClaseDTO.java                     # Objeto de transferencia de datos (DTO)
│   │   ├── Lab04RequestMappingApplication.java   # Clase principal que arranca la aplicación
│   │   ├── controllers/
│   │   │   ├── EjemploController.java            # Controlador MVC con Thymeleaf
│   │   │   └── EjemploRestController.java        # Controlador REST que devuelve JSON
│   │   └── models/
│   │       └── Empleados.java                    # Modelo de datos (POJO)
│   └── resources/
│       ├── application.properties                # Configuración de la aplicación
│       ├── static/css/styles.css                 # Archivos estáticos (CSS)
│       └── templates/detalles_info.html          # Vista con Thymeleaf
└── test/java/styp/com/lab04requestmapping
    └── Lab04RequestMappingApplicationTests.java  # Pruebas unitarias
    
```


## 📌 Funcionalidad Principal

🔹 Controlador MVC (Thymeleaf)

Ruta: /detalles_info

Renderiza la plantilla detalles_info.html mostrando dinámicamente los datos de un empleado.
```java
@Controller
public class EjemploController {
    @GetMapping("/detalles_info")
    public String info(Model model) {
        Empleados empleado1 = new Empleados("Juan", "Rodriguez", "Calle 1 No 2", "Gerente", 35, 95959595, 1);
        model.addAttribute("Empleado", empleado1);
        return "detalles_info";
    }
}


```
📌 Ejemplo en la vista (detalles_info.html):
```html

<li><strong>Nombre:</strong> <span th:text="${Empleado.nombre}"></span></li>
<li><strong>Puesto:</strong> <span th:text="${Empleado.puesto}"></span></li>


```

🔹 Controlador REST (JSON con DTO)

Ruta: /api/detalles_info2
Retorna un objeto ClaseDTO en formato JSON.

```java
@RestController
@RequestMapping("/api")
public class EjemploRestController {
    @RequestMapping(path="/detalles_info2")
    public ClaseDTO detalles_info2() {
        ClaseDTO usuario1 = new ClaseDTO();
        usuario1.setTitulo("Administrador");
        usuario1.setUsuario("InformatigCnfig");
        return usuario1;
    }
}
```
📌 Ejemplo de respuesta JSON:
```json
{
  "titulo": "Administrador",
  "usuario": "InformatigCnfig"
}

```

## 🌐 Vista con Thymeleaf

Ubicada en src/main/resources/templates/detalles_info.html.
Muestra datos dinámicos de Empleado usando expresiones Thymeleaf:

```html
<h1>Información de Empleado</h1>
<ul>
    <li><strong>Nombre:</strong> <span th:text="${Empleado.nombre}"></span></li>
    <li><strong>Apellido:</strong> <span th:text="${Empleado.apellido}"></span></li>
    <li><strong>Edad:</strong> <span th:text="${Empleado.edad}"></span></li>
</ul>


```
Los estilos se cargan desde static/css/styles.css.

## ▶️ Cómo ejecutar el proyecto

1. Clona el repositorio o copia el código fuente.

2. Abre el proyecto en tu IDE en Visual Studio Code.

3. En la raíz del proyecto, ejecuta el siguiente comando (solo Visual Studio Code):

   ```bash
        ./mvnw spring-boot:run
    ```

4.  Abre tu navegador y visita:

    ```bash
        http://localhost:9525/detalles_info
    ```
* En el caso de Intellijet solo se necesita ejecutar con Play sobre SpringBoo Application

## 🧭 ¿Qué es un Controller en Spring Boot?

- Un @Controller devuelve vistas HTML, procesadas con motores como Thymeleaf.

- Un @RestController devuelve datos como JSON, usados en APIs.

Ambos manejan rutas y solicitudes del usuario, y actúan como intermediarios entre la lógica y la respuesta.

- DTO (Data Transfer Object) → Facilita el envío de datos estructurados sin exponer directamente las entidades del modelo.

## 🎯 Objetivo Educativo

Este proyecto demuestra cómo:

- Crear rutas con controladores MVC y REST.
- Integrar Thymeleaf para vistas dinámicas.
- Renderizar HTML desde el backend.
- Entregar JSON como respuesta a peticiones REST.
- Usar un modelo (POJO) para compartir datos entre controladores y vistas.
- 
Es ideal como primer paso en el mundo de las aplicaciones web con Spring Boot, especialmente para quienes desean comprender los fundamentos de MVC y el flujo de datos en una aplicación backend moderna.

---

## 🔮 Futuras Extensiones Técnicas

Este proyecto puede ser ampliado de muchas formas para convertirlo en una aplicación profesional o educativa más completa:

### Backend

- Conectar a una base de datos como PostgreSQL o MySQL utilizando Spring Data JPA.
- Implementar un servicio intermedio (`@Service`) que se encargue de la lógica de negocio.
- Añadir repositorios (`@Repository`) para el acceso a datos.
- Agregar validaciones con anotaciones como `@NotNull`, `@Email`, entre otras.
- Incorporar autenticación y autorización con Spring Security.
- Documentar los endpoints REST con Swagger o SpringDoc.

### Frontend

- Reemplazar o complementar Thymeleaf con un framework moderno como React, Angular o Vue.js.
- Utilizar peticiones AJAX o fetch para consumir endpoints REST desde el frontend.
- Crear un dashboard administrativo interactivo o un sistema de gestión (CRUD).

### DevOps

- Dockerizar la aplicación para facilitar su despliegue y portabilidad.
- Configurar entornos separados para desarrollo y producción.
- Desplegar la aplicación en la nube utilizando servicios como Railway, Render, AWS o Heroku.
- Agregar integración continua (CI/CD) y monitoreo básico.

---

## 📘 Conclusión

Este proyecto es una excelente base para aprender y crecer como desarrollador backend con Java y Spring Boot. A partir de esta estructura inicial puedes crear:

- Sistemas de gestión académica, médica o empresarial.
- Portales institucionales con autenticación.
- APIs RESTful completas conectadas a bases de datos.
- Aplicaciones fullstack combinando Spring Boot con un frontend moderno.