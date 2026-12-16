# Actividad 8: Integración Final del Sistema

**Responsable:** Milthom Wilbert Florez Soncco

**Proyecto:** Sistema de Gestión de Biblioteca (`ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA`) | **Paquete:** `sistemagestionbiblioteca` | **Clase integradora:** `SistemaGestionBiblioteca.java`

---

## 1. Módulos integrados en el flujo principal

En `SistemaGestionBiblioteca.main(...)` se unifican todas las estructuras y algoritmos desarrollados por el equipo sobre el mismo catálogo (`CatalogoVector`) y modelo común de `Libro`:

- **`CatalogoVector` y `MapaEstantes`:** registro y consulta de libros por código/categoría y ubicación por sección (`0..3`) y estante (`0..2`).
- **`ListaPrestamos`:** control de préstamos activos, devoluciones y consultas por usuario.
- **`HistorialPila` y `ColaReservas`:** registro LIFO de operaciones con opción de deshacer (`deshacer`) y atención FIFO de reservas.
- **`OrdenamientoRecursivo`:** ordenamiento alfabético por título (Quicksort recursivo), búsqueda recursiva y recorrido recursivo del catálogo.
- **`GrafoBiblioteca`:** modelado de zonas y estantes con rutas mediante A*, recorrido DFS y búsqueda BFS.
- **`ArbolRecomendacion`:** inferencia de recomendación basada en árbol de decisión e integración con catálogo y ruta del grafo.
