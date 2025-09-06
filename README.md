# 📖 GUÍA RAPIDA DEL PROYECTO: PROCEDIMIENTOS ALMACENADOS EN JAVA Y POSTGRESQL 📦
Este proyecto es una aplicación de escritorio simple construida con **Java Swing** y **JDBC** que demuestra el uso de 
procedimientos almacenados para la gestión de datos. La aplicación permite listar e insertar registros de personas en 
una base de datos PostgreSQL, garantizando la separación de la lógica de negocio y la interfaz de usuario.

Este repositorio es de carácter **Educativo** con fines de estudio sobre la iniciación del aprendizaje del lenguaje
de **Java** con **SQL**.

_Autor: Saul Echeverri_   
_Edición: 2025_

<img src="img/interfaz.png" width="300px" alt="Portada del Proyecto">

## Comenzando 🚀
Este proyecto es una aplicación **Java Swing** para listar y registro de usuarios con persistencia en base de datos PostgreSQL.

Diseñado con fines educativos para practicar **GUI con Java**, conexión con bases de datos mediante JDBC con 
procedimientos almacenados y estructura básica de proyectos en IntelliJ IDEA.

Se basa en el curso de **Java y MySQL** de **La Tecnologia Avanza de Cristian** publicado en
la plataforma de Youtube

Este repositorio es de carácter **Educativo** con fines de estudio sobre la iniciación del lenguaje **java** y aprendizaje 
de la **integración con bases de datos con SQL**.

---
## 1. REQUISITOS DEL SISTEMA ⚙️
Para ejecutar este proyecto, necesitas tener instalados los siguientes componentes:

### Instalación 🔧

A continuación, se describen los pasos para configurar y ejecutar este proyecto Java en tu entorno de desarrollo.

#### Requisitos Previos
Antes de comenzar, asegúrate de tener los siguientes requisitos previos en tu sistema:

- **IntelliJ IDEA** (u otro IDE compatible con Java)
- **Conexión a Internet** para descargar dependencias vía Maven
- **Java Development Kit (JDK):** Debes tener instalado Java Development Kit (JDK) en tu sistema. Este proyecto requiere
  JDK 17 o una versión superior. Puedes descargar y configurar JDK desde el sitio oficial de [Oracle](https://www.oracle.com/java/technologies/javase-downloads.html) o [OpenJDK](https://adoptopenjdk.net/).

  Para verificar si Java está instalado, puedes abrir una terminal y ejecutar el siguiente comando:

   ```shell
   java -version

- **PostgreSQL**: Asegúrate de tener PostgreSQL instalado en tu sistema. Puedes obtener más información en su [sitio oficial](https://www.postgresql.org/download/).
- **Driver JDBC para PostgreSQL**: La dependencia necesaria para que la aplicación Java se conecte a la base de datos.
  Si usas Maven, asegúrate de tener la siguiente dependencia en tu pom.xml:

    ```xml
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.5.4</version>
    </dependency>
    ```
- **Git**: instalalo en su sitio oficial [Git](https://git-scm.com/) si deseas clonar el repositorio.


#### Clonar el Repositorio

Para comenzar, clona este repositorio en tu máquina local usando Git:

```shell
git clone https://github.com/saulolo/stored-procedures.git
```

## Despliegue 📦

En esta sección, se proporcionan instrucciones y notas adicionales sobre cómo llevar tu proyecto a un entorno de
producción o cómo desplegarlo para su uso.

### Despliegue Local 🏠

Si deseas ejecutar tu proyecto en tu propio entorno local para pruebas o desarrollo, sigue estos pasos generales:

1. **Configura PostgreSQLs**: Asegúrate de tener una base de datos PostgreSQL funcionando. Crea una base de datos con
   el nombre `bd_person_la_tec_avanz` con una tabla `registros(id integer, usuario varchar, contrasena varchar)`

2. **Verificar**: que el archivo `Conexion.java` tiene la URL correcta: `bd_person_la_tec_avanz`.
```java
jdbc:postgresql://localhost:5432/bd_person_la_tec_avanz
```
3. **Configuración de Variables de Entorno**: Asegúrate de que tu sistema tenga configuradas las variables de entorno JAVA_HOME y PATH para que apunten a
   tu instalación de JDK.

4. **Compilación y Ejecución**: Para compilar y ejecutar el proyecto localmente usando Maven ejecuta el siguiente comando:
```shell
mvn clean install
```
5. **Ejecución**: Ejecutar la clase `Main.java` que lanza la ventana del **usuario**.

6. **Ingresar**: Listar usuarios y luego ingresa los datos solicitados en el apartado del registro para ingresar un nuevo 
usuario.

El proyecto se ejecutará en tu servidor local en http://localhost:8080.

### 🧩 Script SQL para la Base de Datos

- Este proyecto incluye un archivo SQL que crea la base de datos y la tabla necesarias para el registro de usuarios.

📄 **Archivo incluido:**  
`src/main/resources/db_sql/bd_person_la_tec_avanz.sql`
- Tambien inculye un archivo con las funciones creadas para los procedimientos almacenados asu como queries de interes.
  `src/main/resources/db_sql/queries.sql`

🔧 **¿Qué hace este script?**

- Crea la base de datos `bd_person_la_tec_avanz` si no existe.
- Crea la tabla `registros` con los campos:
    - `id` (entero, clave primaria)
    - `usuario` (cadena única)
    - `contrasena` (cadena únicas)
- Añade una restricción `UNIQUE` al campo `usuario` para evitar duplicados.

📌 **Instrucciones para ejecutarlo desde DBeaver (PostgreSQL):**

1. Abre DBeaver y conéctate a tu servidor de PostgreSQL.
2. Si no existe la base de datos `bd_person_la_tec_avanz`, créala:
- Haz clic derecho sobre el servidor > **Create > Database**
- Nómbrala: `bd_person_la_tec_avanz`

3. Haz clic derecho sobre la nueva base de datos > **SQL Editor > Open SQL Script**

4. Copia y pega el contenido del archivo `bd_person_la_tec_avanz.sql` o ábrelo desde el explorador con `File > Open File`.

5. Ejecuta el script completo haciendo clic en el botón ▶️ o presionando `Ctrl + Enter`.

📝 **Ejemplo del contenido del archivo `.sql`:**

```sql
-- Crear la base de datos (si aún no la has creado desde DBeaver)
-- CREATE DATABASE bd_person_la_tec_avanz;

-- Conectar a la base de datos
-- \c bd_person_la_tec_avanz

-- Crear tabla 'registros'
CREATE TABLE IF NOT EXISTS registros (
    id SERIAL PRIMARY KEY,
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contrasena VARCHAR(50) NOT NULL
);
```



---
## 2. ESTRUCTURA DEL PROYECTO 🏗️
El proyecto sigue una arquitectura Model-View-Controller (MVC) básica para organizar las responsabilidades de cada clase, 
lo que facilita el mantenimiento y la escalabilidad.

- `org.educatiom.main`: 
    -   `org.educatiom.main`: El punto de entrada de la aplicación. Es responsable de iniciar la interfaz de usuario en 
  el hilo de Swing.
  
-   `data:`
    -  `Conexion.java`: La capa de acceso a datos. Utiliza el patrón Singleton para asegurar una única instancia de 
    conexión a la base de datos.
    - `GestorPersonas.java`: La capa de lógica de negocio. Contiene los métodos que interactúan con la base de datos a 
    través de los procedimientos almacenados, como listar e insertar personas.
- `org.educatiom.models`:
    -  `Persona.java`: La clase modelo. Representa la entidad de datos "Persona" con sus atributos (ID, usuario y contraseña
- `org.educatiom.view`:
    -  `Procedures.java`: La capa de la vista. Contiene toda la lógica de la interfaz de usuario (GUI) construida con 
    Java Swing. Es responsable de recibir la entrada del usuario y mostrar los resultados, delegando las operaciones de 
    datos al `GestorPersonas`.


---

  
---
## 3. CONFIGURACIÓN DE LA BASE DE DATOS 💾
El proyecto asume una configuración específica de la base de datos para funcionar.
- Nombre de la Base de Datos: `bd_person_la_tec_avanz`
- Usuario: `???`
- Contraseña: `???`
- Tabla: `persona` con las columnas: `id`, `usuario`, `contrasena`.

---
## 4. PROCEDIMIENTOS ALMACENADOS 🗃️
La aplicación se comunica con la base de datos a través de los siguientes procedimientos almacenados en PostgreSQL. Debes crear estos procedimientos antes de ejecutar la aplicación.
- Procedimiento para Listar Personas:
  - Nombre: `listarpersonas()`
  - Función: Retorna un resultado con todos los registros de la tabla `persona`.
- Procedimiento para Insertar Personas:
  - Nombre: `insertarPersonas(p_id, p_usuario, p_contrasena)`
  - Función: Inserta una nueva fila en la tabla `persona` con los valores proporcionados.

---
## 5. CÓMO EJECUTAR EL PROYECTO ▶️
1. **Clonar el repositorio**: Si el código está en un repositorio, clónalo en tu máquina local. 
2. **Configurar la base de datos**: Asegúrate de que la base de datos, la tabla y los procedimientos almacenados existan en 
tu entorno de PostgreSQL, según las especificaciones de la sección 3 y 4.
3. **Abrir en tu IDE**: Importa el proyecto en tu IDE preferido (como IntelliJ IDEA, Eclipse o VS Code).
4. **Ejecutar la clase Main.java**: Simplemente ejecuta el método main para iniciar la aplicación de escritorio.

---
### METADATOS DEL DOCUMENTO 📄

| Campo           | Detalles                                                                  |
| :-------------- |:--------------------------------------------------------------------------|
| **Título** | GUÍA RAPIDA DEL PROYECTO: PROCEDIMIENTOS ALMACENADOS EN JAVA Y POSTGRESQL |
| **Autor(es)** | Saul Echeverri                                                            |
| **Versión** | 1.0.0                                                                     |
| **Fecha de Creación** | 05 de Septiembe de 2025                                                   |
| **Última Actualización** | 05 de Septiembe de 2025                                                   |
| **Notas Adicionales**  | Documento base para referencia rápida de los Procedimientos Almacenados.  |

---

