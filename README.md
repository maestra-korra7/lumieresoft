# LumièreSoft

Software de gestión de **Lumière Derma Laboratories Colombia S.A.S.**
Aprendiz: Giselle Andrea Giraldo Culma · SENA, Tecnólogo en Análisis y Desarrollo de Software · Ficha 3389035

## Contenido del repositorio

| Carpeta | Evidencia | Descripción |
|---|---|---|
| `lumieresoft-pacientes-jdbc` | GA7-220501096-AA2-EV01 | Módulo de pacientes en Java con conexión JDBC a MySQL (registrar, consultar, actualizar y eliminar). |
| `lumieresoft-pacientes-web` | GA7-220501096-AA2-EV02 | El mismo módulo en versión web, con formularios HTML, servlets (GET y POST) y JSP. |
| `.devcontainer` | — | Configuración para ejecutar todo en GitHub Codespaces sin instalar nada en el computador. |

## Ejecutar en GitHub Codespaces

1. Botón verde **Code → Codespaces → Create codespace on main**.
2. Esperar a que termine de preparar el entorno. Se crea sola la base de datos `lumieresoft` con tres pacientes de prueba y la versión web arranca automáticamente.
3. Cuando aparezca el aviso del puerto 8080, pulsar **Open in Browser**. Se abre la lista de pacientes.
4. Comandos manuales, si se necesitan:

```bash
# Versión web (servlets y JSP)
cd lumieresoft-pacientes-web
mvn package cargo:run
# Abrir el puerto 8080

# Versión de consola (JDBC)
cd lumieresoft-pacientes-jdbc
mvn -q compile exec:java

# Ver la tabla en MySQL
mysql -h 127.0.0.1 -u root lumieresoft -e "SELECT * FROM pacientes;"
```

Cada carpeta tiene su propio README con la explicación del código.
