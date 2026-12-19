# Sistema de Inventario de Bicicletas

Aplicación de escritorio desarrollada en Java y JavaFX para administrar el inventario de bicicletas convencionales y eléctricas de una tienda.

El sistema permite registrar, consultar, modificar y eliminar bicicletas, almacenando la información en una base de datos Oracle.

## Tecnologías utilizadas

- **Java 21:** lenguaje de programación.
- **JavaFX 21:** desarrollo de la interfaz gráfica.
- **Maven:** gestión de dependencias y ejecución del proyecto.
- **Oracle Database XE:** sistema de gestión de base de datos.
- **JDBC:** conexión entre Java y Oracle.
- **Gson:** biblioteca utilizada en el proyecto, si corresponde a la configuración actual.
- **Arquitectura MVC:** separación entre modelo, vista y controlador.
- **DAO y Repository:** organización de la persistencia de datos.

## Requisitos previos

Antes de ejecutar el proyecto, es necesario contar con:

1. Java JDK 21.
2. Oracle Database XE instalado y en funcionamiento.
3. Oracle SQL Developer para administrar la base de datos.
4. IntelliJ IDEA o un entorno compatible con Maven.
5. Acceso a la base de datos Oracle.

## Configuración de la base de datos

### 1. Iniciar Oracle Database

Verificar que el servicio de Oracle Database XE esté iniciado.

La aplicación utiliza la siguiente dirección de conexión:

- **Host:** localhost
- **Puerto:** 1521
- **Servicio/SID:** XE

La URL JDBC utilizada por el proyecto es:

`jdbc:oracle:thin:@localhost:1521:xe`

### 2. Crear la estructura de la base de datos

1. Abrir Oracle SQL Developer.
2. Crear o seleccionar una conexión con el usuario de Oracle que se utilizará para el proyecto.
3. Conectarse a la base de datos XE.
4. Abrir el archivo `src/main/resources/sql/crear_bicicletas.sql`.
5. Ejecutar el script para crear la tabla `BICICLETAS` y la secuencia `SEQ_BICICLETAS`.

**Importante:** el script debe ejecutarse una sola vez por esquema. Si la tabla y la secuencia ya existen, no es necesario volver a crearlas.

### 3. Configurar las credenciales

El proyecto utiliza variables de entorno para evitar almacenar las credenciales directamente en el código fuente.

Es necesario configurar las siguientes variables en Windows:

| Variable | Valor |
|---|---|
| `ORACLE_USER` | Usuario propietario de la tabla y secuencia |
| `ORACLE_PASSWORD` | Contraseña correspondiente a ese usuario |

Para configurarlas:

1. Buscar en Windows: **Editar las variables de entorno de esta cuenta**.
2. Entrar en **Variables de usuario**.
3. Seleccionar **Nueva**.
4. Crear `ORACLE_USER` y asignarle el usuario de Oracle.
5. Repetir el procedimiento para `ORACLE_PASSWORD`, asignándole la contraseña.
6. Guardar los cambios y reiniciar IntelliJ IDEA para que reconozca las variables.

No se deben subir contraseñas reales al repositorio.

## Ejecución del proyecto

1. Clonar el repositorio.
2. Abrir el proyecto desde IntelliJ IDEA.
3. Esperar a que Maven descargue las dependencias.
4. Verificar que las variables de entorno estén configuradas.
5. Abrir la ventana Maven de IntelliJ IDEA.
6. Ejecutar el objetivo `javafx:run`.

También se puede iniciar desde una terminal con Maven instalado y configurado en el PATH:

```bash
mvn javafx:run
```

## Funcionalidades principales

- Registro de bicicletas convencionales y eléctricas.
- Consulta del inventario.
- Búsqueda de bicicletas por código o modelo.
- Modificación de bicicletas registradas.
- Eliminación con confirmación.
- Visualización del tipo de bicicleta y su tarifa de arriendo.

## Modelo de bicicletas

El sistema utiliza una clase abstracta `Bicicleta`, de la cual heredan dos subclases:

- **Convencional:** incorpora el atributo `marchas` y una tarifa de $2.000 por hora.
- **Electrica:** incorpora el atributo `autonomiaKm` y una tarifa de $3.000 por hora.

Ambos tipos se administran mediante una misma tabla en Oracle.

## Estructura del proyecto

```text
InventarioBicicletas/
├── src/
│   └── main/
│       ├── java/
│       │   └── cl/duoc/bicicletas/
│       │       ├── app/
│       │       ├── controller/
│       │       ├── dao/
│       │       ├── database/
│       │       ├── exception/
│       │       ├── model/
│       │       └── repository/
│       └── resources/
│           ├── cl/duoc/bicicletas/view/
│           └── sql/
│               └── crear_bicicletas.sql
├── documentacion/
│   └── modelo-datos/
├── pom.xml
└── README.md
```

## Documentación

Dentro de la carpeta `documentacion/modelo-datos` se encuentra el Modelo Entidad-Relación (MER) y el archivo editable generado mediante Oracle SQL Developer Data Modeler.

El script de creación de la base de datos se encuentra en `src/main/resources/sql/crear_bicicletas.sql`.

## Persistencia de datos

La aplicación utiliza JDBC para comunicarse con Oracle. Las operaciones de acceso a datos están organizadas mediante una interfaz DAO y una capa Repository, manteniendo separada la persistencia de la lógica del controlador.

Anotacion: Este ReadMe ha sido editado con ayuda de la IA, para hacerlo esteticamente mejor y que tenga una explicacion mas detallada, se le dio las indicaciones a la IA junto con la informacion necesaria para agregar al mismo.
