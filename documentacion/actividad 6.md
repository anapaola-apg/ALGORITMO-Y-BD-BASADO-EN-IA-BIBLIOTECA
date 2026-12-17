# Actividad 6: Grafos y Búsqueda — GrafoBiblioteca

### Responsable: Luis Cristofer Siñani Yauri

**Proyecto:** Sistema de Gestión de Biblioteca (ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA)  
**Paquete:** `sistemagestionbiblioteca`  
**Clase implementada:** `GrafoBiblioteca.java`  
**Conexión en main:** `SistemaGestionBiblioteca.java`  
**Evidencia de ejecución:** `evidencias/actividad6.PNG`

---

## 1. Modelado del problema mediante un grafo

El desplazamiento dentro de la biblioteca se representa mediante un **grafo no dirigido y ponderado** \(G=(V,E)\). Los vértices representan las zonas de la biblioteca y las aristas representan las conexiones entre ellas, con sus respectivas distancias en metros.

Cada zona también tiene coordenadas \((x,y)\), utilizadas para calcular la distancia en línea recta durante la búsqueda A*.

Los ocho vértices definidos son:

- `0`: **Recepcion** `(0.0, 0.0)` — punto de partida del usuario.
- `1`: **Mostrador** `(4.0, 2.0)`.
- `2`: **Pasillo Norte** `(5.0, 7.0)`.
- `3`: **Pasillo Central** `(9.0, 4.0)`.
- `4`: **Historia** `(10.0, 1.0)`.
- `5`: **Ciencias** `(10.0, 8.0)`.
- `6`: **Literatura** `(14.5, 2.5)`.
- `7`: **Tecnologia** `(15.0, 6.5)` — ubicación del libro `L006`, en el estante `1`.

## 2. Representación elegida

Se utiliza una **lista de adyacencia implementada mediante arreglos estáticos**. La clase `GrafoBiblioteca.java` emplea los siguientes arreglos:

- `zonas[]`: almacena los nombres de las ubicaciones.
- `coordX[]` y `coordY[]`: almacenan las coordenadas de cada zona.
- `adyacencia[][]`: registra las conexiones y sus distancias.
- `grado[]`: controla la cantidad de conexiones de cada vértice.

El grafo es no dirigido porque cada conexión se registra en ambos sentidos. Esta representación permite consultar las zonas conectadas y conocer la distancia de cada tramo.

## 3. Algoritmos de búsqueda aplicados

En la clase `GrafoBiblioteca.java` se implementaron tres algoritmos: A*, DFS y BFS.

### 3.1. Búsqueda A*

Se utiliza A* para encontrar una ruta considerando la distancia recorrida y la distancia estimada hasta el destino. Su función de evaluación es:

\[
f(n)=g(n)+h(n)
\]

Donde:

- `g(n)`: distancia acumulada desde la ubicación inicial hasta el nodo actual.
- `h(n)`: distancia euclidiana en línea recta desde el nodo actual hasta el destino.
- `f(n)`: costo estimado de la ruta.

El algoritmo selecciona el nodo con menor valor de evaluación y actualiza las distancias cuando encuentra un recorrido de menor costo.

Desde `SistemaGestionBiblioteca.java` se ejecuta `grafo.mostrarRutaParaLibro(...)`, que utiliza la ubicación del libro encontrado para calcular la ruta desde Recepción.

En la prueba realizada con el libro `L006`, **Estructuras de datos en Java**, ubicado en Tecnología, se obtuvo:

- **Ruta:** `Recepcion -> Mostrador -> Pasillo Central -> Tecnologia`
- **Tramos:** `3`
- **Distancia total:** `16.5 m`

### 3.2. Recorrido DFS

El algoritmo DFS (Depth-First Search o búsqueda en profundidad) recorre el grafo avanzando por una conexión hasta continuar por las zonas no visitadas. La implementación utiliza el método recursivo `dfsRecursivo()` y un arreglo de control para evitar visitar una misma zona más de una vez.

En la ejecución, el recorrido desde Recepción fue:

`Recepcion -> Mostrador -> Pasillo Norte -> Ciencias -> Pasillo Central -> Literatura -> Historia -> Tecnologia`

Este recorrido permite visitar las distintas zonas de la biblioteca y comprobar las conexiones existentes.

### 3.3. Búsqueda BFS

El algoritmo BFS (Breadth-First Search o búsqueda en anchura) utiliza una cola para explorar primero los vértices más cercanos al punto de partida, considerando la cantidad de tramos.

La implementación utiliza `LinkedList` como cola, además de arreglos para registrar los vértices visitados y sus respectivos predecesores. De esta manera, reconstruye la ruta encontrada desde el destino hasta el origen.

En la búsqueda desde Recepción hasta Tecnología se obtuvo:

- **Ruta:** `Recepcion -> Mostrador -> Pasillo Central -> Tecnologia`
- **Tramos:** `3`
- **Distancia acumulada:** `16.5 m`

BFS encuentra una ruta con la menor cantidad de tramos, mientras que A* utiliza las distancias y una estimación hasta el destino para orientar la búsqueda.

## 4. Eficiencia y utilidad de los algoritmos

Las complejidades de los recorridos implementados son:

| **Algoritmo** | **Complejidad temporal** | **Utilidad en el sistema** |
|---|---|---|
| DFS | O(V + E) | Recorrer las zonas de la biblioteca y visitar sus conexiones. |
| BFS | O(V + E) | Encontrar una ruta con la menor cantidad de tramos. |
| A* | O(V² + E) | Buscar una ruta considerando las distancias y la heurística. |

En estas expresiones, `V` representa la cantidad de vértices y `E` la cantidad de aristas. La complejidad de A* corresponde a la implementación utilizada, que selecciona el siguiente nodo mediante un recorrido lineal de los vértices.

Los algoritmos permiten representar los desplazamientos dentro de la biblioteca, recorrer sus ubicaciones y orientar al usuario hacia la sección donde se encuentra un libro.

## 5. Evidencia de ejecución

La siguiente evidencia muestra la lista de adyacencia del grafo, la ubicación del libro L006 y los resultados de las búsquedas A*, DFS y BFS.

![Evidencia de ejecución de la Actividad 6](../evidencias/actividad6.PNG)

*Figura 6.1. Representación del grafo y resultados de los algoritmos de búsqueda en la biblioteca.*

## 6. Conclusión de la actividad

La implementación del grafo permitió representar las conexiones entre las zonas de la biblioteca y registrar las distancias de cada recorrido. Mediante A* se obtuvo una ruta considerando las distancias, mientras que DFS permitió recorrer las ubicaciones y BFS encontrar una ruta con la menor cantidad de tramos.

De esta manera, los algoritmos implementados permiten localizar las secciones de la biblioteca y orientar el desplazamiento hacia la ubicación de los libros.
