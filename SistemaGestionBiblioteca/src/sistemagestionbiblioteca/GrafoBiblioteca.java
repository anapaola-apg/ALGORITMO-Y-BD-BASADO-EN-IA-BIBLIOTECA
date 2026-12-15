package sistemagestionbiblioteca;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Modela las zonas y estantes de la biblioteca como un grafo no dirigido
 * usando lista de adyacencia con arreglos estáticos, e implementa BFS, DFS y A*.
 *
 * @author crist
 */
public class GrafoBiblioteca {

    private static class Arista {
        int destino;
        double distanciaMetros;

        Arista(int destino, double distanciaMetros) {
            this.destino = destino;
            this.distanciaMetros = distanciaMetros;
        }
    }

    private final int maxVertices;
    private int numVertices;
    private final String[] zonas;
    private final double[] coordX;
    private final double[] coordY;
    private final Arista[][] adyacencia;
    private final int[] grado;

    public GrafoBiblioteca(int maxVertices) {
        this.maxVertices = maxVertices;
        this.numVertices = 0;
        this.zonas = new String[maxVertices];
        this.coordX = new double[maxVertices];
        this.coordY = new double[maxVertices];
        this.adyacencia = new Arista[maxVertices][maxVertices];
        this.grado = new int[maxVertices];
    }

    public static GrafoBiblioteca crearGrafoBibliotecaPorDefecto() {
        GrafoBiblioteca grafo = new GrafoBiblioteca(10);

        grafo.agregarZona("Recepcion", 0.0, 0.0);       // 0
        grafo.agregarZona("Mostrador", 4.0, 2.0);       // 1
        grafo.agregarZona("Pasillo Norte", 5.0, 7.0);   // 2
        grafo.agregarZona("Pasillo Central", 9.0, 4.0); // 3
        grafo.agregarZona("Historia", 10.0, 1.0);       // 4
        grafo.agregarZona("Ciencias", 10.0, 8.0);       // 5
        grafo.agregarZona("Literatura", 14.5, 2.5);     // 6
        grafo.agregarZona("Tecnologia", 15.0, 6.5);     // 7

        grafo.conectarZonas(0, 1, 4.5);   // Recepcion <-> Mostrador
        grafo.conectarZonas(0, 4, 10.5);  // Recepcion <-> Historia
        grafo.conectarZonas(1, 2, 5.5);   // Mostrador <-> Pasillo Norte
        grafo.conectarZonas(1, 3, 5.5);   // Mostrador <-> Pasillo Central
        grafo.conectarZonas(1, 4, 6.5);   // Mostrador <-> Historia
        grafo.conectarZonas(2, 5, 5.5);   // Pasillo Norte <-> Ciencias
        grafo.conectarZonas(3, 5, 4.5);   // Pasillo Central <-> Ciencias
        grafo.conectarZonas(3, 6, 6.0);   // Pasillo Central <-> Literatura
        grafo.conectarZonas(3, 7, 6.5);   // Pasillo Central <-> Tecnologia
        grafo.conectarZonas(4, 6, 5.0);   // Historia <-> Literatura
        grafo.conectarZonas(5, 7, 5.5);   // Ciencias <-> Tecnologia
        grafo.conectarZonas(6, 7, 4.5);   // Literatura <-> Tecnologia

        return grafo;
    }

    public int agregarZona(String nombreZona) {
        return agregarZona(nombreZona, 0.0, 0.0);
    }

    public int agregarZona(String nombreZona, double x, double y) {
        if (numVertices >= maxVertices) {
            System.out.println("Capacidad máxima de zonas alcanzada.");
            return -1;
        }
        zonas[numVertices] = nombreZona;
        coordX[numVertices] = x;
        coordY[numVertices] = y;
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

    public void conectarZonas(int origen, int destino, double distanciaMetros) {
        if (origen < 0 || destino < 0 || origen >= numVertices || destino >= numVertices) {
            return;
        }
        adyacencia[origen][grado[origen]++] = new Arista(destino, distanciaMetros);
        adyacencia[destino][grado[destino]++] = new Arista(origen, distanciaMetros);
    }

    public void mostrarMapaConexiones() {
        System.out.println("=== GRAFO DE ZONAS Y ESTANTES (LISTA DE ADYACENCIA) ===");
        for (int i = 0; i < numVertices; i++) {
            System.out.print("[" + i + "] " + zonas[i] + " (" + coordX[i] + ", " + coordY[i] + ") -> ");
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

    public void mostrarRutaParaLibro(String codigoLibro, String tituloLibro, String seccion, int estante) {
        System.out.println("\n=== RUTA HACIA EL LIBRO ===");
        System.out.println("Libro: [" + codigoLibro + "] " + tituloLibro);
        System.out.println("Ubicación: " + seccion + " (estante " + estante + ")");
        buscarRutaAEstrella("Recepcion", seccion);
    }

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

    public void buscarRutaMasCortaBFS(String zonaInicio, String zonaDestino) {
        int inicio = buscarIndiceZona(zonaInicio);
        int fin = buscarIndiceZona(zonaDestino);

        if (inicio == -1 || fin == -1) {
            System.out.println("Alguna de las zonas no existe.");
            return;
        }

        boolean[] visitado = new boolean[numVertices];
        int[] padre = new int[numVertices];
        double[] distanciaAcumulada = new double[numVertices];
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

    public void buscarRutaAEstrella(String zonaInicio, String zonaDestino) {
        int inicio = buscarIndiceZona(zonaInicio);
        int fin = buscarIndiceZona(zonaDestino);

        if (inicio == -1 || fin == -1) {
            System.out.println("Alguna de las zonas no existe.");
            return;
        }

        double[] gScore = new double[numVertices];
        double[] fScore = new double[numVertices];
        int[] padre = new int[numVertices];
        boolean[] cerrado = new boolean[numVertices];

        for (int i = 0; i < numVertices; i++) {
            gScore[i] = Double.POSITIVE_INFINITY;
            fScore[i] = Double.POSITIVE_INFINITY;
            padre[i] = -1;
        }

        gScore[inicio] = 0.0;
        fScore[inicio] = distanciaLineaRecta(inicio, fin);

        while (true) {
            int actual = -1;
            double mejorF = Double.POSITIVE_INFINITY;

            for (int i = 0; i < numVertices; i++) {
                if (!cerrado[i] && fScore[i] < mejorF) {
                    mejorF = fScore[i];
                    actual = i;
                }
            }

            if (actual == -1) {
                System.out.println("\n=== BÚSQUEDA A* (" + zonas[inicio] + " -> " + zonas[fin] + ") ===");
                System.out.println("No existe ruta disponible entre estas zonas.");
                return;
            }

            if (actual == fin) {
                LinkedList<String> ruta = new LinkedList<>();
                int tramos = 0;
                for (int curr = fin; curr != -1; curr = padre[curr]) {
                    ruta.addFirst(zonas[curr]);
                    if (padre[curr] != -1) {
                        tramos++;
                    }
                }
                System.out.println("\n=== BÚSQUEDA A* (" + zonas[inicio] + " -> " + zonas[fin] + ") ===");
                System.out.println("Ruta óptima: " + String.join(" -> ", ruta));
                System.out.println("Tramos: " + tramos + " | Distancia total: " + gScore[fin] + "m");
                return;
            }

            cerrado[actual] = true;

            for (int i = 0; i < grado[actual]; i++) {
                Arista arista = adyacencia[actual][i];
                int vecino = arista.destino;
                if (cerrado[vecino]) {
                    continue;
                }
                double gTentativo = gScore[actual] + arista.distanciaMetros;
                if (gTentativo < gScore[vecino]) {
                    padre[vecino] = actual;
                    gScore[vecino] = gTentativo;
                    fScore[vecino] = gTentativo + distanciaLineaRecta(vecino, fin);
                }
            }
        }
    }

    private double distanciaLineaRecta(int origen, int destino) {
        double dx = coordX[destino] - coordX[origen];
        double dy = coordY[destino] - coordY[origen];
        return Math.hypot(dx, dy);
    }
}