
# ACTIVIDAD 5. RECURSIVIDAD Y ALGORITMOS

## 5.1. Operación recursiva vinculada al problema

En el sistema de gestión de biblioteca se implementó una búsqueda recursiva para localizar libros dentro del catálogo mediante su código.

La búsqueda funciona de manera secuencial: comienza desde la primera posición del catálogo y compara el código de cada libro con el código solicitado. Si encuentra una coincidencia, devuelve el libro. Si no lo encuentra, continúa buscando en la siguiente posición mediante una llamada recursiva.

**Código Java implementado en `OrdenamientoRecursivo.java`:**

```java
public static Libro buscarPorCodigo(CatalogoVector catalogo, String codigo) {
    if (catalogo == null || codigo == null) {
        return null;
    }

    return buscarRecursivo(
        catalogo.libros, codigo, 0, catalogo.cantidad
    );
}

private static Libro buscarRecursivo(
        Libro[] libros, String codigo, int posicion, int cantidad) {

    if (posicion >= cantidad) {
        return null;
    }

    if (libros[posicion].codigo.equalsIgnoreCase(codigo)) {
        return libros[posicion];
    }

    return buscarRecursivo(
        libros, codigo, posicion + 1, cantidad
    );
}
```

**Nota:** Se implementó una búsqueda secuencial recursiva por código, no una búsqueda binaria.

## 5.2. Caso base y llamada recursiva

En la búsqueda recursiva se identifican los siguientes elementos:

**Caso base:**

```java
if (posicion >= cantidad) {
    return null;
}
```

Indica que se llegó al final del catálogo sin encontrar el libro solicitado.

**Llamada recursiva:**

```java
return buscarRecursivo(
    libros, codigo, posicion + 1, cantidad
);
```

Permite continuar la búsqueda en la siguiente posición del catálogo.

**Condición de finalización:**

El proceso termina cuando se encuentra el código solicitado o cuando se llega al final del catálogo.

## 5.3. Algoritmo recursivo de ordenamiento

Se implementó el algoritmo Quick Sort para ordenar los libros alfabéticamente según sus títulos.

Este algoritmo selecciona un elemento como pivote, compara los títulos y organiza los libros menores o iguales a su izquierda y los mayores a su derecha. Después, aplica llamadas recursivas a cada parte hasta completar el ordenamiento.

**Métodos implementados:**

- `ordenarPorTitulo()`: inicia el proceso de ordenamiento.
- `quickSort()`: realiza las llamadas recursivas.
- `particionar()`: organiza los elementos tomando como referencia el pivote.

**Ejemplo de ordenamiento:**

Lista inicial:

1. Inteligencia artificial
2. Cien años de soledad
3. Historia del Perú
4. Algoritmos

Resultado ordenado:

1. Algoritmos
2. Cien años de soledad
3. Historia del Perú
4. Inteligencia artificial

## 5.4. Eficiencia y evidencias

### Complejidad de la búsqueda recursiva

| Caso | Complejidad |
|---|---|
| Mejor caso | O(1) |
| Caso promedio | O(n) |
| Peor caso | O(n) |

La búsqueda revisa los libros uno por uno hasta encontrar el código solicitado o llegar al final del catálogo.

### Complejidad de Quick Sort

| Caso | Complejidad |
|---|---|
| Mejor caso | O(n log n) |
| Caso promedio | O(n log n) |
| Peor caso | O(n²) |

Quick Sort ofrece un buen rendimiento promedio cuando las divisiones realizadas por el pivote son equilibradas.

### Evidencias de ejecución

Se deben adjuntar capturas reales de Apache NetBeans que demuestren:

- La ejecución del ordenamiento Quick Sort.
- La búsqueda recursiva de un libro mediante su código.
- La visualización del catálogo después del ordenamiento.

## 5.5. Conclusión de la actividad

La implementación de los algoritmos recursivos permitió mejorar la búsqueda y organización de los libros del catálogo. La búsqueda recursiva facilita localizar libros mediante su código, mientras que Quick Sort permite ordenarlos alfabéticamente según sus títulos.

Durante esta actividad se reforzaron los conocimientos sobre recursividad, casos base, llamadas recursivas y análisis de complejidad. Además, se comprendió la importancia de utilizar algoritmos adecuados para resolver problemas de búsqueda y ordenamiento dentro de un sistema desarrollado en Java.

---

