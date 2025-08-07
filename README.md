# 📚 Literalura

**Literalura** es una aplicación de consola en Java que permite consultar, almacenar y explorar un catálogo de libros y autores utilizando la API pública de [Gutendex](https://gutendex.com/).

El proyecto fue desarrollado como parte de un desafío de aprendizaje con Java 17 y Spring Boot.

---

## 🚀 Funcionalidades

✔️ Buscar libros por título desde la API Gutendex  
✔️ Guardar libros y sus autores en una base de datos PostgreSQL  
✔️ Listar libros almacenados  
✔️ Filtrar libros por idioma  
✔️ Listar autores  
✔️ Buscar autores vivos en un año específico  
✔️ Mostrar estadísticas de cantidad de libros por idioma  

---

## 🛠️ Tecnologías utilizadas

- Java 17 ☕  
- Spring Boot 3  
- Spring Data JPA  
- PostgreSQL 🐘  
- Jackson (para parseo de JSON)  
- Gutendex API (https://gutendex.com/books)  
- Maven (gestión de dependencias)

---

## ⚙️ Requisitos

- Java 17+
- Maven
- PostgreSQL

---

## 🗃️ Configuración de la base de datos

1. Asegurate de tener PostgreSQL instalado y en funcionamiento
2. Creá una base de datos llamada `literalura`:
```sql
CREATE DATABASE literalura;
```

3. En el archivo src/main/resources/application.properties, colocá tus credenciales:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

---

## 📦 Cómo ejecutar el proyecto
1. Cloná el repositorio:
  ```
git clone https://github.com/tu-usuario/literalura.git
cd literalura

 ```

2. Ejecutá la aplicación con Maven:
 ```
./mvnw spring-boot:run
 ```
---
## 🖥️ Menú principal
 ```
📚 === Catálogo de Libros ===
1 - Buscar libro por título
2 - Mostrar libros buscados
3 - Mostrar libros por idioma
4 - Mostrar autores buscados
5 - Buscar autores vivos en un año
6 - Mostrar estadísticas de libros por idioma
0 - Salir
 ```

---
## 🔗 API utilizada
📚 [Gutendex API](https://gutendex.com/)
Una API pública para acceder a los libros del [Proyecto Gutenberg](https://www.gutenberg.org/)
