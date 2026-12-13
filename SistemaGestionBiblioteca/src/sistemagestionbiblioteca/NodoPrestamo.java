package sistemagestionbiblioteca;

// Actividad 3: nodo de la lista enlazada simple de prestamos
public class NodoPrestamo {

    Libro libro;            // se reutiliza la clase Libro comun
    String usuario;         // quien tiene el libro
    NodoPrestamo siguiente; // enlace al siguiente nodo

    public NodoPrestamo(Libro libro, String usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.siguiente = null;
    }
}