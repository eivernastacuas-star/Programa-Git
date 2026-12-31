# Sistema de Gestión Ganadera Web — GA7-220501096-AA2-EV02

Módulo Java web para registrar, consultar, actualizar y eliminar animales. Incluye formulario HTML/JSP, servlet con métodos GET y POST, DAO JDBC y base de datos SQLite.

## Requisitos
- JDK 17 o superior
- Maven
- Apache Tomcat 10.1 o compatible con Jakarta Servlet 6

## Construir
Abre una terminal en esta carpeta (donde está `pom.xml`) y ejecuta:

```powershell
mvn clean package
```

El archivo `target/sistema-ganadero-web.war` se crea para desplegarlo en Tomcat. Copia ese WAR a la carpeta `webapps` de Tomcat, inicia Tomcat y visita `http://localhost:8080/sistema-ganadero-web/`.

Si ya había una versión desplegada, detén Tomcat, reemplaza el WAR y elimina la carpeta expandida `webapps/sistema-ganadero-web` para que Tomcat extraiga la versión nueva al iniciar.

La base SQLite `sistema_ganadero_web.db` se crea al iniciar el módulo; guarda los registros localmente en el directorio de ejecución del servidor.

## Prueba manual sugerida
1. Abre el módulo y registra un animal con identificación, raza, sexo y fecha.
2. Comprueba que aparezca en la tabla.
3. Modifica un dato y usa **Actualizar**.
4. Elimina el registro y confirma el diálogo.
5. Comprueba la validación de campos requeridos dejando uno vacío.

Para la evidencia, toma capturas reales de la aplicación ejecutándose y del proyecto en VS Code. Agrega el enlace del repositorio en `REPOSITORIO.txt` una vez publicado el código.
