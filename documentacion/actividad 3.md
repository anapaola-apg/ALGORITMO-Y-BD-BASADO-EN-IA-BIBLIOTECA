# Actividad 3. Estructuras Lineales Dinámicas

## 3.1. Tipo de lista enlazada elegida y justificación

En el sistema de la biblioteca, los préstamos activos cambian todo el tiempo: aumentan cuando un lector se lleva un libro y disminuyen cuando lo devuelve. No se sabe de antemano cuántos préstamos habrá en un momento dado. Por eso se usa una lista enlazada para los libros prestados, y el catálogo, que sí tiene un tamaño conocido, se mantiene en el vector de la Actividad 2.

Un vector no es adecuado para este caso, porque tiene un tamaño fijo y, al devolver un libro que está en el medio, habría que desplazar todos los elementos siguientes para tapar el hueco. En una lista enlazada la cantidad de nodos crece y se reduce según se necesite, y eliminar un préstamo solo consiste en cambiar un enlace.

**Tipo elegido: lista enlazada simple.**

| Tipo | ¿Se usa? | Motivo |
|---|---|---|
| Simple | Sí | Solo se recorre de principio a fin y, para eliminar, basta recordar el nodo anterior mientras se recorre. |
| Doble | No | Permite recorrer hacia atrás, pero no es necesario. Retroceder lo resuelve la pila del historial (Actividad 4) y cada nodo gastaría un enlace adicional. |
| Circular | No | Sirve para procesos que se repiten en ciclo; los préstamos tienen un inicio y un final. |

Además, la lista guarda una referencia al último nodo (`cola`), lo que permite insertar un préstamo al final de forma inmediata. Las reservas y la lista de espera se atienden por orden de llegada, por lo que se resuelven con la cola de la Actividad 4.

La lista no copia los libros: guarda los mismos objetos `Libro` del `CatalogoVector`. Así, al prestar o devolver, cambia el campo `disponible` del libro del catálogo.

```
cabeza → [L001 | Luissani] → [L006 | Carlos] → [L003 | Luissani] → null
                                                      ↑
                                                    cola
```

## 3.2. Operaciones implementadas

Se crearon dos clases en el paquete `sistemagestionbiblioteca`: `NodoPrestamo` (un nodo de la lista) y `ListaPrestamos` (la lista completa). Se implementaron las cuatro operaciones: inserción, recorrido, búsqueda y eliminación.

### Clase NodoPrestamo

```java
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
```

### Atributos de ListaPrestamos

```java
NodoPrestamo cabeza;  // primer nodo
NodoPrestamo cola;    // ultimo nodo (insertar al final en O(1))
int tamano;           // cantidad de prestamos activos
```

### Inserción: registrar un préstamo

Si el libro ya está prestado, no se agrega y el método devuelve `false`. Si está disponible, se crea un nodo, se enlaza al final de la lista y el libro pasa a no disponible.

```java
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
```

### Recorrido: mostrar los préstamos activos

Se parte de la cabeza y se avanza nodo por nodo hasta llegar a `null`.

```java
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
```

### Búsqueda: buscar un préstamo por código de libro

Se recorre la lista hasta encontrar el código; si no existe, devuelve `null`.

```java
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
```

### Eliminación: devolver un libro

Se busca el nodo recordando el anterior. Luego se enlaza el anterior con el siguiente para saltar el nodo eliminado, se actualiza la cola si era el último y el libro vuelve a estar disponible.

```java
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
        cabeza = actual.siguiente;             // eliminar el primero
    } else {
        anterior.siguiente = actual.siguiente; // saltar el nodo
    }
    if (actual == cola) {
        cola = anterior;                       // actualizar el ultimo
    }
    actual.libro.disponible = true;
    tamano--;
    return true;
}
```

### Conteo: préstamos de un usuario

```java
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
```

### Prueba en el programa principal

```java
ListaPrestamos prestamos = new ListaPrestamos();

System.out.println("\n1. Registro inicial de prestamos:");
prestamos.prestar(catalogo.buscarPorCodigo("L001"), "Luissani");
prestamos.prestar(catalogo.buscarPorCodigo("L006"), "Carlos");
prestamos.prestar(catalogo.buscarPorCodigo("L003"), "Luissani");
prestamos.mostrar();

System.out.println("\nTotal de prestamos de Luissani: "
        + prestamos.contarPorUsuario("Luissani"));

System.out.println("\n2. Intento de prestar L006 a Milthom:");
prestamos.prestar(catalogo.buscarPorCodigo("L006"), "Milthom");

System.out.println("\n3. Devolucion del libro L006:");
if (prestamos.devolver("L006")) {
    System.out.println("  -> Libro L006 devuelto correctamente.");
}
prestamos.mostrar();
```

## 3.3. Eficiencia y evidencias

| Operación | Método | Costo | Motivo |
|---|---|---|---|
| Inserción | `prestar` | O(1) | Se enlaza al final usando la referencia a la cola. |
| Recorrido | `mostrar` | O(n) | Visita cada nodo una vez. |
| Búsqueda | `buscar` | O(n) | En el peor caso recorre toda la lista. |
| Conteo | `contarPorUsuario` | O(n) | Recorre toda la lista. |
| Eliminación | `devolver` | O(n) | Busca el nodo (O(n)); desenlazarlo es O(1). |

Insertar es inmediato porque se conoce el último nodo. Buscar y eliminar dependen de la cantidad de préstamos activos (n), ya que en el peor caso se recorre toda la lista. Para el tamaño de la biblioteca de ejemplo, esto es más que suficiente.

**Captura de ejecución**

<p align="center">
  <img src="../evidencias/actividad3.png" alt="Salida en consola de la lista enlazada de préstamos" width="500">
</p>

<p align="center"><em>Figura 3.1. Salida en consola de la lista enlazada de préstamos.</em></p>

[Abrir captura en tamaño completo](../evidencias/actividad3.png)

Lo que muestra la captura:

- **Paso 1 (inserción y recorrido):** se registran tres préstamos y se recorre la lista. Luissani tiene dos libros (búsqueda y conteo).
- **Paso 2:** se respeta la restricción de que un libro prestado no se puede volver a prestar hasta que se devuelva; el intento de Milthom es rechazado.
- **Paso 3 (eliminación):** se elimina L006 de la lista y quedan dos préstamos activos.

## 3.4. Conclusión de la actividad

La lista enlazada simple resultó adecuada para gestionar los préstamos de la biblioteca, porque su cantidad cambia constantemente y no puede definirse de antemano. Frente al vector, permite insertar y eliminar sin desplazar elementos, y su costo de inserción es constante gracias a la referencia al último nodo.

Se eligió la versión simple porque el sistema solo necesita recorrer hacia adelante; el retroceso se resuelve con la pila de la Actividad 4. Además, la lista trabaja con los mismos objetos `Libro` del catálogo, por lo que cada préstamo o devolución actualiza su disponibilidad y queda integrada con el resto del sistema.

Los métodos `prestar` y `devolver` devuelven `true` o `false`, lo que permite al programa principal decidir qué hacer después, por ejemplo registrar la acción en el historial o atender la cola de reservas.
