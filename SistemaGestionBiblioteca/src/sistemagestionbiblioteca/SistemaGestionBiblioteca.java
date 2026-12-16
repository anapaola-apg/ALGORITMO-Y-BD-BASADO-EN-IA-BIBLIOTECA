package sistemagestionbiblioteca;

public class SistemaGestionBiblioteca {

    public static void main(String[] args) {

        // ESTRUCTURAS PRINCIPALES
        CatalogoVector catalogo = new CatalogoVector(20);
        MapaEstantes mapa = new MapaEstantes();
        ListaPrestamos prestamos = new ListaPrestamos();

        // ACTIVIDAD 4: PILA Y COLA
        HistorialPila historial = new HistorialPila(50);
        ColaReservas reservas = new ColaReservas(20);

        // REGISTRO DE LIBROS
        // Secciones: 0 Ciencias, 1 Literatura,
        // 2 Historia, 3 Tecnologia.

        Libro[] nuevos = {

            new Libro("L001", "Cien anos de soledad",
                    "Garcia Marquez", "Literatura", 1, 0),

            new Libro("L002", "La ciudad y los perros",
                    "Vargas Llosa", "Literatura", 1, 0),

            new Libro("L003", "Breve historia del tiempo",
                    "Hawking", "Ciencias", 0, 1),

            new Libro("L004", "El origen de las especies",
                    "Darwin", "Ciencias", 0, 2),

            new Libro("L005", "Historia del Peru",
                    "Basadre", "Historia", 2, 0),

            new Libro("L006", "Estructuras de datos en Java",
                    "Weiss", "Tecnologia", 3, 1),

            new Libro("L007", "Inteligencia artificial",
                    "Russell", "Tecnologia", 3, 1),

            new Libro("L008", "Algoritmos",
                    "Cormen", "Tecnologia", 3, 1)
        };

        // Registrar libros en el vector y la matriz.
        for (int i = 0; i < nuevos.length; i++) {
            catalogo.registrar(nuevos[i]);
            mapa.ubicarLibro(nuevos[i]);
        }

        // ACTIVIDAD 2: VECTOR
        System.out.println("\n===== VECTOR: CATALOGO =====");

        catalogo.listar();

        System.out.println("\nBuscar libro L006:");

        Libro encontrado = catalogo.buscarPorCodigo("L006");

        if (encontrado != null) {
            encontrado.mostrar();
        } else {
            System.out.println("No se encontro el libro.");
        }

        System.out.println("Libros de Tecnologia: "
                + catalogo.contarPorCategoria("Tecnologia"));

        // ACTIVIDAD 2: MATRIZ
        System.out.println("\n===== MATRIZ: SECCIONES Y ESTANTES =====");

        mapa.mostrar();

        System.out.println("Total en Literatura: "
                + mapa.totalPorSeccion(1));

        mapa.estanteMasLleno();

        // ACTIVIDAD 3: LISTA ENLAZADA
        System.out.println("\n===== LISTA ENLAZADA: PRESTAMOS =====");

        System.out.println("\n1. Registro inicial de prestamos:");

        Libro libro1 = catalogo.buscarPorCodigo("L001");
        Libro libro2 = catalogo.buscarPorCodigo("L006");
        Libro libro3 = catalogo.buscarPorCodigo("L003");

        if (prestamos.prestar(libro1, "Luissani")) {
            historial.registrarPrestamo(libro1, "Luissani");
        }

        if (prestamos.prestar(libro2, "Carlos")) {
            historial.registrarPrestamo(libro2, "Carlos");
        }

        if (prestamos.prestar(libro3, "Luissani")) {
            historial.registrarPrestamo(libro3, "Luissani");
        }

        prestamos.mostrar();

        System.out.println("\nTotal de prestamos de Luissani: "
                + prestamos.contarPorUsuario("Luissani"));

        // Intentar prestar un libro que ya esta prestado.
        System.out.println("\n2. Intento de prestar L006 a Milthom:");

        if (prestamos.prestar(
                catalogo.buscarPorCodigo("L006"), "Milthom")) {

            historial.registrarPrestamo(
                    catalogo.buscarPorCodigo("L006"), "Milthom");
        }

        // Devolucion de un libro.
        System.out.println("\n3. Devolucion del libro L006:");

        NodoPrestamo prestamoDevuelto = prestamos.buscar("L006");

        if (prestamoDevuelto != null) {

            Libro libroDevuelto = prestamoDevuelto.libro;
            String usuarioDevuelto = prestamoDevuelto.usuario;

            if (prestamos.devolver("L006")) {

                historial.registrarDevolucion(
                        libroDevuelto, usuarioDevuelto);

                System.out.println(
                        "Libro L006 devuelto correctamente.");
            }

        } else {
            System.out.println(
                    "No se encontro un prestamo para L006.");
        }

        System.out.println("\nPrestamos activos despues de la devolucion:");

        prestamos.mostrar();

        // ACTIVIDAD 4: PILA LIFO
        System.out.println("\n===== ACTIVIDAD 4: PILA LIFO =====");

        historial.mostrarHistorial();

        System.out.println("\nConsultar ultima operacion:");

        historial.consultarCima();

        System.out.println("\nDeshaciendo la ultima operacion:");

        historial.deshacer(prestamos);

        System.out.println("\nPrestamos activos despues de deshacer:");

        prestamos.mostrar();

        System.out.println("\nHistorial actualizado:");

        historial.mostrarHistorial();

        // ACTIVIDAD 4: COLA FIFO
        System.out.println("\n===== ACTIVIDAD 4: COLA FIFO =====");

        System.out.println("\nRegistrar reservas:");

        reservas.registrarReserva(
                "Ana", catalogo.buscarPorCodigo("L001"));

        reservas.registrarReserva(
                "Milthom", catalogo.buscarPorCodigo("L003"));

        reservas.mostrarReservas();

        System.out.println("\nConsultar primera reserva:");

        reservas.consultarPrimeraReserva();

        // Intentar atender la reserva mientras L001 sigue prestado.
        System.out.println("\nPrimera comprobacion de la cola:");

        reservas.atenderReserva(prestamos, historial);

        System.out.println("\nReservas pendientes:");

        reservas.mostrarReservas();

        // Devolucion de L001 por parte de Luissani.
        System.out.println("\nDevolucion de L001 por Luissani:");

        NodoPrestamo prestamoL001 = prestamos.buscar("L001");

        if (prestamoL001 != null) {

            Libro libroDevuelto = prestamoL001.libro;
            String usuarioDevuelto = prestamoL001.usuario;

            if (prestamos.devolver("L001")) {

                historial.registrarDevolucion(
                        libroDevuelto, usuarioDevuelto);

                System.out.println("L001 devuelto correctamente.");
            }

        } else {
            System.out.println("No se encontro el prestamo de L001.");
        }

        // Atender nuevamente la cola despues de la devolucion.
        System.out.println("\nSegunda comprobacion de la cola:");

        reservas.atenderReserva(prestamos, historial);

        System.out.println("\nReservas que siguen pendientes:");

        reservas.mostrarReservas();

        System.out.println("\nPrestamos activos:");

        prestamos.mostrar();

        // ACTIVIDAD 5: ORDENAMIENTO RECURSIVO
        System.out.println("\n===== ACTIVIDAD 5: QUICKSORT RECURSIVO =====");

        OrdenamientoRecursivo.ordenarPorTitulo(catalogo);

        System.out.println("\nCatalogo ordenado alfabeticamente:");

        catalogo.listar();

        // ACTIVIDAD 5: BUSQUEDA RECURSIVA
        System.out.println("\n===== BUSQUEDA RECURSIVA =====");

        System.out.println("\nBuscar libro L006:");

        Libro resultado = OrdenamientoRecursivo.buscarPorCodigo(
                catalogo, "L006");

        if (resultado != null) {
            resultado.mostrar();
        } else {
            System.out.println("Libro no encontrado.");
        }

        // RECORRIDO RECURSIVO
        System.out.println("\n===== RECORRIDO RECURSIVO =====");

        OrdenamientoRecursivo.mostrarCatalogo(catalogo);

        // ACTIVIDAD 6: GRAFOS Y BUSQUEDA (A*)
        System.out.println("\n===== ACTIVIDAD 6: GRAFO Y RUTA AL LIBRO =====");
        GrafoBiblioteca grafo = GrafoBiblioteca.crearGrafoBibliotecaPorDefecto();
        grafo.mostrarMapaConexiones();

        if (resultado != null) {
            String nombreSeccion = obtenerNombreSeccion(resultado.seccion);
            grafo.mostrarRutaParaLibro(
                    resultado.codigo,
                    resultado.titulo,
                    nombreSeccion,
                    resultado.estante
            );
        }

        grafo.recorrerDFS("Recepcion");
        grafo.buscarRutaMasCortaBFS("Recepcion", "Tecnologia");

        // ACTIVIDAD 7: ARBOL DE DECISION BASADO EN IA BASICA
        System.out.println("\n===== ACTIVIDAD 7: ARBOL DE DECISION (IA BASICA) =====");
        ArbolRecomendacion arbol = new ArbolRecomendacion();
        arbol.mostrarEstructuraArbol();

        arbol.evaluarYRecomendar(catalogo, "Tecnologia", "Inteligencia", true, grafo);
        arbol.evaluarYRecomendar(catalogo, "Literatura", "Novela", true, grafo);
        arbol.listarRecomendacionesPorCategoria(catalogo, "Tecnologia");

        // ACTIVIDAD 8: INTEGRACION FINAL DEL SISTEMA
        System.out.println("\n===== ACTIVIDAD 8: INTEGRACION FINAL DEL SISTEMA =====");
        System.out.println("Secuencia: Milthom espera 'Breve historia del tiempo'.");

        System.out.println("\nPASO 1: Buscar el libro (recursividad)");
        Libro esperado = OrdenamientoRecursivo.buscarPorCodigo(catalogo, "L003");
        esperado.mostrar();

        System.out.println("\nPASO 2: Mientras espera, se le recomienda otro (arbol y grafo)");
        Libro sugerido = arbol.evaluarYRecomendar(
                catalogo, "Ciencias", "Ciencias", true, grafo);

        System.out.println("\nPASO 3: Se presta el libro recomendado (lista y pila)");
        if (sugerido != null && prestamos.prestar(sugerido, "Milthom")) {
            historial.registrarPrestamo(sugerido, "Milthom");
        }

        System.out.println("\nPASO 4: Luissani devuelve el libro esperado (lista y pila)");
        if (prestamos.devolver("L003")) {
            historial.registrarDevolucion(esperado, "Luissani");
        }

        System.out.println("\nPASO 5: Se atiende la reserva de Milthom (cola)");
        reservas.atenderReserva(prestamos, historial);

        System.out.println("\nPASO 6: Ruta para recoger su libro (grafo)");
        grafo.mostrarRutaParaLibro(esperado.codigo, esperado.titulo,
                obtenerNombreSeccion(esperado.seccion), esperado.estante);

        System.out.println("\nPASO 7: Estado final (historial acumulado del sistema)");
        prestamos.mostrar();
        historial.mostrarHistorial();
        reservas.mostrarReservas();
    }

    private static String obtenerNombreSeccion(Object seccion) {
        if (seccion == null) {
            return "Tecnologia";
        }
        String valor = String.valueOf(seccion).trim();
        switch (valor) {
            case "0":
                return "Ciencias";
            case "1":
                return "Literatura";
            case "2":
                return "Historia";
            case "3":
                return "Tecnologia";
            default:
                return valor;
        }
    }
}