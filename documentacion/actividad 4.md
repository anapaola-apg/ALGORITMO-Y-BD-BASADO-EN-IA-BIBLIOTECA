
# ACTIVIDAD 4. PILAS Y COLAS

## 4.1. Implementación de la pila (LIFO)

En el sistema de gestión de biblioteca se implementó una pila para almacenar el historial de préstamos y devoluciones. Esta estructura utiliza el principio LIFO (Last In, First Out), que significa que la última operación registrada es la primera que se puede consultar o deshacer.

Se creó la clase `HistorialPila.java`, que permite registrar las operaciones realizadas, consultar la última acción y deshacer una operación reciente.

**Operaciones implementadas:**

- **Push (Apilar):** registra una nueva operación en el historial.
- **Pop (Desapilar):** retira la última operación registrada al ejecutar la acción de deshacer.
- **Peek (Consultar cima):** muestra la última operación registrada.
- **Mostrar historial:** permite visualizar las operaciones almacenadas.

La función de deshacer permite revertir la última operación. Durante la ejecución del sistema, se deshizo una devolución y el libro volvió a aparecer en la lista de préstamos activos.

## 4.2. Implementación de la cola (FIFO)

Se implementó una cola para administrar las reservas de libros utilizando el principio FIFO (First In, First Out), que significa que el primer usuario que registra una reserva será el primero en ser atendido.

Se creó la clase `ColaReservas.java`, que utiliza un arreglo de reservas y controla su funcionamiento mediante las variables `frente`, `fin` y `cantidad`.

**Operaciones implementadas:**

- **Encolar:** registra una nueva reserva al final de la cola.
- **Desencolar:** atiende y retira la primera reserva.
- **Consultar frente:** muestra la primera reserva pendiente.
- **Mostrar reservas:** permite visualizar las reservas registradas.

La atención de las reservas depende de la disponibilidad del libro. Si el libro solicitado todavía está prestado, la reserva permanece pendiente. Cuando se registra su devolución, el sistema vuelve a intentar atender la primera reserva de la cola.

Durante la ejecución, se registraron las reservas de Ana para el libro L001 y de Milthom para el libro L003. La reserva de Ana permaneció pendiente mientras el libro estaba prestado. Después de su devolución, Ana fue atendida y la reserva de Milthom continuó en la cola.

## 4.3. Justificación de las estructuras

Se eligió una pila para el historial de operaciones porque permite consultar y deshacer las acciones más recientes. Una cola no sería adecuada para esta función, ya que daría prioridad a las operaciones más antiguas.

Se eligió una cola para las reservas porque permite atender a los usuarios respetando el orden de llegada. Una pila no sería adecuada porque daría prioridad al último usuario que realizó una reserva.

Por lo tanto, ambas estructuras cumplen funciones diferentes dentro del sistema de biblioteca: la pila administra el historial de operaciones y la cola organiza la atención de las reservas.

## 4.4. Eficiencia y evidencias

| **Operación** | **Estructura** | **Complejidad** |
|---|---|---|
| Registrar operación | Pila | O(1) |
| Consultar última operación | Pila | O(1) |
| Deshacer operación | Pila | O(1) |
| Registrar reserva | Cola | O(1) |
| Consultar primera reserva | Cola | O(1) |
| Atender reserva | Cola | O(1) |

La cola utiliza un arreglo y mantiene referencias mediante las variables `frente` y `fin`, lo que permite realizar las operaciones de inserción, consulta y retiro en tiempo constante. La atención también verifica la disponibilidad del libro.

**Evidencia de ejecución:**

La captura muestra el código de `ColaReservas.java` y su ejecución en NetBeans. Se observa el registro de las reservas, la consulta de la primera reserva, la permanencia de Ana en la cola mientras L001 está prestado y su posterior atención después de la devolución.

## 4.5. Conclusión de la actividad

La implementación de la pila y la cola permitió organizar las operaciones del sistema de biblioteca. La pila facilita el control del historial y permite deshacer operaciones recientes, mientras que la cola administra las reservas respetando el orden de llegada de los usuarios.

Ambas estructuras cumplen funciones específicas dentro del sistema y permiten gestionar el historial de operaciones y la atención de las reservas.
