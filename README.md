# Sistema de gestión y localización de libros para una biblioteca

**Curso:** Algoritmo y Estructura de Datos Basados en Inteligencia Artificial  
**NRC:** 2014  
**Evaluación:** Evaluación Integral Final (EI)  
**Equipo:** Equipo 6  
**Docente:** Espinoza Bravo, Wilder Julio  
**Repositorio:** ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA

---

## 1. Integrantes

| Integrante | Responsabilidad principal | Aporte realizado |
|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Actividades 1 y 2 – Planteamiento y estructuras estáticas | Desarrolló el planteamiento del problema y el modelado inicial, así como la implementación del vector para el catálogo de libros y la matriz para la distribución de secciones y estantes. |
| Geraldine Ana Paola Gomez Atanacio | Actividad 3 – Listas enlazadas | Desarrolló las listas enlazadas para gestionar libros prestados, reservas y listas de espera. |
| Carlos César Jiménez Jáuregui | Actividades 4 y 5 – Pilas, colas y recursividad | Desarrolló la pila para el historial de operaciones, la cola para la atención de reservas y los algoritmos recursivos de búsqueda y ordenamiento del catálogo. |
| Luis Cristofer Siñani Yauri | Actividad 6 – Grafos y búsqueda | Desarrolló el grafo que representa el mapa de pasillos de la biblioteca y el algoritmo de búsqueda de rutas hasta la ubicación de un libro. |
| Milthom Wilbert Florez Somcco | Actividades 7 y 8 – Árbol de decisión e integración | Desarrolló el árbol de decisión para recomendar libros y se encargó de la integración final de las funcionalidades del sistema. |

## 2. Descripción y objetivo del proyecto

### 2.1. Descripción del problema

Una biblioteca necesita gestionar su catálogo de libros, controlar los préstamos y las reservas, y facilitar la localización de los ejemplares dentro de sus instalaciones.

Cuando el catálogo aumenta, realizar estas operaciones manualmente puede generar demoras en las búsquedas, dificultades para controlar las reservas y problemas para identificar la ubicación de los libros.

Para atender estas necesidades, se propone desarrollar un sistema de gestión y localización de libros que integre diferentes estructuras de datos y algoritmos para organizar la información, administrar las operaciones y facilitar la búsqueda de ejemplares.

### 2.2. Objetivo general

Desarrollar un sistema de gestión y localización de libros para una biblioteca mediante la aplicación integrada de estructuras de datos lineales y no lineales, algoritmos recursivos y mecanismos de decisión basados en IA básica, facilitando la administración del catálogo, los préstamos, las reservas y la búsqueda de libros.

### 2.3. Solución propuesta

El sistema permitirá registrar y consultar libros, gestionar préstamos y reservas, conservar un historial de operaciones, localizar ejemplares mediante un mapa de pasillos y generar recomendaciones según categorías y preferencias.

Para desarrollar estas funcionalidades se utilizarán las estructuras de datos y los algoritmos estudiados durante el curso. Cada componente tendrá una función específica y se conectará con los demás para conformar una solución integrada.

### 2.4. Estructuras de datos y algoritmos utilizados

| Estructura o algoritmo | Aplicación en el sistema | Actividad |
|---|---|---|
| Vector | Almacenamiento y consulta del catálogo de libros. | 2 |
| Matriz | Representación de las secciones y estantes de la biblioteca. | 2 |
| Lista enlazada | Gestión dinámica de libros prestados, reservas y listas de espera. | 3 |
| Pila (LIFO) | Registro del historial de operaciones. | 4 |
| Cola (FIFO) | Atención de reservas según el orden de llegada. | 4 |
| Recursividad | Búsqueda y ordenamiento recursivo del catálogo. | 5 |
| Grafo | Representación de los pasillos y conexiones entre ubicaciones. | 6 |
| Algoritmo de búsqueda | Determinación de rutas hasta la ubicación del libro mediante A*. | 6 |
| Árbol de decisión | Recomendación de libros según categorías y preferencias. | 7 |

## 3. Desarrollo de las actividades

### Actividad 1. Planteamiento del problema y modelado inicial

Se identifica la necesidad de gestionar el catálogo, los préstamos y las reservas de una biblioteca, además de facilitar la ubicación de los libros. Se definen los datos de entrada, los procesos principales, las restricciones y los resultados esperados del sistema.

**Documentación complementaria:** [Ver Actividad 1](documentacion/actividad%201.md)

### Actividad 2. Estructuras lineales estáticas

Se implementa un vector para almacenar y consultar el catálogo de libros y una matriz para representar la distribución de las secciones y los estantes de la biblioteca.

**Documentación complementaria:** [Ver Actividad 2](documentacion/actividad%202.md)

### Actividad 3. Estructuras lineales dinámicas

Se implementan listas enlazadas para administrar los libros prestados, las reservas y las listas de espera, permitiendo insertar, recorrer, buscar y eliminar registros según las necesidades del sistema.

**Documentación complementaria:** [Ver Actividad 3](documentacion/actividad%203.md)

### Actividad 4. Estructuras LIFO y FIFO

Se incorpora una pila para conservar el historial de operaciones y una cola para gestionar la atención de reservas según el orden de llegada.

**Documentación complementaria:** [Ver Actividad 4](documentacion/actividad%204.md)

### Actividad 5. Recursividad y ordenamiento recursivo

Se desarrollan operaciones recursivas vinculadas a la búsqueda y al ordenamiento del catálogo, identificando el caso base y las llamadas recursivas correspondientes.

**Documentación complementaria:** [Ver Actividad 5](documentacion/actividad%205.md)

### Actividad 6. Grafos y búsqueda

Se representa la distribución de los pasillos de la biblioteca mediante un grafo, donde los nodos identifican ubicaciones y las aristas representan las conexiones entre ellas. Se aplica el algoritmo A* para encontrar una ruta hasta la ubicación del libro.

**Documentación complementaria:** [Ver Actividad 6](documentacion/actividad%206.md)

### Actividad 7. Árbol o decisión basada en IA básica

Se implementa un árbol de decisión que permite recomendar libros según categorías y preferencias definidas, proporcionando una alternativa de consulta para los usuarios de la biblioteca.

**Documentación complementaria:** [Ver Actividad 7](documentacion/actividad%207.md)

### Actividad 8. Integración final y sustentación

Se integran las funcionalidades desarrolladas en las actividades anteriores para presentar un único sistema de gestión y localización de libros. Se comprueba la comunicación entre sus componentes y se preparan las evidencias y la sustentación técnica del proyecto.

**Documentación complementaria:** [Ver Actividad 8](documentacion/actividad%208.md)

## 4. Instalación y ejecución del proyecto

### 4.1. Requisitos previos

- Apache NetBeans.
- JDK compatible con la configuración del proyecto.
- Git, para clonar el repositorio desde la terminal.

### 4.2. Clonar el repositorio

Ejecutar el siguiente comando desde CMD en la carpeta donde se desea guardar el proyecto:

```bash
git clone [ENLACE DEL REPOSITORIO]
```

### 4.3. Abrir el proyecto en NetBeans

1. Iniciar Apache NetBeans.
2. Seleccionar **File > Open Project**.
3. Ubicar y seleccionar la carpeta del proyecto descargado.
4. Esperar a que NetBeans reconozca la configuración del proyecto.

### 4.4. Ejecutar el sistema

1. Identificar la clase principal del proyecto.
2. Ejecutar el sistema desde NetBeans.
3. Comprobar las funcionalidades del catálogo, los préstamos, las reservas, la localización y las recomendaciones.
4. Revisar los resultados y verificar el funcionamiento de las estructuras y algoritmos implementados.

**Clase principal:** [Completar con el nombre real de la clase principal].

## 5. Evidencias del desarrollo

En esta sección se presentan las capturas de pantalla que permiten comprobar el desarrollo y funcionamiento de las actividades.

| Actividad | Evidencia |
|---|---|
| Actividad 1 | [Ver evidencia](evidencias/actividad1.png) |
| Actividad 2 | [Ver evidencia](evidencias/actividad2.png) |
| Actividad 3 | [Ver evidencia](evidencias/actividad3.png) |
| Actividad 4 | [Ver evidencia](evidencias/actividad4.png) |
| Actividad 5 | [Ver evidencia](evidencias/actividad5.png) |
| Actividad 6 | [Ver evidencia](evidencias/actividad6.png) |
| Actividad 7 | [Ver evidencia](evidencias/actividad7.png) |
| Actividad 8 | [Ver evidencia del sistema integrado](evidencias/actividad8.png) |

Las evidencias se organizan en la carpeta `evidencias` del repositorio.

## 6. Matriz de participación

| Integrante | Desarrollo | Pruebas | Documentación | Exposición | Evidencia de participación |
|---|---|---|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 1 y 2. |
| Geraldine Ana Paola Gomez Atanacio | Alta | Alta | Alta | Sí | Desarrollo y pruebas de la actividad 3. |
| Carlos César Jiménez Jáuregui | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 4 y 5. |
| Luis Cristofer Siñani Yauri | Alta | Alta | Alta | Sí | Desarrollo y pruebas de la actividad 6. |
| Milthom Wilbert Florez Somcco | Alta | Alta | Alta | Sí | Desarrollo y pruebas de las actividades 7 y 8, incluida la integración final. |

## 7. Video de exposición

**Video de YouTube:** [Agregar enlace del video de exposición]

El video presenta:

- Presentación de los integrantes con las cámaras prendidas.
- Explicación del problema elegido y del objetivo del proyecto.
- Descripción de las estructuras de datos y los algoritmos utilizados.
- Explicación del desarrollo de las ocho actividades.
- Demostración del funcionamiento del sistema integrado.
- Justificación de las decisiones técnicas tomadas.
- Participación y aporte de cada integrante.

## 8. Conclusiones

**Conclusión 1 – Luisanni Andreina Oviedo Woscichowski (Actividades 1 y 2):**

[Incorporar conclusión sobre el planteamiento del problema y el uso de vectores y matrices.]

**Conclusión 2 – Geraldine Ana Paola Gomez Atanacio (Actividad 3):**

[Incorporar conclusión sobre la gestión dinámica de libros, préstamos y reservas mediante listas enlazadas.]

**Conclusión 3 – Carlos César Jiménez Jáuregui (Actividades 4 y 5):**

[Incorporar conclusión sobre el uso de pilas, colas y algoritmos recursivos.]

**Conclusión 4 – Luis Cristofer Siñani Yauri (Actividad 6):**

[Incorporar conclusión sobre la representación de los pasillos mediante grafos y la búsqueda de rutas.]

**Conclusión 5 – Milthom Wilbert Florez Somcco (Actividades 7 y 8):**

[Incorporar conclusión sobre el árbol de decisión y la integración de las funcionalidades.]

**Conclusión grupal:**

[Incorporar una conclusión sobre la integración de las estructuras de datos y los algoritmos en la solución desarrollada.]

---

**Última actualización:** 11/12/2026
