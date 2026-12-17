# Actividad 7: Árbol de Decisión Basado en IA Básica — ArbolRecomendacion

**Responsable:** Milthom Wilbert Florez Soncco

**Proyecto:** Sistema de Gestión de Biblioteca (`ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA`)  
**Paquete:** `sistemagestionbiblioteca`  
**Clase implementada:** `ArbolRecomendacion.java`  
**Conexión en main:** `SistemaGestionBiblioteca.java` (`evaluarYRecomendar(...)`, `mostrarEstructuraArbol()`, `listarRecomendacionesPorCategoria(...)`)

---

## 1. Modelado del problema mediante un árbol de decisión

El sistema de recomendación se modela mediante un **árbol binario de decisión**. Su función es clasificar las preferencias del lector y seleccionar una sección del catálogo para recomendar libros.

El árbol está compuesto por tres niveles de evaluación y ocho hojas de decisión:

- **Nivel 1 (`N1-RAIZ`):** determina si la búsqueda corresponde a un área técnica o científica.
- **Nivel 2 (`N2-IZQ` / `N2-DER`):** clasifica el interés del lector según el área y las palabras clave del tema. Permite distinguir entre tecnología, ciencias, literatura e historia.
- **Nivel 3 (`N3-TEC`, `N3-CIE`, `N3-LIT`, `N3-HIS`):** evalúa si el lector solicita únicamente libros disponibles.
- **Hojas (`H1` a `H8`):** establecen la sección objetivo y la condición de disponibilidad que se utilizará para buscar el libro.

Las decisiones se organizan de la siguiente manera:

| Hoja | Sección | Condición |
|---|---|---|
| H1 | Tecnología | Solo libros disponibles |
| H2 | Tecnología | Incluye libros disponibles y prestados |
| H3 | Ciencias | Solo libros disponibles |
| H4 | Ciencias | Incluye libros disponibles y prestados |
| H5 | Literatura | Solo libros disponibles |
| H6 | Literatura | Incluye libros disponibles y prestados |
| H7 | Historia | Solo libros disponibles |
| H8 | Historia | Incluye libros disponibles y prestados |

## 2. Integración con las demás estructuras

El árbol se relaciona con otras estructuras del sistema para completar el proceso de recomendación:

- **`CatalogoVector` y `Libro`:** consulta los libros registrados y utiliza sus datos, como código, título, autor, categoría, sección, estante y disponibilidad, para seleccionar una recomendación.
- **`ColaReservas`:** cuando el libro recomendado se encuentra prestado, el sistema sugiere registrar una reserva mediante la cola FIFO. El registro debe realizarse desde el módulo correspondiente.
- **`GrafoBiblioteca`:** cuando encuentra un libro recomendado, utiliza `mostrarRutaParaLibro(...)` para mostrar el recorrido desde Recepción hasta la sección y el estante donde se encuentra.

## 3. Funcionamiento del algoritmo de decisión

El método `evaluarYRecomendar(...)` recibe el catálogo, el área de preferencia, el tema específico, la condición de disponibilidad y el grafo de la biblioteca.

El procedimiento sigue estos pasos:

1. **Validación del catálogo:** comprueba que exista un catálogo con libros registrados.
2. **Normalización de los datos:** convierte el área y el tema a minúsculas y elimina espacios al inicio y al final.
3. **Evaluación del primer nivel:** determina si la búsqueda corresponde a un área técnica o científica mediante condiciones sobre el área y el tema.
4. **Evaluación del segundo nivel:** selecciona la rama correspondiente a la sección de tecnología, ciencias, literatura o historia.
5. **Evaluación de disponibilidad:** determina si se deben considerar únicamente libros disponibles o también los prestados.
6. **Selección del libro:** busca primero una coincidencia con el tema en la sección seleccionada. Si no encuentra una coincidencia, busca otro libro que cumpla la condición de disponibilidad.
7. **Resultado:** muestra el libro recomendado y, si se proporcionó el grafo, presenta su ubicación y la ruta correspondiente.

## 4. Resultados de la ejecución

Se realizaron dos pruebas para comprobar el funcionamiento del árbol de decisión.

### 4.1. Primera prueba: Tecnología

**Datos de entrada:**
- Área: Tecnología.
- Tema: Inteligencia.
- Solo disponibles: `true`.

**Recorrido del árbol:**

`N1-RAIZ` → SI → `N2-IZQ` → SI → `N3-TEC` → SI → `H1`.

**Resultado:** el sistema recomienda el libro L007, *Inteligencia artificial*, del autor Russell, ubicado en la sección Tecnología, estante 1. El ejemplar se encuentra disponible para préstamo inmediato.

**Ruta mostrada:** Recepción → Mostrador → Pasillo Central → Tecnología.

- Tramos: 3.
- Distancia total: 16.5 m.

### 4.2. Segunda prueba: Literatura

**Datos de entrada:**
- Área: Literatura.
- Tema: Novela.
- Solo disponibles: `true`.

**Recorrido del árbol:**

`N1-RAIZ` → NO → `N2-DER` → SI → `N3-LIT` → SI → `H5`.

**Resultado:** el sistema recomienda el libro L002, *La ciudad y los perros*, del autor Vargas Llosa, ubicado en la sección Literatura, estante 0. El ejemplar se encuentra disponible para préstamo inmediato.

**Ruta mostrada:** Recepción → Historia → Literatura.

- Tramos: 2.
- Distancia total: 15.5 m.

### 4.3. Recomendaciones relacionadas

También se ejecutó el método `listarRecomendacionesPorCategoria()` para mostrar los libros de Tecnología registrados en el catálogo.

Los resultados fueron:

- L008: *Algoritmos*, autor Cormen, disponible.
- L006: *Estructuras de datos en Java*, autor Weiss, prestado.
- L007: *Inteligencia artificial*, autor Russell, disponible.

Esta operación permite consultar otros libros de la categoría seleccionada, incluso cuando algunos ejemplares se encuentran prestados.

## 5. Relación con la IA básica y eficiencia

La implementación utiliza un árbol binario de decisión basado en reglas y condiciones previamente definidas. Este enfoque corresponde a una aplicación básica de la IA mediante sistemas de decisión, porque clasifica las entradas del lector y genera una recomendación según el recorrido realizado.

La eficiencia de las operaciones principales es la siguiente:

| Operación | Complejidad |
|---|---|
| Construcción del árbol | O(1) |
| Recorrido e impresión del árbol | O(1) |
| Evaluación de los niveles de decisión | O(1) |
| Búsqueda del libro recomendado | O(n) |
| Búsqueda de una alternativa | O(n) |
| Listado de recomendaciones por categoría | O(n) |

La evaluación del árbol tiene complejidad constante porque su estructura posee una cantidad fija de niveles. En cambio, la búsqueda y el listado de libros recorren el catálogo, por lo que su complejidad depende de la cantidad de registros.

## 6. Evidencia de ejecución

La evidencia muestra la estructura del árbol, las decisiones tomadas en los dos casos de prueba, los libros recomendados, las rutas hacia sus ubicaciones y el listado de recomendaciones relacionadas.

**Archivo de evidencia:** `../evidencias/actividad7.png.jpeg`

![Ejecución de la Actividad 7](../evidencias/actividad7.png.jpeg)

## 7. Conclusión

La implementación del árbol de decisión permite clasificar las preferencias del lector y recomendar libros según el área, el tema y la disponibilidad solicitada. Las pruebas realizadas muestran que el sistema alcanza las hojas de decisión esperadas y obtiene libros del catálogo. La integración con el grafo permite conocer la ubicación de cada recomendación dentro de la biblioteca.
