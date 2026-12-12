# README — Evaluación Integral Final (EI)

> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **NRC:** 2014  
> **Evaluación:** Evaluación Integral Final (EI)  
> **Equipo:** Equipo 6  
> **Docente:** Espinoza Bravo, Wilder Julio  
> **Proyecto:** Sistema de gestión y localización de libros para una biblioteca

## 1. Integrantes

| **Integrante** | **Responsabilidad principal** | **Aporte realizado** |
|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | Actividades 1 y 2 – Planteamiento y estructuras estáticas | Desarrolló el planteamiento del problema y el modelado inicial, y la implementación del vector (catálogo de libros) y la matriz (distribución de secciones y estantes). |
| Geraldine Ana Paola Gomez Atanacio | Actividad 3 – Listas enlazadas | Desarrolló las listas enlazadas para la gestión de libros prestados, reservas y lista de espera. |
| Carlos César Jiménez Jauregui | Actividades 4 y 5 – Pila, cola y recursividad | Desarrolló la pila (historial de operaciones), la cola (atención de reservas) y los algoritmos recursivos de búsqueda y ordenamiento del catálogo. |
| Luis Cristofer Siñani Yauri | Actividad 6 – Grafos y búsqueda | Desarrolló el grafo del mapa de pasillos de la biblioteca y la búsqueda de la ruta hasta el libro. |
| Milthom Wilbert Florez Somcco | Actividades 7 y 8 – Árbol de decisión e integración | Desarrolló el árbol de recomendación de libros y la integración final del sistema. |

## 2. Descripción y objetivo

**Problema:**

Una biblioteca necesita gestionar su catálogo de libros, los préstamos y las reservas, y ayudar a los usuarios a localizar un libro y llegar hasta su estante. Cuando el catálogo crece, buscar, ordenar y atender solicitudes de forma manual consume tiempo. Para resolverlo se propone un sistema que integre las estructuras de datos del curso en una sola solución.

**Objetivo:**

Desarrollar un sistema de gestión y localización de libros para una biblioteca que integre estructuras de datos lineales y no lineales, algoritmos recursivos, grafos y una decisión basada en IA básica, optimizando el tiempo de respuesta y el uso de recursos.

**Solución desarrollada:**

Se desarrolla un sistema que organiza el catálogo, controla préstamos y reservas, encuentra la ruta hasta el libro y recomienda lecturas según categorías y preferencias. Cada parte del sistema utiliza la estructura más adecuada, como se resume a continuación:

| **Estructura** | **Uso en el sistema** | **Actividad** |
|---|---|---|
| Vector | Catálogo de libros | 2 |
| Matriz | Distribución de secciones y estantes | 2 |
| Lista enlazada | Libros prestados, reservas y lista de espera | 3 |
| Pila | Historial de operaciones | 4 |
| Cola | Atención de reservas en orden de llegada | 4 |
| Recursividad | Búsqueda y ordenamiento recursivo del catálogo | 5 |
| Grafo (A*) | Mapa de pasillos y ruta de menor distancia | 6 |
| Árbol de decisión | Recomendación de libros según categoría y preferencias | 7 |

### Actividad 1. Planteamiento del problema y modelado inicial

[Aquí va el desarrollo o resumen de la Actividad 1.]

**Documentación complementaria:** [Ver Actividad 1](documentacion/actividad%201.md)

### Actividad 2. Estructuras lineales estáticas

[Aquí va el desarrollo o resumen de la Actividad 2.]

**Documentación complementaria:** [Ver Actividad 2](documentacion/actividad%202.md)

### Actividad 3. Estructuras lineales dinámicas

[Aquí va el desarrollo o resumen de la Actividad 3.]

**Documentación complementaria:** [Ver Actividad 3](documentacion/actividad%203.md)

### Actividad 4. Estructuras LIFO y FIFO

[Aquí va el desarrollo o resumen de la Actividad 4.]

**Documentación complementaria:** [Ver Actividad 4](documentacion/actividad%204.md)

### Actividad 5. Recursividad y ordenamiento recursivo

[Aquí va el desarrollo o resumen de la Actividad 5.]

**Documentación complementaria:** [Ver Actividad 5](documentacion/actividad%205.md)

### Actividad 6. Grafos y búsqueda

[Aquí va el desarrollo o resumen de la Actividad 6.]

**Documentación complementaria:** [Ver Actividad 6](documentacion/actividad%206.md)

### Actividad 7. Árbol o decisión basada en IA básica

[Aquí va el desarrollo o resumen de la Actividad 7.]

**Documentación complementaria:** [Ver Actividad 7](documentacion/actividad%207.md)

### Actividad 8. Integración final y sustentación

[Aquí va el desarrollo o resumen de la Actividad 8.]

**Documentación complementaria:** [Ver Actividad 8](documentacion/actividad%208.md)

## 3. Cómo ejecutar o revisar

### Requisitos previos

- Apache NetBeans.
- JDK compatible con la configuración del proyecto.
- Git, si se desea clonar el repositorio desde la terminal.

### Pasos para revisar el proyecto

1. **Clonar el repositorio:** ejecutar el siguiente comando en CMD desde la carpeta donde se desea guardar el proyecto.

   ```bash
   git clone [ENLACE DEL REPOSITORIO]
   ```

2. **Abrir el proyecto:** iniciar el entorno de desarrollo, seleccionar `File > Open Project` (o `Open`) y elegir la carpeta descargada.

3. **Revisar el código:** comprobar los archivos Java correspondientes a las ocho actividades y la documentación complementaria.

4. **Ejecutar el sistema:** abrir la clase principal (`[NombreClasePrincipal]`) y ejecutarla para comprobar los resultados en la consola.

5. **Verificar los resultados:** revisar que cada estructura y algoritmo funcione de acuerdo con los requisitos de su actividad.

## 4. Evidencias

En esta sección se presentan las capturas de pantalla que evidencian el desarrollo, la ejecución y los resultados de las actividades.

- [Actividad 1](evidencias/actividad1.png)
- [Actividad 2](evidencias/actividad2.png)
- [Actividad 3](evidencias/actividad3.png)
- [Actividad 4](evidencias/actividad4.png)
- [Actividad 5](evidencias/actividad5.png)
- [Actividad 6](evidencias/actividad6.png)
- [Actividad 7](evidencias/actividad7.png)
- [Actividad 8 – Sistema integrado](evidencias/actividad8.png)

Las evidencias se encuentran organizadas en la carpeta `evidencias` del repositorio.

## 5. Matriz de participación

| **Integrante** | **Desarrollo** | **Pruebas** | **Documentación** | **Exposición** | **Evidencia de participación** |
|---|---|---|---|---|---|
| Luisanni Andreina Oviedo Woscichowski | [Alta] | [Alta] | [Alta] | [Sí] | Desarrollo y pruebas del planteamiento y de las estructuras estáticas de las Actividades 1 y 2. |
| Geraldine Ana Paola Gomez Atanacio | [Alta] | [Alta] | [Alta] | [Sí] | Desarrollo y pruebas de las listas enlazadas de la Actividad 3. |
| Carlos César Jiménez Jauregui | [Alta] | [Alta] | [Alta] | [Sí] | Desarrollo y pruebas de la pila, la cola y los algoritmos recursivos de las Actividades 4 y 5. |
| Luis Cristofer Siñani Yauri | [Alta] | [Alta] | [Alta] | [Sí] | Desarrollo y pruebas del grafo y la búsqueda de ruta de la Actividad 6. |
| Milthom Wilbert Florez Somcco | [Alta] | [Alta] | [Alta] | [Sí] | Desarrollo y pruebas del árbol de decisión y la integración final de las Actividades 7 y 8. |

## 6. Video de exposición

**Video de YouTube:** [ENLACE VIDEO]([PEGAR AQUÍ EL LINK DE YOUTUBE])

**Contenido del video:**

- Presentación del equipo (todos con cámaras prendidas).
- Explicación del problema elegido y de las estructuras utilizadas.
- Explicación de cómo se resolvió cada actividad.
- Demostración de ejecución del sistema.
- Justificación de las decisiones técnicas tomadas y por qué se llegó a esta solución.
- Aporte de cada integrante.

## 7. Conclusiones

**Conclusión 1 (Luisanni – Actividades 1 y 2):** [Conclusión individual en 2 o 3 líneas.]

**Conclusión 2 (Ana – Actividad 3):** [Conclusión individual en 2 o 3 líneas.]

**Conclusión 3 (Carlos – Actividades 4 y 5):** [Conclusión individual en 2 o 3 líneas.]

**Conclusión 4 (Christopher – Actividad 6):** [Conclusión individual en 2 o 3 líneas.]

**Conclusión 5 (Milthom – Actividades 7 y 8):** [Conclusión individual en 2 o 3 líneas.]

**Conclusión grupal:** [Una frase que integre las estructuras del curso en el sistema de gestión y localización de libros.]

---

**Última actualización:** 11/12/2026
