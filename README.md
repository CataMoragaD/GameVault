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
