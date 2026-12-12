# Actividad 2. Estructuras lineales estáticas

**Responsable:** Luisanni Andreina Oviedo Woscichowski

En esta actividad usamos un **vector** para el catálogo de libros y una **matriz** para la distribución de secciones y estantes. El código está en `SistemaGestionBiblioteca/src/sistemagestionbiblioteca/`.

## 2.1. Clase `Libro`

Es la clase que usan todas las actividades del sistema. Cada libro guarda:

| Campo | Para qué sirve |
|---|---|
| `codigo` | Identificador único (por ejemplo, L001) |
| `titulo`, `autor` | Datos del libro |
| `categoria` | Para contar y para recomendar |
| `seccion` | Fila de la matriz (0 Ciencias, 1 Literatura, 2 Historia, 3 Tecnología) |
| `estante` | Columna de la matriz (0, 1 o 2) |
| `disponible` | `true` si está en la biblioteca, `false` si está prestado |

## 2.2. Vector: `CatalogoVector`

```java
Libro[] libros;
int cantidad;
```

| Operación | Qué hace | Eficiencia |
|---|---|---|
| `registrar(libro)` | Guarda el libro en la siguiente posición libre | O(1) |
| `listar()` | Recorre el vector y muestra todos los libros | O(n) |
| `buscarPorCodigo(codigo)` | Búsqueda secuencial: revisa uno por uno hasta encontrarlo | O(n) |
| `contarPorCategoria(categoria)` | Recorre el vector y cuenta los libros de esa categoría | O(n) |

Registrar es O(1) porque siempre se guarda al final, usando la variable `cantidad`. Buscar y contar son O(n) porque, en el peor caso, se revisan todos los libros.

## 2.3. Matriz: `MapaEstantes`

```java
String[] secciones = {"Ciencias", "Literatura", "Historia", "Tecnologia"};
int[][] estantes = new int[4][3];   // 4 secciones x 3 estantes
```

Cada casilla `estantes[seccion][estante]` guarda cuántos libros hay en ese estante.

| Operación | Qué hace | Eficiencia |
|---|---|---|
| `ubicarLibro(libro)` | Suma 1 en la casilla de su sección y estante | O(1) |
| `mostrar()` | Recorre toda la matriz y la imprime como tabla | O(filas × columnas) |
| `totalPorSeccion(seccion)` | Suma una fila: total de libros de la sección | O(columnas) |
| `estanteMasLleno()` | Recorre toda la matriz y guarda el mayor | O(filas × columnas) |

## 2.4. Resultado en NetBeans

```
===== VECTOR: CATALOGO =====
Catalogo de libros:
L001 | Cien anos de soledad | Garcia Marquez | Literatura | Seccion 1 - Estante 0 | Disponible
L002 | La ciudad y los perros | Vargas Llosa | Literatura | Seccion 1 - Estante 0 | Disponible
L003 | Breve historia del tiempo | Hawking | Ciencias | Seccion 0 - Estante 1 | Disponible
L004 | El origen de las especies | Darwin | Ciencias | Seccion 0 - Estante 2 | Disponible
L005 | Historia del Peru | Basadre | Historia | Seccion 2 - Estante 0 | Disponible
L006 | Estructuras de datos en Java | Weiss | Tecnologia | Seccion 3 - Estante 1 | Disponible
L007 | Inteligencia artificial | Russell | Tecnologia | Seccion 3 - Estante 1 | Disponible
L008 | Algoritmos | Cormen | Tecnologia | Seccion 3 - Estante 1 | Disponible

Buscar libro L006:
L006 | Estructuras de datos en Java | Weiss | Tecnologia | Seccion 3 - Estante 1 | Disponible
Libros de Tecnologia: 3

===== MATRIZ: SECCIONES Y ESTANTES =====
Libros por seccion y estante:
Seccion        E0   E1   E2
Ciencias        0    1    1
Literatura      2    0    0
Historia        1    0    0
Tecnologia      0    3    0
Total en Literatura: 2
Estante mas lleno: Tecnologia - Estante 1 (3 libros)
```

**Captura de la ejecución en NetBeans:**

![Ejecución de la Actividad 2 en NetBeans](../evidencias/actividad2.png)

## 2.5. ¿Por qué vector y matriz aquí?

- El **vector** es simple y rápido para guardar y leer el catálogo base, porque cada libro tiene su posición. Su desventaja es que el tamaño es fijo; por eso los préstamos y reservas, que cambian todo el tiempo, se manejan con listas enlazadas.
- La **matriz** representa de forma natural la biblioteca, que ya está organizada en filas (secciones) y columnas (estantes). Permite saber al instante cuántos libros hay en un estante y detectar cuál está más lleno.

## 2.6. Conclusión

Usar un vector y una matriz nos permitió ordenar la información básica de la biblioteca de forma sencilla. El vector guarda el catálogo y facilita recorrerlo, buscar y contar; la matriz muestra cómo están distribuidos los libros en secciones y estantes. Además, estas dos estructuras son la base del resto del sistema: del vector salen los libros que se prestan, se ordenan y se recomiendan, y la sección y el estante de la matriz son el destino de la ruta que calcula el grafo.
