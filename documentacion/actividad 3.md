# Actividad 3. Estructuras Lineales Dinámicas

## 3.1. Tipo de lista enlazada elegida y justificación

En el sistema de gestión de biblioteca, los préstamos activos cambian constantemente: aumentan cuando un lector solicita un libro y disminuyen cuando lo devuelve. Como no se conoce de antemano la cantidad de préstamos que tendrá el sistema, se utiliza una lista enlazada para almacenar los libros prestados. El catálogo general, en cambio, se mantiene en el vector implementado en la Actividad 2.

Un vector no resulta adecuado para administrar los préstamos activos, porque tiene un tamaño definido y, al eliminar un elemento ubicado en medio, sería necesario desplazar los elementos siguientes. Una lista enlazada permite agregar y eliminar nodos según las necesidades del sistema, sin realizar esos desplazamientos.

**Tipo elegido: lista enlazada simple.**

| Tipo     | ¿Se usa? | Motivo                                                                                                                                          |
| -------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| Simple   | Sí       | Permite recorrer los préstamos desde el primer nodo hasta el último. Para eliminar un nodo, basta con conservar la referencia al nodo anterior. |
| Doble    | No       | Permite recorrer la lista en ambos sentidos, pero el sistema no necesita esa operación. Además, cada nodo requeriría un enlace adicional.       |
| Circular | No       | Está orientada a recorridos repetitivos o cíclicos, mientras que los préstamos tienen un inicio y un final.                                     |

La lista también mantiene una referencia al último nodo (`cola`), lo que permite insertar nuevos préstamos al final en tiempo constante, O(1).

Es necesario diferenciar esta estructura de la cola de reservas: la lista enlazada de esta actividad registra los libros que ya fueron prestados y quién los tiene; las reservas se gestionan por orden de llegada mediante la cola FIFO desarrollada en la Actividad 4.

La lista no crea copias de los libros. Almacena referencias a los mismos objetos `Libro` del `CatalogoVector`. De esta manera, cuando se registra un préstamo o una devolución, se actualiza directamente el atributo `disponible` del libro correspondiente en el catálogo.

**Representación de la lista enlazada simple:**

```text
cabeza → [L001 | Luissani] → [L006 | Carlos] → [L003 | Luissani] → null
                                                      ↑
                                                    cola
```

## 3.2. Operaciones implementadas

Para implementar esta estructura se crearon dos clases dentro del paquete `sistemagestionbiblioteca`: `NodoPrestamo`, que representa cada nodo de la lista, y `ListaPrestamos`, que administra los préstamos activos.

Se desarrollaron las operaciones de inserción, recorrido, búsqueda y eliminación. También se incorporó un método para contar los préstamos registrados a nombre de un usuario.

### Clase NodoPrestamo

Cada nodo almacena una referencia al objeto `Libro`, el nombre del usuario que tiene el libro y un enlace al siguiente nodo.

```java
public class NodoPrestamo {

    Libro libro;
    String usuario;
    NodoPrestamo siguiente;

    public NodoPrestamo(Libro libro, String usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.siguiente = null;
    }
}
```

### Atributos de ListaPrestamos

La clase `ListaPrestamos` utiliza tres atributos para administrar la estructura:

```java
NodoPrestamo cabeza;  // Primer nodo de la lista
NodoPrestamo cola;    // Último nodo de la lista
int tamano;           // Cantidad de préstamos activos
```

La referencia `cabeza` permite iniciar el recorrido, mientras que `cola` facilita la inserción al final sin recorrer toda la lista. El atributo `tamano` mantiene el número de préstamos registrados.

### Inserción: registrar un préstamo

El método `prestar` verifica primero si el libro está disponible. Si ya se encuentra prestado, no permite registrar otro préstamo del mismo ejemplar y devuelve `false`.

Si está disponible, crea un nuevo nodo y lo enlaza al final de la lista. Finalmente, actualiza el estado del libro a no disponible e incrementa el tamaño de la lista.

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

El método `mostrar` comienza desde la cabeza y avanza mediante el atributo `siguiente` hasta llegar a `null`. Durante el recorrido muestra el código del libro, su título y el usuario responsable del préstamo.

```java
public void mostrar() {
    System.out.println("Prestamos activos (" + tamano + "):");

    if (cabeza == null) {
        System.out.println("  (ninguno)");
        return;
    }

    NodoPrestamo actual = cabeza;

    while (actual != null) {
        System.out.println("  " + actual.libro.codigo + " | "
                + actual.libro.titulo + " -> " + actual.usuario);
        actual = actual.siguiente;
    }
}
```

### Búsqueda: buscar un préstamo por código de libro

El método `buscar` recorre la lista y compara el código solicitado con el código almacenado en cada nodo. Si encuentra una coincidencia, devuelve el nodo correspondiente. Si termina el recorrido sin encontrarlo, devuelve `null`.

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

El método `devolver` busca el préstamo mediante el código del libro y conserva una referencia al nodo anterior.

Cuando encuentra el registro, modifica los enlaces para retirar el nodo de la lista. Si se elimina el primer nodo, actualiza `cabeza`; si se elimina el último, actualiza `cola`. Finalmente, cambia el estado del libro a disponible y disminuye el tamaño de la lista.

Si el código no existe en los préstamos activos, el método devuelve `false`.

```java
public boolean devolver(String codigo) {
    NodoPrestamo anterior = null;
    NodoPrestamo actual = cabeza;

    while (actual != null && !actual.libro.codigo.equals(codigo)) {
        anterior = actual;
        actual = actual.siguiente;
    }

    if (actual == null) {
        return false;
    }

    if (anterior == null) {
        cabeza = actual.siguiente;
    } else {
        anterior.siguiente = actual.siguiente;
    }

    if (actual == cola) {
        cola = anterior;
    }

    actual.libro.disponible = true;
    tamano--;
    return true;
}
```

### Conteo: préstamos de un usuario

El método `contarPorUsuario` recorre todos los nodos y compara el nombre del usuario con el registrado en cada préstamo. Cada coincidencia incrementa el contador, que finalmente devuelve la cantidad de libros prestados a esa persona.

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

Para comprobar el funcionamiento de la lista se registran tres préstamos utilizando libros del catálogo. Luego se muestra la lista, se cuenta la cantidad de préstamos de Luissani, se intenta prestar nuevamente el libro L006 y, finalmente, se registra su devolución.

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

| Operación   | Método             | Costo | Motivo                                                        |
| ----------- | ------------------ | ----- | ------------------------------------------------------------- |
| Inserción   | `prestar`          | O(1)  | Inserta al final utilizando la referencia `cola`.             |
| Recorrido   | `mostrar`          | O(n)  | Visita cada nodo de la lista.                                 |
| Búsqueda    | `buscar`           | O(n)  | Puede recorrer todos los préstamos hasta encontrar el código. |
| Conteo      | `contarPorUsuario` | O(n)  | Recorre la lista para contar las coincidencias.               |
| Eliminación | `devolver`         | O(n)  | Busca el nodo que se eliminará; el cambio de enlaces es O(1). |

La inserción tiene un costo constante porque la lista conserva una referencia al último nodo. En cambio, la búsqueda, el recorrido, el conteo y la localización del nodo que se eliminará dependen de la cantidad de préstamos activos.

**Captura de ejecución**

<p align="center">
  <img src="../evidencias/actividad3.png" alt="Salida en consola de la lista enlazada de préstamos" width="500">
</p>

<p align="center">
  <em>Figura 3.1. Salida en consola de la lista enlazada de préstamos.</em>
</p>

[Abrir captura en tamaño completo](../evidencias/actividad3.png)

La captura permite comprobar las siguientes operaciones:

- **Paso 1 (inserción y recorrido):** se registran tres préstamos y se muestra el contenido de la lista. También se comprueba que Luissani tiene dos libros prestados.
- **Paso 2 (validación):** se intenta registrar nuevamente el libro L006 a nombre de Milthom. El sistema rechaza la operación porque el ejemplar ya está prestado.
- **Paso 3 (eliminación):** se devuelve el libro L006. El nodo correspondiente se elimina de la lista y quedan dos préstamos activos.

## 3.4. Conclusión de la actividad

La lista enlazada simple permitió gestionar los préstamos activos de la biblioteca de acuerdo con las operaciones del sistema. Su estructura dinámica facilita registrar nuevos préstamos y retirar los que ya fueron devueltos, sin necesidad de desplazar elementos como ocurriría en un vector.

Se eligió la lista simple porque los préstamos se recorren desde el primer nodo hasta el último y no se requiere desplazamiento en ambos sentidos. La referencia al último nodo permite insertar nuevos préstamos en O(1), mientras que la búsqueda y la eliminación requieren recorrer la lista.

Finalmente, al trabajar con los mismos objetos `Libro` del catálogo, cada préstamo y devolución actualiza su disponibilidad. Esto permite mantener sincronizada la información del catálogo con los préstamos activos y facilita la integración con el historial de acciones y la cola de reservas desarrollados en la Actividad 4.

