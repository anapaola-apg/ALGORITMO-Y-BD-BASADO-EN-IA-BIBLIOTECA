# Actividad 8. Integración del Sistema de Gestión de Biblioteca

## 8.1. Objetivo de la integración

Integrar las estructuras de datos y los algoritmos desarrollados en las actividades anteriores para implementar un Sistema de Gestión de Biblioteca. La integración permite administrar el catálogo de libros, registrar préstamos y devoluciones, gestionar reservas, consultar el historial, realizar búsquedas, ordenar los libros, determinar rutas dentro de la biblioteca y generar recomendaciones.

## 8.2. Componentes integrados

El sistema reúne los siguientes componentes:

| Componente | Función dentro del sistema |
|---|---|
| `CatalogoVector` | Almacena y permite consultar los libros del catálogo. |
| `MapaEstantes` | Representa la distribución de los estantes. |
| `ListaPrestamos` | Registra y administra los préstamos activos. |
| `HistorialPila` | Conserva el historial de operaciones mediante una estructura LIFO. |
| `ColaReservas` | Gestiona las reservas pendientes mediante una estructura FIFO. |
| `OrdenamientoRecursivo` | Permite ordenar y buscar libros mediante los algoritmos implementados. |
| `GrafoBiblioteca` | Representa las ubicaciones y permite calcular recorridos dentro de la biblioteca. |
| `ArbolRecomendacion` | Aplica criterios de decisión para recomendar libros. |
| `SistemaGestionBiblioteca` | Integra los componentes y ejecuta el funcionamiento general del sistema. |

## 8.3. Desarrollo del caso práctico

Para comprobar la integración se utiliza el caso de Milthom, quien busca el libro L003, titulado *Breve historia del tiempo*.

El sistema desarrolla el siguiente proceso:

1. **Consulta del catálogo:** se busca el libro L003 dentro del catálogo de la biblioteca.
2. **Verificación de disponibilidad:** se comprueba que el libro no se encuentra disponible porque tiene un préstamo activo.
3. **Recomendación de otro libro:** el árbol de decisión analiza las características de la búsqueda y recomienda el libro L004 como alternativa.
4. **Registro del préstamo:** se registra el préstamo del libro recomendado.
5. **Devolución del libro:** se realiza la devolución del libro L003 y se actualiza su disponibilidad.
6. **Atención de la reserva:** el sistema atiende la reserva pendiente siguiendo el orden FIFO de la cola.
7. **Consulta de ubicación:** se utiliza el grafo de la biblioteca para mostrar la ruta hacia la sección de Ciencias.
8. **Verificación final:** se presenta el estado actualizado de los libros y las operaciones realizadas.

## 8.4. Funcionamiento conjunto de las estructuras

Durante la ejecución, cada estructura cumple una función específica dentro del proceso. El vector permite consultar los libros; la lista enlazada administra los préstamos activos; la pila conserva el historial de operaciones y la cola organiza las reservas pendientes.

Por otro lado, los algoritmos de ordenamiento y búsqueda facilitan la consulta del catálogo. El grafo permite representar los recorridos entre las ubicaciones de la biblioteca, mientras que el árbol de decisión genera recomendaciones según los criterios establecidos.

La clase principal `SistemaGestionBiblioteca` coordina estos componentes para ejecutar el caso práctico y mostrar los resultados de manera integrada.

## 8.5. Evidencia de ejecución

La siguiente evidencia corresponde a la ejecución general del sistema y permite observar el desarrollo del caso práctico, desde la búsqueda inicial del libro hasta la actualización del estado final.

**Figura 8.1. Ejecución integrada del Sistema de Gestión de Biblioteca.**

![Ejecución integrada del Sistema de Gestión de Biblioteca](../evidencias/actividad8.png.jpeg)

## 8.6. Conclusión de la actividad

La integración permitió comprobar el funcionamiento conjunto de las estructuras de datos y los algoritmos implementados en el Sistema de Gestión de Biblioteca. Mediante el caso práctico se ejecutaron operaciones de consulta, recomendación, préstamo, devolución, atención de reservas y recorrido dentro de la biblioteca.

De esta manera, el sistema reúne los componentes desarrollados en las actividades anteriores en una aplicación que permite gestionar las operaciones principales de una biblioteca.
