# Flujo de trabajo asistido

## Objetivo
Diseñar, implementar y documentar el patrón Role Object en una tienda de refacciones para motocicletas. Una misma entidad debe conservar su identidad y asumir varios roles independientes que encapsulan responsabilidades opcionales.

## Entradas
- Requerimiento académico y criterios de aceptación del patrón Role Object.
- Caso de uso: una persona puede comprar refacciones y administrar existencias.
- Restricción: roles separados de la entidad base, con una interfaz común.
- Entorno objetivo: Java 17 o superior.

## Pasos realizados
1. Se identificó la entidad estable `UsuarioTienda`, con identificador y nombre propios.
2. Se definió la interfaz común `RolTienda` para consultar el nombre y ejecutar cada rol.
3. Se implementaron `RolComprador` y `RolGestorInventario` como objetos independientes.
4. Se agregó a la entidad un registro de roles que permite agregar, consultar, comprobar y retirar roles en tiempo de ejecución.
5. Se implementó `ServicioTienda` para simular las operaciones de compra y actualización de inventario.
6. Se creó una aplicación de demostración que asigna ambos roles a la misma persona y ejecuta las dos operaciones.
7. Se elaboraron README, diagramas UML SVG e infografía PDF.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo para estructurar el diseño, generar un primer borrador de código y documentación.
- Java / JDK: lenguaje y compilador para implementar y ejecutar el caso.
- Editor de texto o IDE: revisión de archivos y organización del proyecto.
- Diagramación SVG: representación de clases y secuencia.
- Matplotlib: composición de la infografía PDF.

## Archivos generados
- Código Java bajo `src/main/java/mx/refacciones/`.
- `README.md`: problema, patrón, estructura, requisitos y ejecución.
- `docs/uml/diagrama_clases.svg`.
- `docs/uml/diagrama_secuencia.svg`.
- `docs/infografia_patron.pdf`.

## Validación humana pendiente
La persona estudiante debe:
1. Compilar y ejecutar el programa con JDK 17 o superior.
2. Confirmar que `USR-001` conserva su identidad y muestra simultáneamente los roles Comprador y Gestor de inventario.
3. Verificar que la compra descuenta existencias y el rol de inventario agrega existencias.
4. Revisar que los roles se administran desde `UsuarioTienda` y que cada uno implementa `RolTienda`.
5. Abrir los SVG y el PDF para comprobar su visualización.
6. Ajustar nombres, datos de prueba o presentación si el equipo lo requiere.
7. Publicar el proyecto en un repositorio Git y comprobar que la URL entregada en Classroom sea accesible.

## Alcance y transparencia
El proyecto es una demostración académica local. La validación final de ejecución, revisión del diseño y publicación del repositorio corresponde al equipo.
