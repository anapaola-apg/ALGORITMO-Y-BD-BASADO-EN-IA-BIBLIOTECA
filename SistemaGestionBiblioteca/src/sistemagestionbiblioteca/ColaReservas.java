package sistemagestionbiblioteca;

// Actividad 4: COLA para gestionar las reservas
// FIFO: el primero en entrar es el primero en salir.
public class ColaReservas {

    private static class Reserva {
        String solicitante;
        Libro libro;

        public Reserva(String solicitante, Libro libro) {
            this.solicitante = solicitante;
            this.libro = libro;
        }
    }

    private Reserva[] reservas;
    private int frente;
    private int fin;
    private int cantidad;

    public ColaReservas(int capacidad) {
        reservas = new Reserva[capacidad];
        frente = 0;
        fin = -1;
        cantidad = 0;
    }

    // Registrar una reserva: O(1)
    public void registrarReserva(String solicitante, Libro libro) {

        if (cantidad == reservas.length) {
            System.out.println("La cola de reservas esta llena.");
            return;
        }

        if (libro == null) {
            System.out.println("El libro no existe.");
            return;
        }

        if (libro.disponible) {
            System.out.println(
                "El libro esta disponible. No necesita reserva."
            );
            return;
        }

        fin = (fin + 1) % reservas.length;
        reservas[fin] = new Reserva(solicitante, libro);
        cantidad++;

        System.out.println("Reserva registrada para: " + solicitante);
    }

    // Atender la primera reserva solo si el libro esta disponible.
    public void atenderReserva(ListaPrestamos prestamos, HistorialPila historial) {

        if (estaVacia()) {
            System.out.println("No hay reservas pendientes.");
            return;
        }

        if (prestamos == null) {
            System.out.println("No se pudo comprobar el prestamo.");
            return;
        }

        Reserva reserva = reservas[frente];

        // Comprobar disponibilidad del libro.
        if (!reserva.libro.disponible) {

            System.out.println("\n--- RESERVA PENDIENTE ---");
            System.out.println("Solicitante: " + reserva.solicitante);
            System.out.println("Libro: " + reserva.libro.titulo);
            System.out.println("Codigo: " + reserva.libro.codigo);

            System.out.println(
                "El libro sigue prestado. La reserva permanece en la cola."
            );

            return;
        }

        // Si esta disponible, registrar el prestamo.
        if (prestamos.prestar(reserva.libro, reserva.solicitante)) {

            // Guardar el prestamo en la pila para poder deshacerlo.
            historial.registrarPrestamo(reserva.libro, reserva.solicitante);

            System.out.println("\n--- RESERVA ATENDIDA ---");
            System.out.println("Solicitante: " + reserva.solicitante);
            System.out.println("Libro: " + reserva.libro.titulo);
            System.out.println("Codigo: " + reserva.libro.codigo);

            // Retirar la reserva de la cola.
            reservas[frente] = null;
            frente = (frente + 1) % reservas.length;
            cantidad--;

        } else {

            System.out.println(
                "No se pudo realizar el prestamo. "
                + "La reserva sigue pendiente."
            );
        }
    }

    // Consultar la primera reserva: O(1)
    public void consultarPrimeraReserva() {

        if (estaVacia()) {
            System.out.println("No hay reservas pendientes.");
            return;
        }

        Reserva reserva = reservas[frente];

        System.out.println("Primera reserva:");
        System.out.println("Solicitante: " + reserva.solicitante);
        System.out.println("Libro: " + reserva.libro.titulo);
        System.out.println("Codigo: " + reserva.libro.codigo);
    }

    // Verificar si la cola esta vacia: O(1)
    public boolean estaVacia() {
        return cantidad == 0;
    }

    // Mostrar todas las reservas: O(n)
    public void mostrarReservas() {

        System.out.println("\n--- COLA DE RESERVAS ---");

        if (estaVacia()) {
            System.out.println("No hay reservas pendientes.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {

            int posicion = (frente + i) % reservas.length;
            Reserva reserva = reservas[posicion];

            System.out.println(
                (i + 1) + ". " + reserva.solicitante
                + " - " + reserva.libro.titulo
            );
        }
    }
}