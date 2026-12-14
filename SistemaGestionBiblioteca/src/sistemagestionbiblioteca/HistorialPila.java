
package sistemagestionbiblioteca;

// Actividad 4: PILA LIFO para historial y deshacer operaciones.
public class HistorialPila {

    private static class Operacion {
        String tipo;
        Libro libro;
        String usuario;

        public Operacion(String tipo, Libro libro, String usuario) {
            this.tipo = tipo;
            this.libro = libro;
            this.usuario = usuario;
        }
    }

    private Operacion[] historial;
    private int cima;

    public HistorialPila(int capacidad) {
        historial = new Operacion[capacidad];
        cima = -1;
    }

    // Registrar un prestamo.
    public void registrarPrestamo(Libro libro, String usuario) {
        apilar(new Operacion("PRESTAMO", libro, usuario));
    }

    // Registrar una devolucion.
    public void registrarDevolucion(Libro libro, String usuario) {
        apilar(new Operacion("DEVOLUCION", libro, usuario));
    }

    // Agregar una operacion: O(1).
    private void apilar(Operacion operacion) {
        if (cima == historial.length - 1) {
            System.out.println("El historial esta lleno.");
            return;
        }

        historial[++cima] = operacion;
        System.out.println("Operacion guardada: " + operacion.tipo);
    }

    // Deshacer la ultima operacion: O(n) por la lista de prestamos.
    public void deshacer(ListaPrestamos prestamos) {
        if (estaVacia()) {
            System.out.println("No hay operaciones para deshacer.");
            return;
        }

        Operacion operacion = historial[cima];

        if (operacion.tipo.equals("PRESTAMO")) {
            if (prestamos.devolver(operacion.libro.codigo)) {
                System.out.println("Se deshizo el prestamo de "
                        + operacion.libro.titulo);
            } else {
                System.out.println("No se pudo deshacer el prestamo.");
                return;
            }

        } else if (operacion.tipo.equals("DEVOLUCION")) {
            if (prestamos.prestar(operacion.libro, operacion.usuario)) {
                System.out.println("Se deshizo la devolucion de "
                        + operacion.libro.titulo);
            } else {
                System.out.println("No se pudo deshacer la devolucion.");
                return;
            }
        }

        historial[cima] = null;
        cima--;
    }

    // Consultar la cima: O(1).
    public void consultarCima() {
        if (estaVacia()) {
            System.out.println("El historial esta vacio.");
            return;
        }

        Operacion operacion = historial[cima];
        System.out.println("Ultima operacion: " + operacion.tipo
                + " - " + operacion.libro.titulo);
    }

    public boolean estaVacia() {
        return cima == -1;
    }

    // Mostrar historial desde la operacion mas reciente.
    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL DE OPERACIONES ---");

        if (estaVacia()) {
            System.out.println("No hay operaciones registradas.");
            return;
        }

        for (int i = cima; i >= 0; i--) {
            System.out.println(historial[i].tipo + " - "
                    + historial[i].libro.titulo + " - "
                    + historial[i].usuario);
        }
    }
}

