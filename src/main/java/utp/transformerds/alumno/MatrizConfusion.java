package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;
import java.util.Objects;

/**
 * MATRIZ DE CONFUSIÓN
 * ===================
 * Tabla que resume el rendimiento del modelo comparando las etiquetas
 * reales con las que predijo. Permite ver dónde se equivoca el modelo.
 *
 * MODO SIMPLE (una clase por muestra):
 *   Tabla de N×N donde fila = clase real, columna = clase predicha.
 *   La diagonal principal son los aciertos; fuera de ella, los errores.
 *
 *   Ejemplo con 3 clases (alarm, music, weather):
 *              pred:alarm  pred:music  pred:weather
 *   real:alarm     [38]        [1]         [1]      ← 38 aciertos, 2 errores
 *   real:music      [0]       [46]         [2]
 *   real:weather    [1]        [2]        [45]
 *
 * MODO MULTIETIQUETA (varias clases posibles por muestra):
 *   Por cada clase se calcula una tabla binaria de 4 columnas:
 *   columna 0 = TN (true negative):  no era, no predijo  ✓
 *   columna 1 = FP (false positive): no era, pero predijo ✗
 *   columna 2 = FN (false negative): sí era, no predijo  ✗
 *   columna 3 = TP (true positive):  sí era, sí predijo  ✓
 *
 * El método copia() siempre devuelve una copia profunda para que
 * el llamador no pueda modificar los datos internos por accidente.
 */
public final class MatrizConfusion implements Estructuras.Matriz {

    // Tabla de conteos internos
    private final int[][] celdas;

    // true = modo multietiqueta, false = modo simple
    private final boolean multi;

    // Número de clases del modelo
    private final int clases;

    public MatrizConfusion(int clases, boolean multi) {
        this.clases = clases;
        this.multi = multi;
        // Modo simple: tabla cuadrada N×N
        // Modo multietiqueta: N filas × 4 columnas (TN, FP, FN, TP)
        this.celdas = new int[clases][multi ? 4 : clases];
    }

    /**
     * Registra una predicción sumando 1 en la celda correspondiente.
     *
     * @param reales    índices de las clases verdaderas de esta muestra
     * @param predichas índices de las clases que predijo el modelo
     */
    public void registrar(int[] reales, int[] predichas) {
    Objects.requireNonNull(reales, "El arreglo de clases reales no puede ser null");
    Objects.requireNonNull(predichas, "El arreglo de clases predichas no puede ser null");

    if (!multi && (reales.length == 0 || predichas.length == 0)) {
        throw new IllegalArgumentException("Los arreglos no pueden estar vacíos en modo simple");
    }

    for (int clase : reales) {
        if (clase < 0 || clase >= clases) {
            throw new IllegalArgumentException("Índice de clase real fuera de rango: " + clase);
        }
    }

    for (int clase : predichas) {
        if (clase < 0 || clase >= clases) {
            throw new IllegalArgumentException("Índice de clase predicha fuera de rango: " + clase);
        }
    }

    if (!multi) {
        celdas[reales[0]][predichas[0]]++;
        return;
    }

    for (int k = 0; k < clases; k++) {
        boolean esReal = contiene(reales, k);
        boolean esPredicha = contiene(predichas, k);

        if (esReal && esPredicha) {
            celdas[k][3]++;
        } else if (!esReal && esPredicha) {
            celdas[k][1]++;
        } else if (esReal && !esPredicha) {
            celdas[k][2]++;
        } else {
            celdas[k][0]++;
        }
    }
}

    // Verifica si un valor está dentro de un arreglo (búsqueda lineal)
    private static boolean contiene(int[] arreglo, int valor) {
        for (int v : arreglo) {
            if (v == valor) return true;
        }
        return false;
    }

    /**
     * Devuelve una COPIA PROFUNDA de la matriz de conteos.
     * Profunda significa que modificar el arreglo devuelto no altera
     * los datos internos de esta clase.
     */
    public int[][] copia() {
        int[][] resultado = new int[celdas.length][];
        for (int i = 0; i < celdas.length; i++) {
            resultado[i] = celdas[i].clone(); // clone() copia cada fila
        }
        return resultado;
    }
}
