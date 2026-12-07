package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Solicitud;
import java.util.Objects;

/**
 * COLA DE INFERENCIA (FIFO)
 * =========================
 * Implementa una cola con política FIFO (First In, First Out):
 * el primero en entrar es el primero en salir, como una fila de personas.
 *
 * Se usa para encolar las solicitudes de texto antes de que el modelo
 * las procese una a una en orden de llegada.
 *
 * Estructura en memoria:
 *   frente -> [Nodo 1] -> [Nodo 2] -> [Nodo 3] -> null
 *                                        ^
 *                                      final_
 *
 * Encolar agrega al final, desencolar saca del frente.
 *
 * Operaciones y su complejidad:
 *   - encolar    : O(1) siempre agrega al final
 *   - desencolar : O(1) siempre saca del frente
 *   - frente     : O(1) solo mira el primer nodo
 *   - cantidad   : O(1) usa contador interno
 */
public final class ColaInferencia implements Estructuras.Cola {

    // ── Nodo interno ──────────────────────────────────────────────────────
    private static final class Nodo {
        Solicitud solicitud; // dato almacenado
        Nodo siguiente;      // siguiente nodo en la cola

        Nodo(Solicitud solicitud) {
            this.solicitud = solicitud;
        }
    }

    // Primer nodo de la cola: el próximo en ser atendido
    private Nodo frente;

    // Último nodo de la cola: donde se agregan los nuevos
    private Nodo final_;

    // Cantidad de solicitudes esperando en la cola
    private int tamaño;

    /**
     * Agrega una solicitud al FINAL de la cola.
     * Si la cola estaba vacía, el nuevo nodo es frente y final a la vez.
     */
    public void encolar(Solicitud solicitud) {
    Objects.requireNonNull(solicitud, "La solicitud no puede ser null");

    Nodo nuevo = new Nodo(solicitud);
    if (final_ == null) {
        frente = nuevo;
        final_ = nuevo;
    } else {
        final_.siguiente = nuevo;
        final_ = nuevo;
    }
    tamaño++;
}

    /**
     * Consulta la solicitud al FRENTE sin quitarla de la cola.
     * Retorna null si la cola está vacía.
     */
    public Solicitud frente() {
        return frente == null ? null : frente.solicitud;
    }

    /**
     * Saca y retorna la solicitud del FRENTE de la cola (la más antigua).
     * Si queda vacía, también limpia el puntero final_.
     * Retorna null si la cola estaba vacía.
     */
    public Solicitud desencolar() {
        if (frente == null) {
            return null;
        }
        Solicitud solicitud = frente.solicitud;
        frente = frente.siguiente; // avanzamos el frente al siguiente nodo
        if (frente == null) {
            // La cola quedó vacía: el final también debe ser null
            final_ = null;
        }
        tamaño--;
        return solicitud;
    }

    /**
     * Retorna cuántas solicitudes hay esperando en la cola.
     */
    public int cantidad() {
        return tamaño;
    }
}
