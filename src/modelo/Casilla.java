package modelo;

import excepciones.CasillaMarcadaException;
import excepciones.CasillaYaDescubiertaException;

import java.io.Serializable;

/**
 * Clase base abstracta que representa una casilla del tablero de Buscaminas.
 *
 * Esta clase aplica encapsulamiento porque sus atributos son privados
 * y solo pueden ser consultados o modificados mediante métodos.
 *
 * También permite aplicar herencia y polimorfismo, ya que las clases
 * CasillaMina y CasillaSegura heredarán de esta clase y definirán
 * su propio comportamiento.
 */
public abstract class Casilla implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private boolean descubierta;
    private boolean marcada;

    /**
     * Constructor de la clase Casilla.
     *
     * @param fila número de fila de la casilla.
     * @param columna número de columna de la casilla.
     */
    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.descubierta = false;
        this.marcada = false;
    }

    /**
     * Revela la casilla seleccionada por el jugador.
     *
     * @return true si la casilla contiene una mina, false si es segura.
     * @throws CasillaYaDescubiertaException si la casilla ya fue revelada.
     * @throws CasillaMarcadaException si la casilla está marcada como posible mina.
     */
    public boolean revelar() throws CasillaYaDescubiertaException, CasillaMarcadaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException("La casilla ya fue descubierta.");
        }

        if (marcada) {
            throw new CasillaMarcadaException("La casilla está marcada. Desmárquela antes de revelarla.");
        }

        this.descubierta = true;
        return contieneMina();
    }

    /**
     * Revela la casilla sin validar si está marcada o ya descubierta.
     * Se usa principalmente cuando el jugador pierde o gana y se desea
     * mostrar todo el tablero.
     */
    public void revelarForzadamente() {
        this.descubierta = true;
    }

    /**
     * Marca o desmarca una casilla como posible mina.
     *
     * @throws CasillaYaDescubiertaException si la casilla ya está descubierta.
     */
    public void alternarMarca() throws CasillaYaDescubiertaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException("No se puede marcar una casilla ya descubierta.");
        }

        this.marcada = !this.marcada;
    }

    /**
     * Marca directamente una casilla como posible mina.
     *
     * @throws CasillaYaDescubiertaException si la casilla ya está descubierta.
     */
    public void marcar() throws CasillaYaDescubiertaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException("No se puede marcar una casilla ya descubierta.");
        }

        this.marcada = true;
    }

    /**
     * Desmarca una casilla.
     */
    public void desmarcar() {
        this.marcada = false;
    }

    /**
     * Devuelve el símbolo visible de la casilla según su estado actual.
     *
     * @return símbolo que debe mostrarse en consola.
     */
    public char obtenerSimboloVisible() {
        if (!descubierta && marcada) {
            return 'M';
        }

        if (!descubierta) {
            return '#';
        }

        return obtenerSimboloReal();
    }

    /**
     * Indica si la casilla contiene una mina.
     * Este método será implementado por las subclases.
     *
     * @return true si contiene mina, false si no contiene mina.
     */
    public abstract boolean contieneMina();

    /**
     * Devuelve el símbolo real de la casilla cuando ya fue descubierta.
     * Este método se comporta diferente en CasillaMina y CasillaSegura,
     * por eso permite aplicar polimorfismo.
     *
     * @return símbolo real de la casilla.
     */
    public abstract char obtenerSimboloReal();

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public String obtenerCoordenadaTexto() {
        char letraFila = (char) ('A' + fila);
        int numeroColumna = columna + 1;
        return letraFila + String.valueOf(numeroColumna);
    }

    @Override
    public String toString() {
        return String.valueOf(obtenerSimboloVisible());
    }
}