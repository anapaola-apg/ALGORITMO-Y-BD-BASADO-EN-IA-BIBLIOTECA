package sistemagestionbiblioteca;

public class Libro {

    String codigo;
    String titulo;
    String autor;
    String categoria;
    int seccion;      // fila de la matriz
    int estante;      // columna de la matriz
    boolean disponible;

    public Libro(String codigo, String titulo, String autor, String categoria, int seccion, int estante) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.seccion = seccion;
        this.estante = estante;
        this.disponible = true;
    }

    public void mostrar() {
        String estado = disponible ? "Disponible" : "Prestado";
        System.out.println(codigo + " | " + titulo + " | " + autor + " | " + categoria
                + " | Seccion " + seccion + " - Estante " + estante + " | " + estado);
    }
}
