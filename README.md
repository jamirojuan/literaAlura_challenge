# LiteraAlura Challenge

LiteraAlura Challenge es una aplicación desarrollada en **Java** con **Spring Boot** y **Spring Data JPA** que permite consumir una API de libros, mapear los datos obtenidos en formato JSON a entidades de dominio, y almacenarlos en una base de datos relacional PostgreSQL. Además, implementa lógica para evitar duplicados mediante restricciones únicas y relaciones entre entidades.

## Objetivo

El objetivo de este proyecto es ofrecer una herramienta para:
- Buscar libros por título, autor o idioma.
- Gestionar un catálogo de libros y autores de manera persistente.
- Mantener la integridad de datos mediante relaciones y validaciones.
- Facilitar la interacción con una API externa y el guardado en base de datos.

## Características principales

- **Consumo de API externa**: integración con API para obtener información de libros y autores.
- **Mapeo de datos JSON** a objetos Java usando clases DTO y servicios de conversión.
- **Persistencia con JPA/Hibernate** sobre PostgreSQL.
- **Relaciones entre entidades**:
  - `Autor` ↔ `Libro` (OneToMany / ManyToOne)
- **Validaciones y restricciones únicas** para evitar duplicados de libros con el mismo título y autor.
- **Interfaz de línea de comandos** para interacción rápida y sencilla.

## Arquitectura

La aplicación sigue un patrón de capas:
1. **Control de flujo** (`Principal`): gestiona la interacción con el usuario y coordina la lógica.
2. **Servicios** (`LibroService`, `ConvierteDatos`...): contienen la lógica de negocio y de transformación de datos.
3. **Repositorios** (`LibroRepository`, `AutorRepository`): interfaces JPA para operaciones con la base de datos.
4. **Entidades** (`Libro`, `Autor`): modelos persistentes con anotaciones JPA.
5. **DTOs** (`DatosLibro`, `DatosAutor`, `RespuestaAPI`): representación de datos de entrada/salida.

## Requisitos

- **Java 17+**
- **Maven 3.8+**
- **PostgreSQL 14+**
- Conexión a Internet (para consumir la API de libros)

## Instalación

1. Clonar este repositorio:
   ```bash
   git clone https://github.com/jamirojuan/literaAlura_challenge.git
   cd literaalura-challenge
   ```

2. Configurar la base de datos PostgreSQL y credenciales en `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/autores
   spring.datasource.username=usuario
   spring.datasource.password=contraseña
   spring.jpa.hibernate.ddl-auto=update
   ```

3. Compilar y ejecutar:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## Ejecución

Al iniciar la aplicación, se presentará un menú en consola con opciones como:
- Buscar libro por título.
- Listar libros por idioma.
- Mostrar autores y sus libros.
- Salir.

Ejemplo de búsqueda:
```
Ingrese el título del libro: Don Quijote
Libro encontrado: Don Quijote de la Mancha - Miguel de Cervantes
```

## Consideraciones técnicas

- La relación **`Libro`-`Autor`** se implementa con `@ManyToOne` y `@JoinColumn(name = "autor_id")` en `Libro`, y `@OneToMany(mappedBy = "autor")` en `Autor`.
- Se define una **restricción única compuesta** (`titulo`, `autor_id`) en la tabla `libros` para evitar duplicados del mismo autor con el mismo título:
  ```sql
  ALTER TABLE libros ADD CONSTRAINT uk_libros_titulo_autor UNIQUE (titulo, autor_id);
  ```
- Los DTOs permiten desacoplar los datos de la API de las entidades persistentes.
- Se manejan casos en los que un libro no tenga autor asignado, asignando un autor genérico ("Desconocido").

## Posibles mejoras

- Implementar una interfaz web con Spring MVC o Thymeleaf.
- Añadir paginación y ordenamiento en consultas.
- Integrar pruebas unitarias y de integración.
- Mejorar el manejo de errores en el consumo de la API.

---

**Autor:** Daniel Orellana  
**Licencia:** MIT
