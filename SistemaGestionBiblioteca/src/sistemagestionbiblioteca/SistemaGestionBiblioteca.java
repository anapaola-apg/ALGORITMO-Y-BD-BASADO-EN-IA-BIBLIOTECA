package sistemagestionbiblioteca;

public class SistemaGestionBiblioteca {

    public static void main(String[] args) {

        CatalogoVector catalogo = new CatalogoVector(20);
        MapaEstantes mapa = new MapaEstantes();

        // Secciones: 0 Ciencias, 1 Literatura, 2 Historia, 3 Tecnologia
        Libro[] nuevos = {
            new Libro("L001", "Cien anos de soledad", "Garcia Marquez", "Literatura", 1, 0),
            new Libro("L002", "La ciudad y los perros", "Vargas Llosa", "Literatura", 1, 0),
            new Libro("L003", "Breve historia del tiempo", "Hawking", "Ciencias", 0, 1),
            new Libro("L004", "El origen de las especies", "Darwin", "Ciencias", 0, 2),
            new Libro("L005", "Historia del Peru", "Basadre", "Historia", 2, 0),
            new Libro("L006", "Estructuras de datos en Java", "Weiss", "Tecnologia", 3, 1),
            new Libro("L007", "Inteligencia artificial", "Russell", "Tecnologia", 3, 1),
            new Libro("L008", "Algoritmos", "Cormen", "Tecnologia", 3, 1)
        };

        // Registrar en el vector y ubicar en la matriz
        for (int i = 0; i < nuevos.length; i++) {
            catalogo.registrar(nuevos[i]);
            mapa.ubicarLibro(nuevos[i]);
        }

        System.out.println("===== VECTOR: CATALOGO =====");
        catalogo.listar();

        System.out.println();
        System.out.println("Buscar libro L006:");
        Libro encontrado = catalogo.buscarPorCodigo("L006");
        if (encontrado != null) {
            encontrado.mostrar();
        } else {
            System.out.println("No se encontro el libro");
        }

        System.out.println("Libros de Tecnologia: " + catalogo.contarPorCategoria("Tecnologia"));

        System.out.println();
        System.out.println("===== MATRIZ: SECCIONES Y ESTANTES =====");
        mapa.mostrar();
        System.out.println("Total en Literatura: " + mapa.totalPorSeccion(1));
        mapa.estanteMasLleno();
        System.out.println();
        
        System.out.println("\n===== LISTA ENLAZADA: PRESTAMOS =====");

        ListaPrestamos prestamos = new ListaPrestamos();

        // 1. Registro inicial de prestamos
        System.out.println("\n1. Registro inicial de prestamos:");

        prestamos.prestar(catalogo.buscarPorCodigo("L001"), "Luissani");
        prestamos.prestar(catalogo.buscarPorCodigo("L006"), "Carlos");
        prestamos.prestar(catalogo.buscarPorCodigo("L003"), "Luissani");

        prestamos.mostrar();

        System.out.println("\nTotal de prestamos de Luissani: "
                + prestamos.contarPorUsuario("Luissani"));

        // 2. Intento de prestar un libro que ya esta prestado
        System.out.println("\n2. Intento de prestar L006 a Milthom:");

        prestamos.prestar(catalogo.buscarPorCodigo("L006"), "Milthom");

        // 3. Devolucion de libro
        System.out.println("\n3. Devolucion del libro L006:");

        if (prestamos.devolver("L006")) {
            System.out.println("  -> Libro L006 devuelto correctamente.");
        } else {
            System.out.println("  -> No se encontro un prestamo para L006.");
        }

        System.out.println("\nPrestamos activos despues de la devolucion:");
        prestamos.mostrar();

    }
}
