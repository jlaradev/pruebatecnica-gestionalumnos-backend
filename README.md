# Backend API - Sistema de Gestión Académica

Este repositorio contiene la API REST desarrollada en Java y Spring Boot para la gestión de alumnos, materias y notas.

## Configuración de Variables de Entorno (.env)

Una vez clonado el repositorio, debe crear un archivo llamado `.env` en la raíz del mismo con el siguiente contenido:

```env
# Puertos Externos
SPRING_LOCAL_PORT=8080

# Credenciales de la Base de Datos
DB_NAME=prueba_db
DB_USER=admin
DB_PASSWORD=ddWRyPIEDWg37jrx
DB_PORT=5432
DB_URI=jdbc:postgresql://localhost:${DB_PORT}/${DB_NAME}
DB_DRIVER=org.postgresql.Driver

FRONTEND_URL=http://localhost:5173
```

## Instrucciones de Despliegue

Para poner en marcha la aplicación, siga estos pasos. Si se encuentra en Windows, asegúrese de ejecutar la terminal con permisos de Administrador para evitar problemas de permisos con Docker.

1. **Clonación del repositorio:** Clone el código fuente en su máquina local.
2. **Creación del archivo .env:** Cree el archivo en la raíz del proyecto con los valores mencionados en la sección anterior. Esto es indispensable para la conexión con la base de datos.
3. **Ejecución con Docker:** Ejecute el comando de levantamiento. Dependiendo de su versión de Docker, el comando puede requerir o no el guion intermedio (`docker-compose` o `docker compose`).

Una vez completado, el servicio estará disponible en `http://localhost:8080`.

## Comandos de Ejecución

A continuación se listan los comandos necesarios para el despliegue:

1. `git clone https://github.com/jlaradev/pruebatecnica-gestionalumnos-backend`
2. `cd pruebatecnica-gestionalumnos-backend`
3. `docker compose up -d --build` (O en su defecto: `docker-compose up -d --build`; las variables de entorno deben haber sido configuradas previamente)

## Información de Endpoints

La API cuenta con los siguientes puntos de acceso:

| Entidad | Método | Endpoint | Acción |
| :--- | :--- | :--- | :--- |
| **Alumnos** | POST | `/api/alumnos` | Crear un nuevo alumno |
| | GET | `/api/alumnos` | Obtener lista de alumnos |
| | GET | `/api/alumnos/{id}` | Obtener detalle de un alumno |
| | PUT | `/api/alumnos/{id}` | Actualizar datos de un alumno |
| | DELETE | `/api/alumnos/{id}` | Eliminar un alumno |
| **Materias** | POST | `/api/materias` | Crear una nueva materia |
| | GET | `/api/materias` | Obtener lista de materias |
| | GET | `/api/materias/{id}` | Obtener detalle de una materia |
| | PUT | `/api/materias/{id}` | Actualizar datos de una materia |
| | DELETE | `/api/materias/{id}` | Eliminar una materia |
| **Notas** | POST | `/api/notas` | Registrar una calificación |
| | GET | `/api/notas/alumno/{id}` | Consultar notas por alumno |

## Información Adicional

El archivo de respaldo de la base de datos (`.dump`) necesario para la prueba se encuentra en la carpeta `/db_data`, la importación de información del respaldo se ejecuta de forma automática durante el despliegue. El sistema está configurado para exponerse por el puerto 8080 una vez los contenedores estén en ejecución.
