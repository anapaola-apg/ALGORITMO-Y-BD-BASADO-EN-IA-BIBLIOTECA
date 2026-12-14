

package sistemagestionbiblioteca;

// Actividad 5: ORDENAMIENTO Y BUSQUEDA RECURSIVA
public class OrdenamientoRecursivo {

    // Ordenar catalogo por titulo usando QuickSort recursivo
    public static void ordenarPorTitulo(CatalogoVector catalogo) {
        if (catalogo == null || catalogo.cantidad <= 1) {
            return;
        }

        quickSort(catalogo.libros, 0, catalogo.cantidad - 1);

        System.out.println("Catalogo ordenado por titulo correctamente.");
    }

    // Metodo QuickSort recursivo
    private static void quickSort(Libro[] libros, int inicio, int fin) {
        if (inicio < fin) {
            int pivote = particionar(libros, inicio, fin);

            quickSort(libros, inicio, pivote - 1);
            quickSort(libros, pivote + 1, fin);
        }
    }

    // Dividir el vector tomando como pivote el ultimo libro
    private static int particionar(Libro[] libros, int inicio, int fin) {
        String pivote = libros[fin].titulo;
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (libros[j].titulo.compareToIgnoreCase(pivote) <= 0) {
                i++;

                Libro temporal = libros[i];
                libros[i] = libros[j];
                libros[j] = temporal;
            }
        }

        Libro temporal = libros[i + 1];
        libros[i + 1] = libros[fin];
        libros[fin] = temporal;

        return i + 1;
    }

    // Buscar un libro por codigo utilizando recursividad
    public static Libro buscarPorCodigo(
            CatalogoVector catalogo, String codigo) {

        if (catalogo == null || codigo == null) {
            return null;
        }

        return buscarRecursivo(
            catalogo.libros, codigo, 0, catalogo.cantidad
        );
    }

    // Metodo de busqueda recursiva
    private static Libro buscarRecursivo(
            Libro[] libros, String codigo, int posicion, int cantidad) {

        // Caso base: se termino el recorrido
        if (posicion >= cantidad) {
            return null;
        }

        // Verificar si encontramos el libro
        if (libros[posicion].codigo.equalsIgnoreCase(codigo)) {
            return libros[posicion];
        }

        // Llamada recursiva
        return buscarRecursivo(
            libros, codigo, posicion + 1, cantidad
        );
    }

    // Mostrar catalogo mediante recorrido recursivo
    public static void mostrarCatalogo(CatalogoVector catalogo) {
        System.out.println("\n--- CATALOGO RECURSIVO ---");

        if (catalogo == null || catalogo.cantidad == 0) {
            System.out.println("El catalogo esta vacio.");
            return;
        }

        mostrarRecursivo(catalogo.libros, 0, catalogo.cantidad);
    }

    private static void mostrarRecursivo(
            Libro[] libros, int posicion, int cantidad) {

        // Caso base
        if (posicion >= cantidad) {
            return;
        }

        // Mostrar libro actual
        libros[posicion].mostrar();

        // Llamada recursiva
        mostrarRecursivo(libros, posicion + 1, cantidad);
    }
}
