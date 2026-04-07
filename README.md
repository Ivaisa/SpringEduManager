# 🎓 SpringEduManager - Gestión Académica Pro

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A02?style=for-the-badge&logo=apache-maven&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)

**SpringEduManager** es una aplicación web robusta desarrollada en Java utilizando el ecosistema de Spring. Diseñada para la coordinación académica de un bootcamp, permite centralizar el registro de estudiantes, la administración de cursos y la interoperabilidad mediante servicios REST.

---

## 🚀 Funcionalidades Principales

- **Gestión de Estudiantes (CRUD):** Registro, edición, listado y eliminación de alumnos.
- **Gestión de Cursos (CRUD):** Administración completa de programas educativos.
- **Seguridad Robusta:** Control de acceso basado en roles (**ADMIN** y **USER**) mediante Spring Security.
- **Interoperabilidad REST:** Exposición de datos en formato JSON para sistemas externos.
- **Persistencia:** Base de datos embebida H2 con Spring Data JPA.
- **Interfaz Profesional:** Diseño responsivo y minimalista con Bootstrap 5 y CSS personalizado.

com.springedu.manager/
├── config/             # Configuración de Seguridad (BCrypt, Roles)
├── controllers/        # Controladores MVC y REST API
├── model/              # Entidades JPA (Estudiante, Curso)
├── repository/         # Interfaces JpaRepository (Acceso a Datos)
├── services/           # Lógica de Negocio (Service Layer)
└── ManagerApplication  # Clase Principal

---

## 🛠️ Guía de Instalación y Ejecución
Requisitos:
JDK 17 o superior.
Maven 3.6+.

---

### Pasos

Limpiar e instalar dependencias:
clean install

Ejecutar la aplicación:
spring-boot:run

Acceso:
- URL: http://localhost:9091/estudiantes
- Consola de Base de Datos: http://localhost:9091/h2-console (JDBC URL: jdbc:h2:mem:springedudb)

---

## 🔐 Credenciales de Acceso

El sistema cuenta con dos niveles de seguridad

  Usuario   | Contraseña |   Rol  |   Permisos
   admin    |  admin123  |  ADMIN | Gestión total
 estudiante |   12345    |  USER  | Solo lectura

---

## 📋 Cumplimiento de Lecciones (M6)

- Lección 1: Uso de Maven, pom.xml configurado y ciclo de vida (clean, install).

- Lección 2: Implementación de Patrón MVC, uso de anotaciones @Controller, @GetMapping y @PostMapping.

- Lección 3: Persistencia con JPA, uso de JpaRepository y base de datos H2.

- Lección 4: Seguridad con Spring Security, encriptación BCrypt y protección de rutas por roles.

- Lección 5: Creación de @RestController para exponer datos vía API REST (/api/estudiantes).

---

## 🌐 Endpoints API REST
GET /api/estudiantes: Retorna la lista completa de estudiantes en formato JSON.

---

## 📸 Evidencias Funcionales

### Pantalla de Inicio de Sesión (Login)
![Login de Usuario](./img/login.png)

### Gestión de Estudiantes (Panel Principal)
![Lista de Estudiantes](./img/estudiantes.png)

### Formulario de Registro y Edición
![Formulario Estudiantes](./img/formulario_estudiante.png)

### Gestión de Cursos
![Lista de Cursos](./img/cursos.png)

### Formulario de Registo y Edición
![Formulario Cursos](./img/formulario_curso.png)

### Funcionamiento del Proyecto
![Video del Funcionamiento](./img/demo.mp4)

---

## 📝 Autor
Ivaisa Lira, Estudiante de Desarrollo de Aplicaciones JEE

---