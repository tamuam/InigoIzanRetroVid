# 1. Tematica  y autores

La tematica elegida es RetroVid

- Izan Acon - GitHub: 'tamuam'
- Iñigo Garcia - GitHub: 'InigoGBC'



# 2. Capturas de la aplicacion

## Ventana Principal - Tema Claro
![Ventana principal en tema claro](img/claro.png)


## Ventana Principal - Tema Oscuro
![Ventana principal en tema oscuro](img/oscuro.png)

## Dialogos de gestión
   
![Ventana principal diferenciadora1](img/peli.png)
![Ventana principal diferenciadora2](img/valoracion.png)

## Funcionalidad diferenciadora
   
![Ventana principal diferenciadora](img/diferenciadora.png)
![Ventana principal diferenciadora](img/t.png)

# 3. Requisitos del sistema

- **Instalador Windows 10/11 64 bits** no requiere tener Java instalado previamente.
- **Ejecucion mediante un archivo JAR:** requiere **Java 21** instalado y ejecutado en el sistema
- **Espacio en disco:** Se recomienda contar con al menos **150 MB libres**
- **Permisos:** Permisos de usuario estándar

# 4. Instalacion paso a paso

# 5. Uso rapido

1. **Arranque y base de datos:** Al iniciar **RetroVid**, se crea automáticamente la base de datos local en `<HOME>/.retrovid/retrovid.db` junto con el esquema y los datos iniciales si no existían previamente.

2. **Navegación y consulta:** Muévete entre las pestañas de la ventana principal (**Socios**, **Películas**, **Alquileres**, **Valoraciones**, etc.), ordena las columnas haciendo clic en sus cabeceras y utiliza el buscador para filtrar registros en tiempo real.

3. **Gestión de registros:** Selecciona una fila para ver su detalle y usa las opciones del menú, la barra o el menú para **añadir**, **editar** o **eliminar** registros, así como para gestionar catálogos **Formatos** y **Géneros** y registrar devoluciones/valoraciones.

4. **Exportar datos y cambiar tema:** Desde el menú o los controles de la ventana puedes alternar entre **tema claro y oscuro** y **exportar** la información a **CSV** (y generar el ticket `.txt` en devoluciones, si está activo).


# 6. Configuracion y administracion

### Ubicación de la base de datos
- La aplicación utiliza **SQLite** y guarda la base de datos en la carpeta `.retrovid` dentro del directorio de usuario del sistema
    - **Ejemplo en Windows:** `C:\Users\<NombreUsuario>\.retrovid\retrovid.db`
- Si la carpeta o el archivo `retrovid.db` no existen al arrancar, la aplicación los crea automáticamente.

### Copia de seguridad y restauración
- **Copia de seguridad:** Cierra por completo **RetroVid** y copia el archivo `retrovid.db`
**Restauración:** Cierra por completo **RetroVid** y sustituye el archivo `<HOME>/.retrovid/retrovid.db` por la copia de seguridad que deseas recuperar.


### Empezar de cero
- Cierra **RetroVid** y elimina el archivo `<HOME>/.retrovid/retrovid.db` (o borra toda la carpeta `<HOME>/.retrovid`).
- Al iniciar de nuevo **RetroVid**, se creará una base de datos limpia desde cero con la estructura y los datos iniciales.

### Desinstalar la aplicación
1. Cierra **RetroVid** si está en ejecución.
2. Abre en Windows **Configuración → Aplicaciones → Aplicaciones instaladas**
3. Busca **RetroVid** (versión `1.0.0`), haz clic en el menú de opciones (`...`) y selecciona **Desinstalar**.


