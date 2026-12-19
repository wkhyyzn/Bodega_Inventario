# Sistema de Inventario para Bodega

Aplicación de consola desarrollada en **Java** que permite a pequeños comerciantes controlar el inventario de su bodega: registrar productos, consultarlos, listarlos y eliminarlos, con validaciones que garantizan que la información siempre sea correcta.

## Funcionalidades

- **Agregar producto:** registra un producto con código, nombre, precio y stock.
- **Buscar producto:** muestra los datos de un producto a partir de su código.
- **Listar productos:** muestra todo el inventario y el total de productos registrados.
- **Eliminar producto:** elimina un producto a partir de su código.

## Reglas de negocio

- El código del producto debe ser mayor a 0 y no puede modificarse después de registrarlo.
- No se permiten dos productos con el mismo código.
- El nombre no puede estar vacío.
- El precio debe ser mayor a 0.
- El stock no puede ser negativo.
- Si el usuario ingresa letras donde se espera un número, el sistema muestra un mensaje de error y continúa funcionando sin cerrarse.

## Ejemplo de uso

```
===== BODEGA =====
1. Agregar producto
2. Buscar producto
3. Listar productos
4. Eliminar producto
5. Salir
Elige una opción:
3
===== INVENTARIO =====
[1] Arroz Costeño - S/ 3.50 (stock: 10)
[12] Azúcar Rubia - S/ 4.00 (stock: 3)
Total: 2 productos
```

## Conceptos aplicados

- **Encapsulamiento:** atributos privados, validaciones en el constructor y en los setters, y `final` para los datos que no deben cambiar.
- **Manejo de excepciones:** `IllegalArgumentException` para datos inválidos y `try/catch` para capturar errores sin que el programa se cierre, incluyendo `InputMismatchException` al leer datos por consola.
- **Separación de responsabilidades:** la lógica del inventario está separada de la interacción con el usuario.
- **Protección de datos:** el servicio devuelve una copia de la lista de productos para que no pueda modificarse desde fuera.
- **Colecciones:** uso de `ArrayList` y recorridos con `for-each`.
- **Refactorización:** cada opción del menú está organizada en su propio método.

## Estructura del proyecto

```
src/
├── Producto.java            → Representa un producto y valida sus datos
├── InventarioService.java   → Gestiona el inventario y aplica las reglas de negocio
└── Main.java                → Menú de consola e interacción con el usuario
```

- **`Producto`:** contiene los datos del producto y sus validaciones. Garantiza que nunca exista un producto con datos inválidos.
- **`InventarioService`:** guarda la lista de productos y contiene las operaciones (agregar, buscar, listar y eliminar). No imprime nada: solo devuelve resultados.
- **`Main`:** es la única clase que se comunica con el usuario. Muestra el menú, pide los datos y muestra los mensajes.

## Cómo ejecutarlo

**Requisitos:** Java 17 o superior (desarrollado con JDK 19).

1. Clona el repositorio:
   ```
 [  git clone https://github.com/joseacunacorilla-a11y/bodega-inventario.git](https://github.com/wkhyyzn/Bodega_Inventario.git)
   ```
2. Abre la carpeta del proyecto en tu IDE (por ejemplo, IntelliJ IDEA).
3. Ejecuta la clase `Main.java`, ubicada en la carpeta `src`.
4. Usa el menú de la consola para gestionar el inventario.

## Próximas mejoras

- [ ] Reponer stock y actualizar precios.
- [ ] Registrar ventas que descuenten el stock automáticamente.
- [ ] Alertas de productos con stock bajo.
- [ ] Guardar los datos en una base de datos (MySQL / PostgreSQL).
- [ ] Convertir el sistema en una API REST con Spring Boot.
