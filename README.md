# Sistema de Gestión de Biblioteca (Java + MySQL)

Proyecto final de Programación Orientada a Objetos.

## ¿Qué demuestra el proyecto?

| Requisito | Dónde está |
|---|---|
| Encapsulamiento | Atributos `private/protected` con getters/setters en todo `modelo/` |
| Herencia | `Material → Libro/Revista/DVD` y `Usuario → Estudiante/Docente` |
| Polimorfismo | `obtenerTipo()`, `obtenerDiasPrestamo()`, `obtenerLimitePrestamos()` sobrescritos |
| Abstracción | Clases abstractas `Material`, `Usuario`; interfaces `Prestable`, `Buscable<T>` |
| Patrón Singleton | `conexion/ConexionBD.java` |
| Patrón Factory | `factory/MaterialFactory.java` |
| Patrón DAO | `dao/GenericDAO<T>` + implementaciones concretas |
| Genéricos | `GenericDAO<T>`, `Buscable<T>` |
| Colecciones | `List<Material>`, `List<Usuario>`, `List<Prestamo>` |
| Lambdas / Streams | `servicio/BibliotecaService.java` (filter, map, groupingBy, sorted, count) |
| Persistencia MySQL | JDBC en toda la capa `dao/` |
| Interfaz gráfica | Swing en `vista/` (`VentanaPrincipal` + 4 paneles) |

---

## PASO 1: Preparar la base de datos (local, con lo que ya tienes)

1. Abre MySQL Workbench (o consola de MySQL).
2. Ejecuta el script `sql/schema.sql` (crea la BD `biblioteca_db`, las tablas y datos de ejemplo).
3. Verifica que las 3 tablas existan: `materiales`, `usuarios`, `prestamos`.

## PASO 2: Descargar el conector JDBC de MySQL

Necesitas el driver **MySQL Connector/J** (archivo `.jar`):

1. Ve a: https://dev.mysql.com/downloads/connector/j/
2. Descarga la versión **Platform Independent** (ZIP).
3. Extrae el archivo `mysql-connector-j-9.x.x.jar` y cópialo dentro de la carpeta `lib/` de este proyecto.

## PASO 3: Abrir el proyecto en NetBeans

Como este código ya viene organizado como paquetes Java, la forma más simple es:

1. En NetBeans: **File → New Project → Java with Ant → Java Application**.
2. Nómbralo `biblioteca-poo` y desmarca "Create Main Class" (ya tenemos la nuestra).
3. Una vez creado, en el explorador de proyectos verás una carpeta `src`.
4. **Reemplaza** esa carpeta `src` por la carpeta `src` de este proyecto (arrastra o copia el contenido de `com/biblioteca/...`), o bien haz clic derecho en el nodo `src` → **Properties → Sources** y apunta a esta carpeta `src`.
5. Clic derecho en el proyecto → **Properties → Libraries → Add JAR/Folder** → selecciona el `mysql-connector-j-9.x.x.jar` que descargaste.
6. Abre `src/com/biblioteca/conexion/ConexionBD.java` y revisa/edita usuario y clave de tu MySQL local (`USUARIO`, `CLAVE`).
7. El proyecto tiene **dos formas de ejecutarse**:
   - **Interfaz gráfica (recomendada):** clic derecho en `MainGUI.java` → **Run File**. Se abre una ventana con pestañas: Materiales, Usuarios, Préstamos y Reportes.
   - **Menú de consola:** clic derecho en `Main.java` → **Run File**.
8. Si quieres que la GUI se abra al presionar "Run Project" (F6), clic derecho en el proyecto → **Properties → Run** → en "Main Class" selecciona `com.biblioteca.main.MainGUI`.

---

## Cómo usar la interfaz gráfica

- **Pestaña Materiales:** elige el tipo (Libro/Revista/DVD) — el formulario cambia los campos automáticamente. Completa los datos y presiona "Agregar". Selecciona una fila de la tabla y presiona "Eliminar seleccionado" para borrarla.
- **Pestaña Usuarios:** igual que materiales, pero para Estudiante/Docente.
- **Pestaña Préstamos:** elige un material disponible y un usuario en los combos, presiona "Registrar préstamo". Para devolver, selecciona la fila del préstamo en la tabla y presiona "Registrar devolución".
- **Pestaña Reportes:** botones que muestran, usando Streams/Lambdas, los préstamos vencidos, materiales agrupados por tipo, disponibles por tipo y los 5 materiales más antiguos.

Los combos y tablas se refrescan automáticamente al cambiar de pestaña.

---

## PASO 4: Conectar el proyecto a una base de datos MySQL en la nube

Tienes varias opciones **gratuitas** para alojar MySQL en la nube (útiles para sustentar el proyecto sin depender de tu PC). Estas son las más usadas por estudiantes:

### Opción A: Clever Cloud (recomendada, plan gratuito con MySQL)
1. Crea una cuenta en https://www.clever-cloud.com
2. Crea un nuevo **Add-on → MySQL** (plan gratuito).
3. En el panel del add-on, copia: **Host**, **Port**, **Database**, **User**, **Password**.

### Opción B: Railway (https://railway.app)
1. Crea un proyecto nuevo → **Provision MySQL**.
2. En la pestaña "Connect" obtienes host, puerto, usuario, contraseña y nombre de BD.

### Opción C: Aiven (https://aiven.io) — plan gratuito por tiempo limitado
Funciona igual: te da host, puerto, usuario, contraseña y a veces requiere SSL.

> Cualquiera de estas te dará datos parecidos a:
> `Host: xxxx.proveedor.com`
> `Puerto: 3306` (o uno distinto, ej. 12345)
> `Base de datos: biblioteca_db`
> `Usuario: xxxxx`
> `Contraseña: xxxxx`

### Pasos para migrar tu base de datos local a la nube

1. Exporta tu base local desde la terminal (o MySQL Workbench → Data Export):
   ```
   mysqldump -u root -p biblioteca_db > biblioteca_db.sql
   ```
2. Conéctate a tu base en la nube usando el cliente de MySQL (te dan el comando en el panel del proveedor), o importa el `.sql` directamente desde MySQL Workbench (**Server → Data Import**), usando el host/puerto/usuario de la nube.
3. Verifica que las tablas `materiales`, `usuarios`, `prestamos` existan en la nube.

### Actualiza `ConexionBD.java` con los datos de la nube

Abre `src/com/biblioteca/conexion/ConexionBD.java` y reemplaza:

```java
private static final String HOST = "xxxx.proveedor.com";   // host que te dio el proveedor
private static final String PUERTO = "3306";                 // o el puerto que te dieron
private static final String BASE_DATOS = "biblioteca_db";
private static final String USUARIO = "usuario_que_te_dieron";
private static final String CLAVE = "clave_que_te_dieron";
```

Muchos proveedores en la nube **exigen SSL**. Si te sale un error de conexión relacionado a SSL, cambia la URL a:

```java
private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS
        + "?useSSL=true&requireSSL=true&serverTimezone=UTC";
```

Guarda, vuelve a ejecutar `Main.java` desde NetBeans, y el sistema ahora leerá/escribirá directamente en la base de datos en la nube. No necesitas cambiar nada más del código: como usamos el patrón **Singleton + DAO**, toda la app depende únicamente de esta clase para conectarse.

### Nota sobre seguridad
No subas tu usuario/contraseña reales a un repositorio público (GitHub). Para el proyecto académico está bien tenerlos directos en el código, pero si lo subes a un repo, considera usar variables de entorno o un archivo `config.properties` ignorado por git.

---

## Estructura del proyecto

```
biblioteca-poo/
├── sql/schema.sql
├── lib/                      (aquí va el mysql-connector-j.jar)
└── src/com/biblioteca/
    ├── modelo/                (Material, Libro, Revista, DVD, Usuario, Estudiante, Docente, Prestamo)
    ├── interfaces/             (Prestable, Buscable<T>)
    ├── dao/                    (GenericDAO<T>, MaterialDAO, UsuarioDAO, PrestamoDAO)
    ├── factory/                (MaterialFactory)
    ├── conexion/               (ConexionBD - Singleton)
    ├── servicio/               (BibliotecaService - lógica de negocio + streams)
    ├── vista/                  (VentanaPrincipal, PanelMateriales, PanelUsuarios, PanelPrestamos, PanelReportes - Swing)
    └── main/                   (Main - menú de consola | MainGUI - interfaz gráfica)
```

## Posibles extensiones para subir la nota
- Agregar reportes exportables a PDF/Excel.
- Agregar autenticación de bibliotecario (login).
- Agregar cálculo de multas por retraso usando streams (`obtenerPrestamosVencidos()` ya está listo como base).
