# Plan de pruebas funcionales

| Caso | Acción | Resultado esperado | Estado |
|---|---|---|---|
| P01 | GET /sesiones | Historial visible | Pendiente de ejecución |
| P02 | POST crear actividad Java, 25 min, fecha válida | Registro visible tras redirección | Pendiente |
| P03 | POST actualizar a 45 min | Registro actualizado | Pendiente |
| P04 | POST eliminar | Registro ausente | Pendiente |
| P05 | POST duración 0 (petición directa) | HTTP 400, sin inserción | Pendiente |
| P06 | Reiniciar Tomcat | Registros conservados | Pendiente |
| P07 | Actividad con etiquetas HTML | Texto escapado, sin ejecución | Pendiente |

Pruebas automatizadas: SesionDAOTest (ciclo CRUD y validación). Registrar resultados reales después de ejecutar Maven y Tomcat.
