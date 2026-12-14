# Actividad 6: Grafos y Búsqueda — GrafoBiblioteca

**Proyecto:** Sistema de Gestión de Biblioteca (ALGORITMO-Y-BD-BASADO-EN-IA-BIBLIOTECA)  
**Paquete:** sistemagestionbiblioteca  
**Clase implementada:** GrafoBiblioteca.java  
**Evidencia de ejecución:** evidencias/actividad6.PNG

---

## 1. Modelado del problema mediante un grafo
Se modeló una parte del espacio físico de la biblioteca como un **grafo no dirigido**:
- **Vértices (nodos):** zonas y estantes (Recepción, Estante Algoritmos, Estante Bases de Datos, Sala de Lectura, Zona de Reservas, Salida).
- **Aristas:** pasillos o conexiones directas entre zonas con una distancia referencial en metros (`distanciaMetros`).

---

## 2. Representación elegida y justificación
Se utilizó una **lista de adyacencia** con arreglos estáticos (`Arista[][]` y `grado[]`) y el arreglo `zonas[]`:
- Evita recorrer conexiones inexistentes cuando cada zona se conecta solo con unas pocas áreas vecinas.
- Registra la conexión en ambos sentidos (bidireccional) para reflejar el desplazamiento entre zonas conectadas.

---

## 3. Lógica de los algoritmos implementados
- **BFS (`buscarRutaMasCortaBFS`):** recorre por niveles usando una cola (`Queue`) y reconstruye el camino mediante `padre[]` para obtener la ruta con **menor cantidad de tramos**.
- **DFS (`recorrerDFS` / `dfsRecursivo`):** explora en profundidad de forma recursiva con un arreglo `visitado[]` para evitar ciclos y verificar zonas alcanzables.

---

## 4. Utilidad en el sistema de biblioteca
- Orienta a usuarios y personal entre áreas de consulta, lectura y reservas.
- Permite verificar la conectividad y el recorrido disponible entre zonas.

---

## 5. Evidencia y verificación
- **Clase:** SistemaGestionBiblioteca/src/sistemagestionbiblioteca/GrafoBiblioteca.java
- **Captura de consola:** evidencias/actividad6.PNG