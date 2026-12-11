# GameVault

Aplicación JavaFX para la gestión de videojuegos y proveedores.

## Ejecución

Requiere JDK 21, MySQL Server y acceso a las dependencias Maven. Ejecutar `scripts/gamevault.sql` en una base de pruebas: el script elimina y recrea gamevault. La conexión se configura en `ConexionBD.java` (localhost:3306, root, contraseña vacía por defecto). No publicar credenciales reales.

Desde PowerShell en la carpeta que contiene pom.xml:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd javafx:run
```

## Arquitectura

FXML → MainController → Repository → interfaz DAO → implementación DAO → MySQL.
El modelo contiene Videojuego, JuegoNuevo, JuegoUsado y Proveedor.
El MER está en docs/MER_GameVault.svg.

## Pruebas manuales antes de entregar

1. Abrir la aplicación y comprobar los datos iniciales.
2. Registrar un proveedor de prueba y un videojuego NEW o USD con código libre.
3. Editar el precio, comprobar búsqueda por título y filtros por plataforma.
4. Cerrar y volver a abrir; verificar que los cambios persisten.
5. Eliminar el videojuego de prueba y comprobar que no reaparece.
6. Probar precio inválido, código duplicado y campos vacíos.

## Entrega

Incluir historial Git real de ambos integrantes, script SQL, MER y enlace público del repositorio. No incluir target ni credenciales reales.

## Configuración de la base de datos

1. Iniciar MySQL Server.
2. Abrir MySQL Workbench.
3. Ejecutar el script gamevault.sql en una base de pruebas.
4. Verificar las tablas y los registros.
5. Revisar los parámetros en ConexionBD.java.

## Solución de problemas

- Verificar las credenciales de MySQL.
- Comprobar la instalación de JDK 21.
- Revisar la conexión a Internet para Maven.
- Comprobar los registros de la base de datos.

## Credenciales de MySQL

Configurar la variable de entorno GAMEVAULT_DB_PASSWORD con la contraseña local de MySQL antes de ejecutar la aplicación. No almacenar contraseñas en el código fuente.
