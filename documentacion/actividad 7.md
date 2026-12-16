# Actividad 7: Árbol de Decisión Basado en IA Básica — ArbolRecomendacion

**Responsable:** Milthom Wilbert Florez Soncco

**Proyecto:** Sistema de Gestión de Biblioteca (`ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA`) | **Paquete:** `sistemagestionbiblioteca` | **Clase implementada:** `ArbolRecomendacion.java` | **Conexión en main:** `SistemaGestionBiblioteca.java` (`evaluarYRecomendar(...)`, `mostrarEstructuraArbol()`, `listarRecomendacionesPorCategoria(...)`)

---

## 1. Modelado del problema mediante un árbol de decisión

El sistema de recomendación se modela como un **árbol binario de decisión** donde cada nodo interno evalúa un criterio del perfil o necesidad del lector y cada nodo hoja representa una clasificación/decisión hacia una sección y criterio de disponibilidad:

- **Nivel 1 (`N1-RAIZ`):** ¿El usuario busca un área Técnica o Científica? (`SI` -> rama técnica/científica, `NO` -> rama humanidades/literatura/historia).
- **Nivel 2 (`N2-IZQ` / `N2-DER`):** según el área, evalúa si el interés es Programación/Algoritmos/IA o Literatura Narrativa.
- **Nivel 3 (`N3-TEC`, `N3-CIE`, `N3-LIT`, `N3-HIS`):** evalúa si requiere disponibilidad inmediata en sala (`true` / `false`).
- **Hojas (`H1` a `H8`):** determinan la `seccionObjetivo` (`0` Ciencias, `1` Literatura, `2` Historia, `3` Tecnología), si se exige `disponible` y la etiqueta de decisión.

---

## 2. Integración con las demás estructuras

- **`CatalogoVector` y `Libro`:** consulta los libros registrados (`codigo`, `titulo`, `autor`, `categoria`, `seccion`, `estante`, `disponible`) para seleccionar la mejor coincidencia o alternativa.
- **`ColaReservas`:** cuando el libro recomendado figura como no disponible (`disponible == false`), sugiere registrar al usuario en la cola FIFO de reservas.
- **`GrafoBiblioteca`:** al encontrar un libro recomendado, invoca `mostrarRutaParaLibro(...)` para mostrar la ruta desde `Recepcion` hasta la sección y estante del libro.
