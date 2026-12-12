# Actividad 1. Planteamiento del problema y modelado inicial

**Responsable:** Luisanni Andreina Oviedo Woscichowski

## 1.1. Contexto

Una biblioteca guarda cientos de libros repartidos en varias secciones y estantes. Cuando el catálogo crece, hacer todo a mano se vuelve lento: cuesta saber si un libro existe, si está prestado, quién lo reservó primero y, sobre todo, en qué estante está.

Por eso proponemos un **sistema de gestión y localización de libros** que ayude al personal y a los lectores a registrar, buscar, prestar, reservar, ubicar y recomendar libros.

## 1.2. Datos de entrada

| Dato | Ejemplo |
|---|---|
| Libro | Código, título, autor, categoría, sección y estante |
| Usuario | Nombre o código del lector |
| Pedido de préstamo o devolución | El lector pide o devuelve el libro L006 |
| Pedido de reserva | Varios lectores quieren el mismo libro |
| Preferencias del lector | Categoría que le gusta o nivel de lectura |
| Mapa de la biblioteca | Pasillos y conexiones entre secciones |

## 1.3. Restricciones

- Los estantes tienen una **capacidad fija**: la biblioteca tiene un número conocido de secciones y estantes.
- Un libro **prestado no se puede volver a prestar** hasta que se devuelva.
- Las reservas se atienden **en el orden en que llegaron**.
- Cada libro tiene un **código único**.
- El sistema funciona en consola, con Java en NetBeans, y los datos se cargan como ejemplo (simulación).

## 1.4. Procesos principales

1. Registrar y consultar libros del catálogo.
2. Ubicar cada libro en su sección y estante.
3. Prestar y devolver libros.
4. Reservar libros y atender las reservas por orden de llegada.
5. Guardar el historial de operaciones para poder deshacer.
6. Ordenar y buscar en el catálogo.
7. Calcular la ruta desde la entrada hasta el estante del libro.
8. Recomendar libros según las preferencias del lector.

## 1.5. Salida esperada

- Los datos del libro buscado y si está disponible o prestado.
- Su **sección y estante**.
- La **ruta** para llegar a él dentro de la biblioteca.
- El estado de los préstamos y de las reservas.
- Una **recomendación** de libros para el lector.

## 1.6. ¿Qué datos van en arreglos y matrices, y por qué?

| Estructura | Qué guarda | Por qué es la adecuada |
|---|---|---|
| **Vector** `Libro[] catalogo` | El catálogo base de libros | El catálogo inicial tiene un tamaño conocido y se consulta muchísimo. En un vector cada libro tiene una posición y se puede leer de inmediato. También es la base para recorrer, buscar, contar y ordenar. |
| **Matriz** `int[][] estantes` | Cuántos libros hay en cada estante de cada sección | La biblioteca ya tiene forma de tabla: filas = secciones y columnas = estantes. Con una matriz se ve la ocupación de un vistazo y se pueden sumar filas para saber el total de cada sección. |

Los datos que cambian todo el tiempo (préstamos, reservas, historial) no van en arreglos, porque su cantidad no es fija. Para eso usamos listas enlazadas, pilas y colas en las actividades 3 y 4.

## 1.7. Cómo se conecta con el resto del sistema

- El **vector** del catálogo es el que se ordena y se busca con recursividad (Actividad 5).
- Los libros del vector son los que pasan a las **listas** de préstamos y reservas (Actividad 3).
- La **sección y el estante** de cada libro son el destino de la ruta del **grafo** (Actividad 6).
- La **categoría** del libro es uno de los datos que usa el **árbol de decisión** para recomendar (Actividad 7).
