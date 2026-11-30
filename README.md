# Focus App — módulo web de sesiones
Evidencia GA7-220501096-AA2-EV02 | Jefferson Delgado

Módulo académico web de gestión de sesiones. Reutiliza el modelo, DAO y conexión JDBC de EV01. No implementa el bloqueo de aplicaciones Android. La arquitectura previa contempla gestor de sesiones y persistencia local; esta variante web conserva esos componentes en el servidor.

## Ejecución
Requisitos: JDK 17 o 21, Maven 3.9 y Apache Tomcat 10.1 (Jakarta Servlet 6). No usar Tomcat 9.
1. Desde FocusAppWeb ejecutar `mvn clean verify`.
2. Copiar `target/focusapp.war` a la carpeta `webapps` de Tomcat.
3. Iniciar Tomcat (`bin/startup.sh` en macOS/Linux o `bin/startup.bat` en Windows).
4. Abrir http://localhost:8080/focusapp/ . La base se crea en `~/.focusapp-web/focusapp.db`.

## Arquitectura
HTML/JSP → SesionServlet → SesionDAO → ConexionBD → SQLite. GET consulta y muestra la vista; POST registra, actualiza y elimina. JSP utiliza EL, JSTL, c:forEach, c:if y c:out. Las consultas parametrizadas evitan inyección SQL. La interfaz es una demostración local sin autenticación; no desplegar públicamente sin controles de acceso y CSRF.

## Pruebas
`mvn test` ejecuta pruebas JUnit de CRUD y validación. Ver PRUEBAS.md para pruebas manuales. No se ha ejecutado Maven/Tomcat en el entorno de generación.

## Repositorio
Crear un repositorio vacío en GitHub, luego ejecutar desde esta carpeta:
```
git remote add origin URL_REAL_DEL_REPOSITORIO
git push -u origin main
```
Copiar la URL real al archivo EnlaceRepositorio.txt ubicado fuera del proyecto.
