package sistemagestionbiblioteca;

// Actividad 3: LISTA ENLAZADA SIMPLE de libros prestados.
// Por que lista enlazada: la cantidad de prestamos activos cambia todo el tiempo
// (crece al prestar, se reduce al devolver) y no se sabe de antemano; un vector
// tendria tamano fijo y obligaria a desplazar elementos al eliminar.
// Por que SIMPLE: solo recorremos hacia adelante y la eliminacion se resuelve
// con un puntero "anterior"; no necesitamos retroceder (eso lo hace la pila).
public class ListaPrestamos {

    NodoPrestamo cabeza;
    NodoPrestamo cola;   // referencia al ultimo nodo para insertar al final en O(1)
    int tamano;

    public ListaPrestamos() {
        cabeza = null;
        cola = null;
        tamano = 0;
    }

    // Prestar: marca el libro como no disponible e inserta al final: O(1)
    public boolean prestar(Libro libro, String usuario) {
        if (!libro.disponible) {
            System.out.println("El libro " + libro.codigo + " ya esta prestado");
            return false;
        }
        NodoPrestamo nuevo = new NodoPrestamo(libro, usuario);
        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        libro.disponible = false;
        tamano++;
        return true;
    }

    // Recorrer y mostrar todos los prestamos activos: O(n)
    public void mostrar() {
        System.out.println("Prestamos activos (" + tamano + "):");
        if (cabeza == null) {
            System.out.println("  (ninguno)");
            return;
        }
        NodoPrestamo actual = cabeza;
        while (actual != null) {
            System.out.println("  " + actual.libro.codigo + " | " + actual.libro.titulo
                    + " -> " + actual.usuario);
            actual = actual.siguiente;
        }
    }

    // Busqueda por codigo de libro: O(n)
    public NodoPrestamo buscar(String codigo) {
        NodoPrestamo actual = cabeza;
        while (actual != null) {
            if (actual.libro.codigo.equals(codigo)) {
                return actual;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // Devolver: elimina el nodo y deja el libro disponible: O(n)
    public boolean devolver(String codigo) {
        NodoPrestamo anterior = null;
        NodoPrestamo actual = cabeza;
        while (actual != null && !actual.libro.codigo.equals(codigo)) {
            anterior = actual;
            actual = actual.siguiente;
        }
        if (actual == null) {
            return false; // no estaba prestado
        }
        if (anterior == null) {
            cabeza = actual.siguiente;        // eliminar el primero
        } else {
            anterior.siguiente = actual.siguiente; // saltar el nodo
        }
        if (actual == cola) {
            cola = anterior;                  // actualizar el ultimo
        }
        actual.libro.disponible = true;
        tamano--;
        return true;
    }

    // Cuantos libros tiene prestados un usuario: O(n)
    public int contarPorUsuario(String usuario) {
        int contador = 0;
        NodoPrestamo actual = cabeza;
        while (actual != null) {
            if (actual.usuario.equals(usuario)) {
                contador++;
            }
            actual = actual.siguiente;
        }
        return contador;
    }
}