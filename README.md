# Estampados Simon — Backend independiente

Java 21, Spring Boot, Maven, MySQL y Docker Compose.

## Inicio (PowerShell)

```powershell
Copy-Item .env.example .env
```
Edita .env y establece tres secretos propios. Luego:

```powershell
docker compose up --build -d
```
API: http://localhost:8080/api/health
Productos: http://localhost:8080/api/productos

Abre pom.xml en NetBeans o IntelliJ. Para conectar el frontend separado, configura el proxy de Vite para /api hacia http://localhost:8080, conservando el prefijo /api. No ejecutes el antiguo servidor Node.js.

Administrador predeterminado: `admin@duoc.cl`, contraseña `1234`. Se crea al iniciar si el correo no existe. No modifica cuentas existentes. Solo para desarrollo; no usar estas credenciales en producción.

`docker compose logs -f backend` muestra los registros. `docker compose down` detiene los servicios sin borrar datos. No uses `down -v` salvo que quieras borrar la base. El volumen comienza vacío.

Estado: implementación inicial, sin verificación de compilación ni ejecución Docker. Pendientes validaciones completas, límites de solicitudes, detección binaria de imágenes y limpieza de imágenes huérfanas. No desplegar públicamente sin pruebas y endurecimiento.

## Catálogo inicial
Spring Boot ejecuta data.sql al iniciar. Se incluyen 18 productos de ejemplo en CLP, con imágenes SVG de marcador y categorías propuestas: poleras, polerones, tazones, gorras, bolsos y accesorios. Ajusta los identificadores al frontend si difieren. El marcador catalogo_inicial evita volver a crear productos eliminados. No es necesario borrar el volumen MySQL.
