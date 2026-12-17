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
| Geraldine Ana Paola Gomez Atanacio | Actividad 3 – Listas enlazadas | Desarrolló la lista enlazada simple que gestiona los préstamos activos: inserción, recorrido, búsqueda, conteo y eliminación. |
| Carlos César Jiménez Jáuregui | Actividades 4 y 5 – Pilas, colas y recursividad | Desarrolló la pila para el historial de operaciones, la cola circular para la atención de reservas y los algoritmos recursivos de búsqueda y ordenamiento del catálogo. |
| Luis Cristofer Siñani Yauri | Actividad 6 – Grafos y búsqueda | Desarrolló el grafo que representa el mapa de la biblioteca y los algoritmos A\*, DFS y BFS para recorrerlo y calcular la ruta hasta la ubicación de un libro. |
| Milthom Wilbert Florez Soncco | Actividades 7 y 8 – Árbol de decisión e integración | Desarrolló el árbol de decisión para recomendar libros y se encargó de la integración final de las funcionalidades del sistema. |

## 2. Descripción y objetivo del proyecto

Una biblioteca necesita gestionar su catálogo, controlar los préstamos y las reservas, y ayudar a los usuarios a ubicar los libros. Cuando el catálogo crece, hacerlo a mano genera demoras en las búsquedas, desorden en las reservas y dificultad para encontrar los ejemplares.

El sistema desarrollado registra y consulta libros, gestiona préstamos y reservas, guarda un historial con opción de deshacer, calcula la ruta hasta el estante y recomienda libros según área, tema y disponibilidad. Todos los módulos trabajan sobre un mismo catálogo de objetos `Libro`, de modo que funcionan como una solución integrada y no como ejercicios aislados.

**Objetivo general:** desarrollar un sistema de gestión y localización de libros para una biblioteca mediante la aplicación integrada de estructuras de datos lineales y no lineales, algoritmos recursivos y mecanismos de decisión basados en IA básica, facilitando la administración del catálogo, los préstamos, las reservas y la búsqueda de libros.

## 3. Desarrollo de las actividades

### Actividad 1. Planteamiento del problema y modelado inicial

Se identifica la necesidad de gestionar el catálogo, los préstamos y las reservas de una biblioteca, además de facilitar la ubicación de los libros. Se definen los datos de entrada, los procesos principales, las restricciones y los resultados esperados del sistema.

**Documentación complementaria:** [Ver Actividad 1](documentacion/actividad%201.md)

### Actividad 2. Estructuras lineales estáticas

Se implementa un vector (`CatalogoVector`) para almacenar y consultar el catálogo de libros (registrar, listar, buscar y contar por categoría) y una matriz de 4 secciones × 3 estantes (`MapaEstantes`) para representar la distribución de los libros.

**Documentación complementaria:** [Ver Actividad 2](documentacion/actividad%202.md)

### Actividad 3. Estructuras lineales dinámicas

Se implementa una lista enlazada simple (`ListaPrestamos`, `NodoPrestamo`) para administrar los préstamos activos, con inserción, recorrido, búsqueda, conteo y eliminación. Se eligió lista simple porque solo se recorre hacia adelante y retroceder lo resuelve la pila de la Actividad 4.

**Documentación complementaria:** [Ver Actividad 3](documentacion/actividad%203.md)

### Actividad 4. Estructuras LIFO y FIFO

Se incorpora una pila (`HistorialPila`) para conservar el historial de operaciones, con consulta de la cima y deshacer, y una cola circular (`ColaReservas`) para atender las reservas según el orden de llegada.

**Documentación complementaria:** [Ver Actividad 4](documentacion/actividad%204.md)

### Actividad 5. Recursividad y ordenamiento recursivo

Se desarrollan, en `OrdenamientoRecursivo`, una búsqueda recursiva por código y el ordenamiento Quick Sort por título, identificando el caso base y las llamadas recursivas.

**Documentación complementaria:** [Ver Actividad 5](documentacion/actividad%205.md)

### Actividad 6. Grafos y búsqueda

Se representa el mapa de la biblioteca mediante un grafo no dirigido y ponderado con lista de adyacencia (`GrafoBiblioteca`), donde los nodos son ubicaciones y las aristas son los caminos con su distancia. Se aplica A\* para calcular la ruta más corta hasta la sección del libro, y DFS y BFS para explorar el mapa.

**Documentación complementaria:** [Ver Actividad 6](documentacion/actividad%206.md)

### Actividad 7. Árbol o decisión basada en IA básica

Se implementa un árbol de decisión (`ArbolRecomendacion`) con 8 hojas (H1–H8) que recomienda libros según el área, el tema y la disponibilidad. Usa reglas explícitas definidas en el programa, sin aprendizaje automático, y la decisión se puede explicar siguiendo las ramas.

**Documentación complementaria:** [Ver Actividad 7](documentacion/actividad%207.md)

### Actividad 8. Integración final y sustentación

Se integran todas las funcionalidades en `SistemaGestionBiblioteca`. La ejecución final sigue un caso completo: un usuario espera un libro prestado, el sistema lo busca, le recomienda otro, calcula la ruta, registra el préstamo, recibe la devolución y atiende la reserva desde la cola.

**Documentación complementaria:** [Ver Actividad 8](documentacion/actividad%208.md)

## 4. Estructura del repositorio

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
├── evidencias/                      # Capturas de la ejecución
├── .gitignore
└── README.md
```

## 5. Instalación y ejecución del proyecto

**Requisitos:** Apache NetBeans, JDK compatible con el proyecto (se desarrolló con JDK 25) y Git.

1. Clonar el repositorio desde CMD:
   ```bash
   git clone https://github.com/anapaola-apg/ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA.git
   ```
2. En NetBeans: **File > Open Project** y seleccionar la carpeta `SistemaGestionBiblioteca`.
3. Verificar que la clase principal sea `sistemagestionbiblioteca.SistemaGestionBiblioteca`.
4. Ejecutar con **Run Project** (`F6`). La consola muestra en orden las pruebas de cada actividad, hasta la integración final.

## 6. Evidencias del desarrollo

Capturas de la ejecución, ubicadas en la carpeta [`evidencias`](evidencias/).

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

## 7. Matriz de participación

| Integrante | Desarrollo | Pruebas | Documentación | Exposición | Evidencia de participación |
|---|---|---|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 1 y 2. |
| Geraldine Ana Paola Gomez Atanacio | Alta | Alta | Alta | Sí | Desarrollo y pruebas de la actividad 3. |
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

**Luisanni Andreina Oviedo Woscichowski (Actividades 1 y 2):** Definir desde el inicio las entradas, las restricciones y los procesos permitió elegir bien las estructuras. El vector y la matriz permiten consultar el catálogo y los estantes de forma inmediata, aunque su tamaño fijo exige estructuras dinámicas para los datos que cambian.

**Geraldine Ana Paola Gomez Atanacio (Actividad 3):** La lista enlazada simple permite insertar préstamos en tiempo constante, O(1), y eliminarlos sin desplazar elementos (la búsqueda del nodo es O(n)), manteniendo sincronizada la disponibilidad de los libros.

**Carlos César Jiménez Jáuregui (Actividades 4 y 5):** La pila (LIFO) permite deshacer las operaciones más recientes y la cola (FIFO) garantiza que las reservas se atiendan por orden de llegada. La búsqueda recursiva y Quick Sort muestran la importancia del caso base y del análisis de complejidad.

**Luis Cristofer Siñani Yauri (Actividad 6):** El grafo conecta la ubicación lógica del libro con el desplazamiento físico en la biblioteca. A\* calcula la ruta de menor distancia y DFS y BFS exploran el mapa de forma complementaria.

**Milthom Wilbert Florez Soncco (Actividades 7 y 8):** El árbol de decisión clasifica las preferencias con reglas explícitas y de costo constante. La integración final unificó todos los módulos sobre el catálogo central, logrando un sistema coherente y funcional.

**Conclusión grupal:** El proyecto integró estructuras de datos lineales y no lineales, algoritmos recursivos e IA básica en un único sistema. Elegir bien cada estructura mejora el rendimiento, mantiene la consistencia de los datos y resuelve un problema real de gestión y localización de libros.

---

**Última actualización:** 16/12/2026
