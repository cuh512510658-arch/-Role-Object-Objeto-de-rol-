# Role Object – Tienda de refacciones para motocicletas

## Problema y caso de uso
En una tienda de refacciones, una misma persona puede desempeñar distintas responsabilidades. Por ejemplo, un integrante del equipo puede comprar refacciones y también administrar el inventario. Si se modelara cada combinación mediante herencia (`UsuarioComprador`, `UsuarioAdministrador`, `UsuarioCompradorAdministrador`, etc.), aparecerían muchas subclases y sería complicado cambiar responsabilidades durante la ejecución.

El caso de uso representa a una persona identificada como `USR-001`, a quien se asignan dos roles activos: **Comprador** y **Gestor de inventario**. La misma entidad realiza una compra y registra nuevas existencias sin cambiar su identidad ni crear una subclase distinta.

## Patrón aplicado: Role Object
Role Object permite que una entidad base conserve su identidad y delegue responsabilidades opcionales a objetos de rol independientes. Los roles comparten una interfaz común, se pueden agregar o retirar en tiempo de ejecución y encapsulan comportamientos específicos.

### Roles de esta implementación
- **Entidad base (`UsuarioTienda`)**: conserva el identificador y nombre de la persona y administra los roles activos.
- **Interfaz común (`RolTienda`)**: define las operaciones comunes para identificar y ejecutar un rol.
- **Rol comprador (`RolComprador`)**: encapsula la operación de comprar una refacción.
- **Rol gestor de inventario (`RolGestorInventario`)**: encapsula la operación de registrar existencias.
- **Servicio de tienda (`ServicioTienda`)**: contiene las operaciones de negocio utilizadas por los roles.

## ¿Cómo se asignan y consultan los roles?
La entidad recibe un rol mediante `agregarRol(rol)`. Los roles se guardan asociados a su clase, por lo que se puede consultar uno específico con `obtenerRol(RolComprador.class)` o `obtenerRol(RolGestorInventario.class)`. `tieneRol(...)` permite comprobar si está activo y `quitarRol(...)` lo elimina. La identidad del usuario permanece igual durante todos estos cambios.

## Diferencia entre Role Object y Strategy
Aunque ambos patrones utilizan composición, resuelven problemas distintos:

- **Role Object** representa responsabilidades o papeles distintos que puede tener una misma entidad al mismo tiempo. Una persona puede ser comprador y gestor de inventario simultáneamente, y cada rol tiene su propio comportamiento y ciclo de vida.
- **Strategy** permite intercambiar un algoritmo o una forma de realizar una operación. Normalmente se selecciona una estrategia para variar cómo se ejecuta una tarea, no para representar identidades o responsabilidades simultáneas de una entidad.

En este ejemplo, comprador y gestor de inventario son roles de la persona, no algoritmos alternativos para una misma operación.

## Estructura de carpetas
```text
role_object_refacciones_motos/
├── src/main/java/mx/refacciones/
│   ├── Aplicacion.java
│   ├── entidad/UsuarioTienda.java
│   ├── roles/RolTienda.java
│   ├── roles/RolComprador.java
│   ├── roles/RolGestorInventario.java
│   └── servicio/ServicioTienda.java
└── docs/
    ├── flujo_agentico.md
    ├── uml/
    │   ├── diagrama_clases.svg
    │   └── diagrama_secuencia.svg
    └── infografia_patron.pdf
```

## Requisitos
- JDK 17 o superior.
- No requiere dependencias externas, conexión a internet ni credenciales.

## Instrucciones para ejecutar
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out mx.refacciones.Aplicacion
```

En Windows PowerShell:

```powershell
$archivos = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $archivos
java -cp out mx.refacciones.Aplicacion
```

## Resultado esperado
La ejecución muestra a la persona `USR-001 - Alex` con dos roles activos. Después ejecuta la compra de una bujía y el registro de existencias de un filtro de aceite. Al final imprime los roles activos y demuestra que la identidad de la persona no cambió.

## Publicación en Git y entrega en Classroom
1. Crea un repositorio en GitHub, GitLab o la plataforma solicitada.
2. Copia el contenido de esta carpeta al repositorio.
3. Ejecuta `git add .`, `git commit -m "Implementa Role Object"` y `git push`.
4. Copia la URL del repositorio publicado y entrégala en Classroom.

La URL debe ser la del repositorio creado por el estudiante; no se genera automáticamente desde este proyecto.
