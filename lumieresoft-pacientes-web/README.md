# LumièreSoft · Módulo de pacientes web (Servlets y JSP)

**Evidencia:** GA7-220501096-AA2-EV02. Módulos de software codificados y probados
**Aprendiz:** Giselle Andrea Giraldo Culma · Ficha 3389035
**Instructor:** Andrés Felipe Parra Martínez

## Qué hace este proyecto

En la evidencia anterior construí el módulo de pacientes con JDBC y un menú de consola. Aquí lo llevé a la web: el usuario trabaja desde el navegador con formularios HTML, un **servlet** recibe las peticiones y unas páginas **JSP** muestran la información. Reutilicé el mismo modelo (`Paciente`) y el mismo DAO, así que la conexión a MySQL sigue funcionando igual.

## Cómo uso GET y POST

| Acción | Método | Por qué |
|---|---|---|
| Ver la lista de pacientes | GET | Solo consulta datos. |
| Buscar por documento | GET | Es una consulta; el documento queda en la URL y se puede volver a abrir. |
| Abrir el formulario de registro o edición | GET | Solo muestra una página. |
| Registrar o actualizar un paciente | POST | Cambia datos; la información viaja en el cuerpo de la petición y no en la URL. |
| Eliminar un paciente | POST | Cambia datos; así no se borra nada con solo abrir un enlace. |

Después de guardar o eliminar, el servlet hace una **redirección** a la lista (patrón POST-Redirect-GET). Así, si el usuario recarga la página, el formulario no se envía dos veces.

## Elementos de JSP que utilicé

| Elemento | Dónde | Para qué |
|---|---|---|
| Directiva `page` | `encabezado.jspf`, `index.jsp` | Define la codificación UTF-8 de la página. |
| Directiva `taglib` | `encabezado.jspf` | Activa las etiquetas JSTL (`c:`). |
| Directiva `include` | todas las vistas | Reutiliza el encabezado y el pie en cada página. |
| Scriptlet `<% %>` | `index.jsp` | Redirige al servlet de pacientes. |
| Expresión `<%= %>` | `pie.jspf` | Muestra el año actual. |
| Lenguaje de expresiones `${ }` | todas las vistas | Muestra los datos que envía el servlet. |
| JSTL `c:forEach`, `c:if`, `c:choose`, `c:out`, `c:set` | `lista.jsp`, `formulario.jsp` | Recorre la lista, muestra mensajes y protege los datos al imprimirlos. |
| Comentarios JSP `<%-- --%>` | `lista.jsp`, `formulario.jsp` | Explican partes de la vista sin que lleguen al navegador. |

## Estructura del proyecto

```
lumieresoft-pacientes-web/
├── pom.xml
├── database/01-esquema.sql
└── src/main/
    ├── java/co/lumiere/soft/
    │   ├── config/ConexionBD.java
    │   └── pacientes/
    │       ├── controller/PacienteServlet.java   (recibe GET y POST)
    │       ├── dao/PacienteDAO.java
    │       ├── dao/PacienteDAOImpl.java          (CRUD con JDBC)
    │       └── model/Paciente.java
    └── webapp/
        ├── index.jsp
        ├── css/estilos.css                       (colores azules de Lumière)
        └── WEB-INF/
            ├── web.xml
            ├── includes/encabezado.jspf, pie.jspf
            └── vistas/
                ├── error.jsp
                └── pacientes/lista.jsp, formulario.jsp
```

Las JSP están dentro de `WEB-INF` para que nadie las abra directamente desde el navegador: siempre pasan primero por el servlet, que es el que prepara los datos.

## Relación con los artefactos anteriores

- **Prototipos:** las pantallas siguen la línea de los prototipos HTML de LumièreSoft, con los colores azules de la marca.
- **Diagrama de clases e historias de usuario:** la entidad `Paciente` y las operaciones registrar, consultar, actualizar y eliminar.
- **Plan de trabajo:** Java 17, Maven, MySQL, IntelliJ IDEA, Apache Tomcat y Git con GitHub.
- **Estándares de codificación:** paquetes en minúsculas, clases en PascalCase, métodos que empiezan con verbo (`listarPacientes`, `guardarPaciente`), variables descriptivas y clases CSS con el prefijo `lm-`.

## Validaciones

Antes de guardar, el servlet revisa que todos los campos estén llenos, que el documento tenga solo números, que el correo tenga un formato válido y que la fecha de nacimiento no sea futura. Si el documento ya existe en la base de datos, muestra un mensaje en vez de un error. Los datos se imprimen con `c:out` para evitar que alguien inyecte código HTML.

## Cómo ejecutarlo

### Opción en mi computador

1. Ejecutar `database/01-esquema.sql` en **MySQL Workbench**.
2. Abrir el proyecto en **IntelliJ IDEA** (File → Open) para que descargue las dependencias del `pom.xml`.
3. Instalar el plugin **Smart Tomcat** en IntelliJ y crear una configuración que apunte a **Apache Tomcat 10.1**, con el contexto `/lumieresoft-pacientes`. También se puede ejecutar `mvn package cargo:run`, que descarga Tomcat solo.
4. Si MySQL no usa `root` sin contraseña, definir las variables de entorno `LUMIERE_DB_USUARIO` y `LUMIERE_DB_CLAVE` en la configuración de Tomcat.
5. Ejecutar y abrir `http://localhost:8080/lumieresoft-pacientes/pacientes`.

Las pruebas que hay que hacer están en `PRUEBAS.md`.

### Opción sin instalar nada: GitHub Codespaces

El repositorio trae una carpeta `.devcontainer` que prepara Java, Maven y MySQL en la nube. Al crear el codespace, la base de datos queda lista. En la terminal:

```bash
cd lumieresoft-pacientes-web
mvn package cargo:run
```

Maven descarga Tomcat 10.1 y despliega la aplicación en la raíz del puerto 8080. En Codespaces este comando se ejecuta solo al abrir el entorno.


## Versionamiento

El proyecto está en un repositorio de GitHub. El enlace está en el archivo `ENLACE_REPOSITORIO.txt` que acompaña esta carpeta.
