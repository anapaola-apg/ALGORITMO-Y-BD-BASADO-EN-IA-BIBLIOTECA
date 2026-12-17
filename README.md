# Sistema de gestión y localización de libros para una biblioteca

**Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial  
**NRC:** 2014  
**Evaluación:** Evaluación Integral Final (EI)  
**Equipo:** Equipo 6  
**Docente:** Espinoza Bravo, Wilder Julio  
**Repositorio:** ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA  
**Video de exposición:** [Ver video en YouTube](https://www.youtube.com/watch?v=8389S2a5FqU)

---

## 1. Integrantes

| Integrante | Responsabilidad principal | Aporte realizado |
|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Actividades 1 y 2 – Planteamiento y estructuras estáticas | Desarrolló el planteamiento del problema y el modelado inicial, así como la implementación del vector para el catálogo de libros y la matriz para la distribución de secciones y estantes. |
| Geraldine Ana Paola Gómez Atanacio | Actividad 3 – Listas enlazadas | Desarrolló la lista enlazada simple que gestiona los préstamos activos: inserción, recorrido, búsqueda, conteo y eliminación. |
| Carlos César Jiménez Jáuregui | Actividades 4 y 5 – Pilas, colas y recursividad | Desarrolló la pila para el historial de operaciones, la cola circular para la atención de reservas y los algoritmos recursivos de búsqueda y ordenamiento del catálogo. |
| Luis Cristofer Siñani Yauri | Actividad 6 – Grafos y búsqueda | Desarrolló el grafo que representa el mapa de la biblioteca y los algoritmos A\*, DFS y BFS para recorrerlo y calcular la ruta hasta la ubicación de un libro. |
| Milthom Wilbert Florez Soncco | Actividades 7 y 8 – Árbol de decisión e integración | Desarrolló el árbol de decisión para recomendar libros y se encargó de la integración final de las funcionalidades del sistema. |

## 2. Descripción y objetivo del proyecto

### 2.1. Descripción del problema

Una biblioteca necesita gestionar su catálogo de libros, controlar los préstamos y las reservas, y facilitar la localización de los ejemplares dentro de sus instalaciones.

Cuando el catálogo aumenta, realizar estas operaciones manualmente puede generar demoras en las búsquedas, dificultades para controlar las reservas y problemas para identificar la ubicación de los libros.

Para atender estas necesidades, se desarrolló un sistema de gestión y localización de libros que integra diferentes estructuras de datos y algoritmos para organizar la información, administrar las operaciones y facilitar la búsqueda de ejemplares.

### 2.2. Objetivo general

Desarrollar un sistema de gestión y localización de libros para una biblioteca mediante la aplicación integrada de estructuras de datos lineales y no lineales, algoritmos recursivos y mecanismos de decisión basados en IA básica, facilitando la administración del catálogo, los préstamos, las reservas y la búsqueda de libros.

### 2.3. Solución propuesta

El sistema permite registrar y consultar libros, gestionar préstamos y reservas, conservar un historial de operaciones con opción de deshacer, localizar ejemplares mediante un mapa de la biblioteca y generar recomendaciones según el área, el tema y la disponibilidad.

Cada componente cumple una función específica y se conecta con los demás sobre un mismo catálogo de objetos `Libro`, de modo que la solución funciona como un sistema integrado y no como ejercicios aislados.

### 2.4. Estructuras de datos y algoritmos utilizados

| Estructura o algoritmo | Aplicación en el sistema | Clase | Actividad |
|---|---|---|---|
| Vector | Almacenamiento y consulta del catálogo de libros. | `CatalogoVector` | 2 |
| Matriz | Distribución de libros por sección y estante. | `MapaEstantes` | 2 |
| Lista enlazada simple | Gestión dinámica de los préstamos activos. | `ListaPrestamos`, `NodoPrestamo` | 3 |
| Pila (LIFO) | Historial de operaciones y opción de deshacer. | `HistorialPila` | 4 |
| Cola circular (FIFO) | Atención de reservas según el orden de llegada. | `ColaReservas` | 4 |
| Recursividad | Búsqueda recursiva por código y ordenamiento Quick Sort por título. | `OrdenamientoRecursivo` | 5 |
| Grafo (lista de adyacencia) | Mapa de la biblioteca con distancias en metros. | `GrafoBiblioteca` | 6 |
| Algoritmos de búsqueda | A\* para la ruta más corta; DFS y BFS para explorar el mapa. | `GrafoBiblioteca` | 6 |
| Árbol de decisión | Recomendación de libros según área, tema y disponibilidad (reglas explícitas, IA básica). | `ArbolRecomendacion` | 7 |

## 3. Estructura del repositorio

```text
ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA
├── SistemaGestionBiblioteca/        # Proyecto de NetBeans (código fuente)
│   ├── nbproject/
│   ├── src/sistemagestionbiblioteca/
│   │   ├── SistemaGestionBiblioteca.java   # Clase principal (main)
│   │   ├── Libro.java
│   │   ├── CatalogoVector.java
│   │   ├── MapaEstantes.java
│   │   ├── NodoPrestamo.java
│   │   ├── ListaPrestamos.java
│   │   ├── HistorialPila.java
│   │   ├── ColaReservas.java
│   │   ├── OrdenamientoRecursivo.java
│   │   ├── GrafoBiblioteca.java
│   │   └── ArbolRecomendacion.java
│   ├── build.xml
│   └── manifest.mf
├── documentacion/                   # Documentación técnica por actividad
│   ├── actividad 1.md
│   ├── actividad 2.md
│   ├── actividad 3.md
│   ├── actividad 4.md
│   ├── actividad 5.md
│   ├── actividad 6.md
│   ├── actividad 7.md
│   └── actividad 8.md
├── evidencias/                      # Capturas de la ejecución
│   ├── actividad2.png
│   ├── actividad3.png
│   ├── actividad4.png
│   ├── actividad5.png
│   ├── actividad6.PNG
│   ├── actividad7.png.jpeg
│   └── actividad8.png.jpeg
├── .gitignore
└── README.md
```

## 4. Desarrollo de las actividades

### Actividad 1. Planteamiento del problema y modelado inicial

Se identifica la necesidad de gestionar el catálogo, los préstamos y las reservas de una biblioteca, además de facilitar la ubicación de los libros. Se definen los datos de entrada, los procesos principales, las restricciones y los resultados esperados del sistema.

**Documentación:** [Ver Actividad 1](documentacion/actividad%201.md)

### Actividad 2. Estructuras lineales estáticas

Se implementa un vector para almacenar y consultar el catálogo de libros (registrar, listar, buscar y contar por categoría) y una matriz de 4 secciones × 3 estantes para representar la distribución de los libros.

**Documentación:** [Ver Actividad 2](documentacion/actividad%202.md)

### Actividad 3. Estructuras lineales dinámicas

Se implementa una lista enlazada simple para administrar los préstamos activos, con inserción, recorrido, búsqueda, conteo y eliminación. Se eligió lista simple porque solo se recorre hacia adelante y retroceder lo resuelve la pila de la Actividad 4.

**Documentación:** [Ver Actividad 3](documentacion/actividad%203.md)

### Actividad 4. Estructuras LIFO y FIFO

Se incorpora una pila para conservar el historial de operaciones (con consulta de la cima y deshacer) y una cola circular para atender las reservas según el orden de llegada.

**Documentación:** [Ver Actividad 4](documentacion/actividad%204.md)

### Actividad 5. Recursividad y ordenamiento recursivo

Se desarrollan una búsqueda recursiva por código y el ordenamiento Quick Sort por título, identificando el caso base y las llamadas recursivas.

**Documentación:** [Ver Actividad 5](documentacion/actividad%205.md)

### Actividad 6. Grafos y búsqueda

Se representa el mapa de la biblioteca mediante un grafo no dirigido y ponderado (lista de adyacencia), donde los nodos son ubicaciones y las aristas son los caminos con su distancia. Se aplica A\* para calcular la ruta más corta hasta la sección del libro, y DFS y BFS para explorar el mapa.

**Documentación:** [Ver Actividad 6](documentacion/actividad%206.md)

### Actividad 7. Árbol o decisión basada en IA básica

Se implementa un árbol de decisión de reglas explícitas, con 8 hojas (H1–H8), que recomienda libros según el área, el tema y la disponibilidad. No hay aprendizaje automático: las reglas están definidas en el programa y la decisión se puede explicar siguiendo las ramas.

**Documentación:** [Ver Actividad 7](documentacion/actividad%207.md)

### Actividad 8. Integración final y sustentación

Se integran todas las funcionalidades sobre un único catálogo. La ejecución final sigue un caso completo: un usuario espera un libro prestado, el sistema lo busca, le recomienda otro, calcula la ruta, registra el préstamo, recibe la devolución y atiende la reserva desde la cola.

**Documentación:** [Ver Actividad 8](documentacion/actividad%208.md)

## 5. Instalación y ejecución del proyecto

### 5.1. Requisitos previos

- Apache NetBeans.
- JDK compatible con la configuración del proyecto (se desarrolló con Apache NetBeans y JDK 25).
- Git, para clonar el repositorio desde la terminal.

### 5.2. Clonar el repositorio

Ejecutar el siguiente comando desde CMD en la carpeta donde se desea guardar el proyecto:

```bash
git clone https://github.com/anapaola-apg/ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA.git
```

### 5.3. Abrir el proyecto en NetBeans

1. Iniciar Apache NetBeans.
2. Seleccionar **File > Open Project**.
3. Ubicar y seleccionar la carpeta `SistemaGestionBiblioteca` dentro del repositorio descargado.
4. Esperar a que NetBeans reconozca la configuración del proyecto.

### 5.4. Ejecutar el sistema

1. Verificar que la clase principal sea `sistemagestionbiblioteca.SistemaGestionBiblioteca`.
2. Ejecutar el proyecto (**Run Project** o `F6`).
3. Revisar la salida en la consola, donde se muestran en orden las pruebas de cada actividad: catálogo, matriz, préstamos, pila, cola, recursividad, grafo, árbol de decisión e integración final.

**Clase principal:** `sistemagestionbiblioteca.SistemaGestionBiblioteca`

## 6. Evidencias del desarrollo

Capturas de la ejecución de cada actividad, ubicadas en la carpeta [`evidencias`](evidencias/).

| Actividad | Qué muestra | Evidencia |
|---|---|---|
| Actividad 1 | Planteamiento y modelado (sin ejecución; ver documentación) | [Ver documentación](documentacion/actividad%201.md) |
| Actividad 2 | Vector (catálogo, búsqueda, conteo) y matriz (secciones y estantes) | [Ver evidencia](evidencias/actividad2.png) |
| Actividad 3 | Lista enlazada: préstamos, rechazo de un libro prestado y devolución | [Ver evidencia](evidencias/actividad3.png) |
| Actividad 4 | Cola de reservas atendida por orden de llegada (la ejecución de la pila está en el informe) | [Ver evidencia](evidencias/actividad4.png) |
| Actividad 5 | Quick Sort, búsqueda recursiva y recorrido recursivo | [Ver evidencia](evidencias/actividad5.png) |
| Actividad 6 | Grafo, ruta A\*, recorrido DFS y búsqueda BFS | [Ver evidencia](evidencias/actividad6.PNG) |
| Actividad 7 | Árbol de decisión y recomendaciones | [Ver evidencia](evidencias/actividad7.png.jpeg) |
| Actividad 8 | Sistema integrado | [Ver evidencia del sistema integrado](evidencias/actividad8.png.jpeg) |

### Vista previa

**Actividad 2 – Vector y matriz**

![Evidencia Actividad 2](evidencias/actividad2.png)

**Actividad 3 – Lista enlazada**

![Evidencia Actividad 3](evidencias/actividad3.png)

**Actividad 4 – Cola de reservas**

![Evidencia Actividad 4](evidencias/actividad4.png)

**Actividad 5 – Recursividad y Quick Sort**

![Evidencia Actividad 5](evidencias/actividad5.png)

**Actividad 6 – Grafo y búsqueda**

![Evidencia Actividad 6](evidencias/actividad6.PNG)

**Actividad 7 – Árbol de decisión**

![Evidencia Actividad 7](evidencias/actividad7.png.jpeg)

**Actividad 8 – Integración final**

![Evidencia Actividad 8](evidencias/actividad8.png.jpeg)

## 7. Matriz de participación

| Integrante | Desarrollo | Pruebas | Documentación | Exposición | Evidencia de participación |
|---|---|---|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 1 y 2. |
| Geraldine Ana Paola Gómez Atanacio | Alta | Alta | Alta | Sí | Desarrollo y pruebas de la actividad 3. |
| Carlos César Jiménez Jáuregui | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 4 y 5. |
| Luis Cristofer Siñani Yauri | Alta | Alta | Alta | Sí | Desarrollo y pruebas de la actividad 6. |
| Milthom Wilbert Florez Soncco | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 7 y 8, incluida la integración final. |

## 8. Video de exposición

**Video de YouTube:** [https://www.youtube.com/watch?v=8389S2a5FqU](https://www.youtube.com/watch?v=8389S2a5FqU)

El video presenta:

- Presentación de los integrantes con las cámaras prendidas.
- Explicación del problema elegido y del objetivo del proyecto.
- Descripción de las estructuras de datos y los algoritmos utilizados.
- Explicación del desarrollo de las ocho actividades.
- Demostración del funcionamiento del sistema integrado.
- Justificación de las decisiones técnicas tomadas.
- Participación y aporte de cada integrante.

## 9. Conclusiones

**Conclusión 1 – Luisanni Andreina Oviedo Woscichowski (Actividades 1 y 2):**

Definir desde el inicio las entradas, las restricciones y los procesos permitió elegir bien las estructuras. El vector y la matriz permiten consultar el catálogo y los estantes de forma inmediata y sirven de base para el resto del sistema, aunque su tamaño fijo exige estructuras dinámicas para los datos que cambian.

**Conclusión 2 – Geraldine Ana Paola Gómez Atanacio (Actividad 3):**

La lista enlazada simple permite insertar préstamos en tiempo constante, O(1), y eliminarlos sin desplazar elementos (la búsqueda del nodo es O(n)). Además mantiene sincronizada la disponibilidad de los libros con el catálogo.

**Conclusión 3 – Carlos César Jiménez Jáuregui (Actividades 4 y 5):**

La pila (LIFO) permite registrar y deshacer las operaciones más recientes, mientras que la cola (FIFO) garantiza que las reservas se atiendan por orden de llegada. La búsqueda recursiva y Quick Sort muestran la importancia del caso base y del análisis de complejidad.

**Conclusión 4 – Luis Cristofer Siñani Yauri (Actividad 6):**

El grafo conecta la ubicación lógica del libro con el desplazamiento físico dentro de la biblioteca. A\* calcula la ruta de menor distancia y DFS y BFS exploran el mapa de forma complementaria.

**Conclusión 5 – Milthom Wilbert Florez Soncco (Actividades 7 y 8):**

El árbol de decisión clasifica las preferencias con reglas explícitas y de costo constante para recomendar libros de la sección adecuada. La integración final unificó todos los módulos sobre el catálogo central, logrando un sistema coherente y funcional.

**Conclusión grupal:**

El proyecto integró estructuras de datos lineales y no lineales, algoritmos recursivos e IA básica en un único sistema bibliotecario. Elegir bien cada estructura mejora el rendimiento, mantiene la consistencia de los datos y resuelve un problema real de gestión y localización de libros.

---

**Última actualización:** 16/12/2026
