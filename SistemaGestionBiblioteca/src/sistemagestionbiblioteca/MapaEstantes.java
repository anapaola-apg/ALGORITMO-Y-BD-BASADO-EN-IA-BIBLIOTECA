package sistemagestionbiblioteca;

// Actividad 2: MATRIZ para la distribucion de secciones y estantes
public class MapaEstantes {

    String[] secciones = {"Ciencias", "Literatura", "Historia", "Tecnologia"};
    int[][] estantes = new int[4][3];   // 4 secciones (filas) x 3 estantes (columnas)

    // Sumar un libro en su seccion y estante: O(1)
    public void ubicarLibro(Libro libro) {
        estantes[libro.seccion][libro.estante]++;
    }

    // Recorrer toda la matriz y mostrarla: O(filas x columnas)
    public void mostrar() {
        System.out.println("Libros por seccion y estante:");
        System.out.printf("%-12s %4s %4s %4s%n", "Seccion", "E0", "E1", "E2");
        for (int i = 0; i < estantes.length; i++) {
            System.out.printf("%-12s", secciones[i]);
            for (int j = 0; j < estantes[i].length; j++) {
                System.out.printf(" %4d", estantes[i][j]);
            }
            System.out.println();
        }
    }

    // Sumar una fila: total de libros de una seccion
    public int totalPorSeccion(int seccion) {
        int total = 0;
        for (int j = 0; j < estantes[seccion].length; j++) {
            total = total + estantes[seccion][j];
        }
        return total;
    }

    // Buscar el estante con mas libros
    public void estanteMasLleno() {
        int mayor = -1;
        int fila = 0;
        int columna = 0;
        for (int i = 0; i < estantes.length; i++) {
            for (int j = 0; j < estantes[i].length; j++) {
                if (estantes[i][j] > mayor) {
                    mayor = estantes[i][j];
                    fila = i;
                    columna = j;
                }
            }
        }
        System.out.println("Estante mas lleno: " + secciones[fila] + " - Estante " + columna + " (" + mayor + " libros)");
    }
}
