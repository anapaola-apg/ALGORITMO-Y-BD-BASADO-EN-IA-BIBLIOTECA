package sistemagestionbiblioteca;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Modela las zonas y estantes de la biblioteca como un grafo no dirigido
 * usando lista de adyacencia con arreglos estáticos, e implementa BFS y DFS.
 *
 * @author crist
 */
public class GrafoBiblioteca {

    private static class Arista {
        int destino;
        int distanciaMetros;

        Arista(int destino, int distanciaMetros) {
            this.destino = destino;
            this.distanciaMetros = distanciaMetros;
        }
    }

    private final int maxVertices;
    private int numVertices;
    private final String[] zonas;
    private final Arista[][] adyacencia;
    private final int[] grado;

    public GrafoBiblioteca(int maxVertices) {
        this.maxVertices = maxVertices;
        this.numVertices = 0;
        this.zonas = new String[maxVertices];
        this.adyacencia = new Arista[maxVertices][maxVertices];
        this.grado = new int[maxVertices];
    }

    public int agregarZona(String nombreZona) {
        if (numVertices >= maxVertices) {
            System.out.println("Capacidad máxima de zonas alcanzada.");
            return -1;
        }
        zonas[numVertices] = nombreZona;
        return numVertices++;
    }

    public int buscarIndiceZona(String nombreZona) {
        for (int i = 0; i < numVertices; i++) {
            if (zonas[i].equalsIgnoreCase(nombreZona)) {
                return i;
            }
        }
        return -1;
    }

    public void conectarZonas(int origen, int destino, int distanciaMetros) {
        if (origen < 0 || destino < 0 || origen >= numVertices || destino >= numVertices) {
            return;
        }
        adyacencia[origen][grado[origen]++] = new Arista(destino, distanciaMetros);
        adyacencia[destino][grado[destino]++] = new Arista(origen, distanciaMetros);
    }

    public void mostrarMapaConexiones() {
        System.out.println("=== GRAFO DE ZONAS Y ESTANTES (LISTA DE ADYACENCIA) ===");
        for (int i = 0; i < numVertices; i++) {
            System.out.print("[" + i + "] " + zonas[i] + " -> ");
            if (grado[i] == 0) {
                System.out.println("Sin conexiones");
                continue;
            }
            for (int j = 0; j < grado[i]; j++) {
                Arista arista = adyacencia[i][j];
                System.out.print(zonas[arista.destino] + " (" + arista.distanciaMetros + "m)");
                if (j < grado[i] - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Recorrido en profundidad (DFS) desde una zona de inicio.
     */
    public void recorrerDFS(String zonaInicio) {
        int inicio = buscarIndiceZona(zonaInicio);
        if (inicio == -1) {
            System.out.println("Zona no encontrada: " + zonaInicio);
            return;
        }
        boolean[] visitado = new boolean[numVertices];
        System.out.println("\n=== RECORRIDO DFS (DESDE: " + zonas[inicio] + ") ===");
        dfsRecursivo(inicio, visitado);
        System.out.println();
    }

    private void dfsRecursivo(int actual, boolean[] visitado) {
        visitado[actual] = true;
        System.out.print(zonas[actual]);

        for (int i = 0; i < grado[actual]; i++) {
            int siguiente = adyacencia[actual][i].destino;
            if (!visitado[siguiente]) {
                System.out.print(" -> ");
                dfsRecursivo(siguiente, visitado);
            }
        }
    }

    /**
     * Búsqueda en amplitud (BFS) para hallar la ruta con menor número de tramos.
     */
    public void buscarRutaMasCortaBFS(String zonaInicio, String zonaDestino) {
        int inicio = buscarIndiceZona(zonaInicio);
        int fin = buscarIndiceZona(zonaDestino);

        if (inicio == -1 || fin == -1) {
            System.out.println("Alguna de las zonas no existe.");
            return;
        }

        boolean[] visitado = new boolean[numVertices];
        int[] padre = new int[numVertices];
        int[] distanciaAcumulada = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            padre[i] = -1;
        }

        Queue<Integer> cola = new LinkedList<>();
        visitado[inicio] = true;
        cola.offer(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == fin) {
                break;
            }
            for (int i = 0; i < grado[actual]; i++) {
                Arista arista = adyacencia[actual][i];
                int vecino = arista.destino;
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = actual;
                    distanciaAcumulada[vecino] = distanciaAcumulada[actual] + arista.distanciaMetros;
                    cola.offer(vecino);
                }
            }
        }

        System.out.println("\n=== BÚSQUEDA BFS (" + zonas[inicio] + " -> " + zonas[fin] + ") ===");
        if (!visitado[fin]) {
            System.out.println("No existe ruta disponible entre estas zonas.");
            return;
        }

        LinkedList<String> ruta = new LinkedList<>();
        int pasos = 0;
        for (int curr = fin; curr != -1; curr = padre[curr]) {
            ruta.addFirst(zonas[curr]);
            if (padre[curr] != -1) {
                pasos++;
            }
        }

        System.out.println("Ruta (menor cantidad de tramos): " + String.join(" -> ", ruta));
        System.out.println("Tramos: " + pasos + " | Metros acumulados en esa ruta: " + distanciaAcumulada[fin] + "m");
    }
}