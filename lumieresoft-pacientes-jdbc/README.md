# LumièreSoft · Módulo de pacientes con JDBC

**Evidencia:** GA7-220501096-AA2-EV01. Codificación de módulos del software
**Aprendiz:** Giselle Andrea Giraldo Culma · Ficha 3389035
**Instructor:** Andrés Felipe Parra Martínez

## Qué hace este proyecto

Este es el módulo de pacientes de LumièreSoft, el software de Lumière Derma Laboratories. Lo construí en Java y lo conecté a MySQL por medio de JDBC. Desde un menú de consola se pueden hacer las cuatro operaciones que pide la evidencia:

| Operación | Opción del menú | Método del DAO |
|---|---|---|
| Inserción | 1. Registrar paciente | `insertar()` |
| Consulta | 2. Listar pacientes y 3. Buscar por documento | `listarTodos()`, `buscarPorDocumento()`, `buscarPorId()` |
| Actualización | 4. Actualizar paciente | `actualizar()` |
| Eliminación | 5. Eliminar paciente | `eliminar()` |

Escogí el módulo de pacientes porque es la base de casi todo el sistema: las citas, los análisis de piel y las fórmulas dependen de que el paciente exista.

## Relación con los artefactos anteriores

- **Diagrama de clases:** la clase `Paciente` tiene los mismos atributos que definí para la entidad paciente (documento, nombres, apellidos, fecha de nacimiento, teléfono, correo, tipo de piel y alergias).
- **Historias de usuario y casos de uso:** cubre el caso "Gestionar pacientes": registrar, consultar, actualizar y eliminar.
- **Plan de trabajo:** uso las tecnologías que seleccioné: Java 17, Maven, MySQL 8 e IntelliJ IDEA, con Git y GitHub para el versionamiento.
- **Estándares de codificación:** apliqué las reglas que definí en la evidencia GA7-220501096-AA1-EV02 (ver abajo).

## Estructura del proyecto

```
lumieresoft-pacientes-jdbc/
├── pom.xml                         (dependencias: conector JDBC de MySQL)
├── database/01-esquema.sql         (crea la base de datos, la tabla y datos de prueba)
└── src/main/java/co/lumiere/soft/
    ├── LumiereSoftApp.java         (clase principal)
    ├── config/ConexionBD.java      (conexión JDBC)
    └── pacientes/
        ├── model/Paciente.java     (entidad)
        ├── dao/PacienteDAO.java    (interfaz con las operaciones CRUD)
        ├── dao/PacienteDAOImpl.java(implementación con JDBC)
        └── vista/MenuPacientes.java(menú de consola)
```

Separé el código por capas: el **modelo** representa los datos, el **DAO** habla con la base de datos y la **vista** habla con el usuario. Así, si después cambio la consola por una página web, el DAO sigue igual.

## Estándares de codificación aplicados

| Elemento | Regla | Ejemplos en el código |
|---|---|---|
| Paquetes | minúsculas, separados por punto, por módulo y capa | `co.lumiere.soft.pacientes.dao` |
| Clases | PascalCase, sustantivo en singular, sufijo según la capa | `Paciente`, `PacienteDAOImpl`, `ConexionBD` |
| Métodos | camelCase, empiezan con verbo | `insertar()`, `buscarPorDocumento()`, `calcularEdad()` |
| Variables | camelCase y descriptivas | `numeroDocumento`, `fechaNacimiento`, `idGenerado` |
| Booleanos | prefijo *tiene*, *es* o *puede* | `tieneAlergias`, `puedeRecibirTratamiento()` |
| Constantes | MAYÚSCULAS con guion bajo | `EDAD_MINIMA_TRATAMIENTO`, `SQL_INSERTAR` |
| Tablas y columnas SQL | snake_case, tablas en plural | `pacientes`, `numero_documento` |

## Cómo funciona la conexión JDBC

1. `ConexionBD.obtenerConexion()` abre la conexión con `DriverManager.getConnection()`.
2. Cada método del DAO prepara una consulta con `PreparedStatement` y los signos `?`. Así nunca pego texto del usuario dentro del SQL, lo que evita la inyección SQL.
3. Las consultas `SELECT` devuelven un `ResultSet`, que convierto en objetos `Paciente` con el método `convertirFila()`.
4. Uso `try-with-resources`, que cierra solo la conexión, la sentencia y el resultado aunque ocurra un error.

## Cómo ejecutarlo

### Opción en mi computador

1. Abrir **MySQL Workbench** y ejecutar `database/01-esquema.sql`.
2. Abrir la carpeta del proyecto en **IntelliJ IDEA** (File → Open). IntelliJ reconoce el `pom.xml` y descarga el conector de MySQL.
3. Si el usuario de MySQL no es `root` sin contraseña, configurar las variables de entorno `LUMIERE_DB_USUARIO` y `LUMIERE_DB_CLAVE` (Run → Edit Configurations → Environment variables). No dejé la contraseña escrita en el código para no subirla al repositorio.
4. Ejecutar la clase `LumiereSoftApp`.

### Opción sin instalar nada: GitHub Codespaces

El repositorio trae una carpeta `.devcontainer` que prepara Java, Maven y MySQL en la nube. Al crear el codespace, la base de datos queda lista. En la terminal:

```bash
cd lumieresoft-pacientes-jdbc
mvn -q compile exec:java
```


## Versionamiento

El proyecto está en un repositorio de GitHub. El enlace está en el archivo `ENLACE_REPOSITORIO.txt` que acompaña esta carpeta.
