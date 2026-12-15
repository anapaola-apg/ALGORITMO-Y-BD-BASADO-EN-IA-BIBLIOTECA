# Actividad 6: Grafos y Búsqueda — GrafoBiblioteca
### Responsable: Luis Cristofer Siñani Yauri 

**Proyecto:** Sistema de Gestión de Biblioteca (ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA)
**Paquete:** `sistemagestionbiblioteca`
**Clase implementada:** `GrafoBiblioteca.java`
**Conexión en main:** `SistemaGestionBiblioteca.java` (`mostrarRutaParaLibro(...)`)
**Evidencia de ejecución:** `evidencias/actividad6.PNG`

---

## 1. Modelado del problema mediante un grafo

El desplazamiento dentro de la biblioteca se modela como un **grafo no dirigido y ponderado** $G = (V, E)$, donde los vértices representan las zonas reales del sistema y de circulación, y las aristas representan los pasillos con su distancia en metros y coordenadas $(x, y)$ para calcular la distancia en línea recta:

- `0`: **Recepcion** `(0.0, 0.0)` — punto de partida del usuario.
- `1`: **Mostrador** `(4.0, 2.0)`
- `2`: **Pasillo Norte** `(5.0, 7.0)`
- `3`: **Pasillo Central** `(9.0, 4.0)`
- `4`: **Historia** `(10.0, 1.0)`
- `5`: **Ciencias** `(10.0, 8.0)`
- `6`: **Literatura** `(14.5, 2.5)`
- `7`: **Tecnologia** `(15.0, 6.5)` — destino del libro `L006` (estante `1`).

---

## 2. Representación elegida

Se utiliza una **lista de adyacencia con arreglos estáticos** (`zonas[]`, `coordX[]`, `coordY[]`, `adyacencia[][]` y `grado[]`), registrando cada arista en ambos sentidos. Es adecuada porque cada zona conecta directamente solo con unas pocas áreas cercanas y conserva la distancia en metros de cada tramo.

---

## 3. Algoritmo aplicado (A*) y conexión con el `main`

Se aplica **A\*** con $f(n) = g(n) + h(n)$, donde $g(n)$ es la distancia acumulada en metros desde `Recepcion` y $h(n)$ es la distancia euclidiana en línea recta hasta la sección destino, además de `recorrerDFS` y `buscarRutaMasCortaBFS`.

Desde `SistemaGestionBiblioteca.java` se llama a `grafo.mostrarRutaParaLibro(...)` pasando el libro encontrado (`L006` -> **Tecnologia**, estante `1`), obteniendo la ruta óptima:

- **Ruta:** `Recepcion -> Mostrador -> Pasillo Central -> Tecnologia`
- **Tramos:** `3` | **Distancia total:** `16.5m`

---

## 4. Evidencia de ejecución

![Evidencia Actividad 6](../evidencias/actividad6.PNG)
