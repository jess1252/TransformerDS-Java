package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;
import java.util.Objects;

/**
 * PILA DE HISTORIAL (LIFO)
 * ========================
 * Implementa una pila con política LIFO (Last In, First Out):
 * el último en entrar es el primero en salir, como una pila de platos.
 *
 * Se usa para guardar el historial de respuestas que el modelo ya procesó,
 * de modo que siempre se pueda consultar el resultado más reciente.
 *
 * Estructura en memoria (la cima está arriba):
 *
 *   cima -> [Nodo C] -> [Nodo B] -> [Nodo A] -> null
 *
 * Apilar agrega encima de la cima actual.
 * Desapilar quita la cima y expone la anterior.
 *
 * Operaciones y su complejidad:
 *   - apilar    : O(1) siempre inserta en la cima
 *   - desapilar : O(1) siempre quita la cima
 *   - cima      : O(1) solo mira el primer nodo
 *   - cantidad  : O(1) usa contador interno
 */
public final class PilaHistorial implements Estructuras.Pila {

    // ── Nodo interno ──────────────────────────────────────────────────────
    private static final class Nodo {
        Resultado resultado; // dato almacenado en este nivel de la pila
        Nodo abajo;          // nodo que quedaba como cima antes de este

        Nodo(Resultado resultado, Nodo abajo) {
            this.resultado = resultado;
            this.abajo = abajo;
        }
    }

    // Nodo en la cima de la pila (null si está vacía)
    private Nodo cima;

    // Cantidad de resultados apilados
    private int tamaño;

    /**
     * Apila un resultado encima de todos los anteriores.
     * El nuevo nodo apunta hacia abajo al que era la cima antes.
     */
    public void apilar(Resultado resultado) {
    Objects.requireNonNull(resultado, "El resultado no puede ser null");

    // El nuevo nodo toma el lugar de la cima y apunta a la cima anterior
    cima = new Nodo(resultado, cima);
    tamaño++;
}

    /**
     * Consulta el resultado en la cima sin quitarlo.
     * Retorna null si la pila está vacía.
     */
    public Resultado cima() {
        return cima == null ? null : cima.resultado;
    }

    /**
     * Quita y retorna el resultado de la cima (el más reciente).
     * La cima pasa a ser el nodo que estaba justo debajo.
     * Retorna null si la pila estaba vacía.
     */
    public Resultado desapilar() {
        if (cima == null) {
            return null;
        }
        Resultado resultado = cima.resultado;
        cima = cima.abajo; // bajamos un nivel: la anterior cima queda expuesta
        tamaño--;
        return resultado;
    }

    /**
     * Retorna cuántos resultados hay apilados actualmente.
     */
    public int cantidad() {
        return tamaño;
    }
}
