package sistemagestionbiblioteca;

// Actividad 2: VECTOR para guardar el catalogo de libros
public class CatalogoVector {

    Libro[] libros;
    int cantidad;

    public CatalogoVector(int capacidad) {
        libros = new Libro[capacidad];
        cantidad = 0;
    }

    // Guardar un libro en la siguiente posicion libre: O(1)
    public void registrar(Libro libro) {
        if (cantidad == libros.length) {
            System.out.println("El catalogo esta lleno");
            return;
        }
        libros[cantidad] = libro;
        cantidad++;
    }

    // Recorrer el vector y mostrar todos los libros: O(n)
    public void listar() {
        System.out.println("Catalogo de libros:");
        for (int i = 0; i < cantidad; i++) {
            libros[i].mostrar();
        }
    }

    // Busqueda secuencial por codigo: O(n)
    public Libro buscarPorCodigo(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (libros[i].codigo.equals(codigo)) {
                return libros[i];
            }
        }
        return null;
    }

    // Contar cuantos libros hay de una categoria: O(n)
    public int contarPorCategoria(String categoria) {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (libros[i].categoria.equals(categoria)) {
                contador++;
            }
        }
        return contador;
    }
}
