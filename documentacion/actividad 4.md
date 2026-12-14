
# ACTIVIDAD 4. PILAS Y COLAS

## 4.1. Implementación de la pila (LIFO)

En el sistema de gestión de biblioteca se implementó una pila para almacenar el historial de préstamos y devoluciones. Esta estructura utiliza el principio LIFO (Last In, First Out), que significa que la última operación registrada es la primera que se puede consultar o deshacer.

Se creó la clase `HistorialPila.java`, que permite registrar las operaciones realizadas, consultar la última acción y deshacer una operación reciente.

**Operaciones implementadas:**

- **Push (Apilar):** registra una nueva operación en el historial.
- **Pop (Desapilar):** elimina la última operación al deshacerla.
- **Peek (Consultar cima):** muestra la última operación registrada.
- **Mostrar historial:** permite visualizar las operaciones almacenadas.

## 4.2. Implementación de la cola (FIFO)

Se implementó una cola para administrar las reservas de libros utilizando el principio FIFO (First In, First Out), que significa que el primer usuario que registra una reserva será el primero en ser atendido.

Se creó la clase `ColaReservas.java`, utilizando un arreglo circular para administrar las reservas y aprovechar mejor el espacio disponible.

**Operaciones implementadas:**

- **Encolar:** registra una nueva reserva.
- **Desencolar:** atiende y elimina la primera reserva.
- **Consultar frente:** muestra la primera reserva pendiente.
- **Mostrar reservas:** visualiza las reservas registradas.

## 4.3. Justificación de las estructuras

Se eligió una pila para el historial de operaciones porque permite consultar y deshacer las acciones más recientes. Una cola no sería adecuada para esta función, ya que daría prioridad a las operaciones más antiguas.

Se eligió una cola para las reservas porque permite atender a los usuarios respetando el orden de llegada. Una pila no sería adecuada porque daría prioridad al último usuario que realizó una reserva.

Por lo tanto, ambas estructuras cumplen funciones diferentes y necesarias dentro del sistema de biblioteca.

## 4.4. Eficiencia y evidencias

| Operación | Estructura | Complejidad |
|---|---|---|
| Registrar operación | Pila | O(1) |
| Consultar última operación | Pila | O(1) |
| Deshacer operación | Pila | O(1) |
| Registrar reserva | Cola circular | O(1) |
| Consultar primera reserva | Cola | O(1) |
| Atender reserva | Cola | O(1) |

Las operaciones principales se realizan en tiempo constante porque se trabaja directamente con la cima de la pila o el frente de la cola.

**Evidencias de ejecución:**

- Captura del historial de préstamos y devoluciones.
- Captura de la consulta de la última operación y de la acción de deshacer.
- Captura del registro y atención de las reservas respetando el orden de llegada.

## 4.5. Conclusión de la actividad

La implementación de la pila y la cola permitió organizar mejor las operaciones del sistema de biblioteca. La pila facilita el control del historial y la posibilidad de deshacer acciones recientes, mientras que la cola permite administrar las reservas respetando el orden de llegada de los usuarios.

Esta actividad permitió reforzar los conocimientos sobre estructuras de datos lineales y comprender la importancia de elegir la estructura adecuada según las necesidades del problema.

---

