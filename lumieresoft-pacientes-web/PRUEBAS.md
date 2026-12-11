# Casos de prueba · Módulo de pacientes web

Estas son las pruebas funcionales del módulo. Cada caso dice qué hacer y qué debe pasar.

| N.º | Caso | Pasos | Método | Resultado esperado |
|---|---|---|---|---|
| CP01 | Listar pacientes | Abrir `/pacientes` | GET | Se muestra la tabla con los 3 pacientes de prueba del script SQL. |
| CP02 | Buscar por documento existente | Escribir `1012345678` y pulsar Buscar | GET | Aparece solo Laura Gómez Ruiz y la URL incluye `?documento=1012345678`. |
| CP03 | Buscar documento inexistente | Escribir `999999` y pulsar Buscar | GET | Aparece el mensaje "No hay pacientes para mostrar". |
| CP04 | Registrar paciente válido | Pulsar "Registrar paciente", llenar todos los campos y enviar | POST | Vuelve a la lista con el mensaje "El paciente se registró correctamente". |
| CP05 | Registrar con datos inválidos | Escribir letras en el documento y una fecha futura | POST | El formulario se mantiene con los datos y muestra los errores. |
| CP06 | Registrar documento repetido | Registrar otro paciente con `1012345678` | POST | Aparece "Ya existe un paciente con el documento 1012345678". |
| CP07 | Editar paciente | Pulsar "Editar", cambiar el teléfono y guardar | GET y POST | La lista muestra el teléfono nuevo y el mensaje de actualización. |
| CP08 | Eliminar paciente | Pulsar "Eliminar" y confirmar | POST | El paciente desaparece de la lista con el mensaje "El paciente se eliminó". |
| CP09 | Cancelar eliminación | Pulsar "Eliminar" y cancelar | — | No se envía nada y el paciente sigue en la lista. |
| CP10 | Base de datos apagada | Detener MySQL y abrir `/pacientes` | GET | Se muestra la página de error con la explicación, no una pantalla técnica. |
